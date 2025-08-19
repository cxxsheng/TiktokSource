package kotlin.jvm.internal;

import X.AbstractC1697060u9d;
import X.AnonymousClass0993;
import X.AnonymousClass1454;
import X.C07GR;
import X.C092D;
import X.C09DR;
import X.C0CX4;
import X.C1035830cx8;
import X.C1065530dj2;
import X.C1075890dzk;
import X.C1093580eSH;
import X.C112J;
import X.C112K;
import X.C1299380joD;
import X.C151100bC;
import X.C152300bO;
import X.C152500bQ;
import X.C1655810t56;
import X.C1658270t94;
import X.C1660490tCe;
import X.C1660540tCj;
import X.C1661240tDr;
import X.C1665340tKT;
import X.C1667150tNO;
import X.C1667170tNQ;
import X.C1672170tVU;
import X.C1672810tWW;
import X.C1675180taL;
import X.C1679480thH;
import X.C1679520thL;
import X.C1681230tk6;
import X.C1681250tk8;
import X.C1683250tnM;
import X.C1683810toG;
import X.C1687210ttk;
import X.C1690690tzM;
import X.C1691240u0F;
import X.C1691470u0c;
import X.C1692800u2l;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1693640u47;
import X.C1695010u6K;
import X.C1697090u9g;
import X.C1697370uA8;
import X.C1699290uDE;
import X.C1701110uGA;
import X.C1701130uGC;
import X.C1701210uGK;
import X.C1701690uH6;
import X.C1701720uH9;
import X.C1748690vUu;
import X.C19QB;
import X.C21629519e6;
import X.C305500BrV;
import X.C555120Lj9;
import X.C791230Uu6;
import X.C791380UuL;
import X.C960790b06;
import X.InterfaceC1490310omA;
import X.InterfaceC1653540t1R;
import X.InterfaceC1657860t8P;
import X.InterfaceC1659530tB6;
import X.InterfaceC1664930tJo;
import X.InterfaceC1667680tOF;
import X.InterfaceC1689750txq;
import X.InterfaceC1690480tz1;
import X.InterfaceC1699710uDu;
import X.InterfaceC20106713f4;
import X.InterfaceC687070QqU;
import X.InterfaceC791210Uu4;
import X.InterpolatorC836940Wld;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS45S0200000_33;
import Y.AObjectS87S0200000_33;
import Y.AUListenerS226S0200000_33;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.app.ComponentActivity;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewGroupKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.horizon.base.model.HorizonModel;
import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview.GiftMVILynxGrowthTouchView;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.horizon.feed.player.NormalPhotosListPlayer;
import com.bytedance.ies.ugc.aweme.photos.feed.entrance.slidesphotos.FeedPhotosOptComponent;
import com.bytedance.ies.ugc.aweme.photos.log.PhotosALog;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.sourceui.api.live.base.ScreenMode;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.ss.android.agilelogger.ALog;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.ad.feed.setting.WeakStyleComponentShowPositionExp;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.comment.experiment.AnimateOptConfig;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedImageVHPlayerPresenter;
import com.ss.android.ugc.aweme.commercialize.feed.CommerceAdComponent;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.component.AdFeedUIControlComponent;
import com.ss.android.ugc.aweme.commercialize.feed.photo.AdFeedPhotoDetailFragment;
import com.ss.android.ugc.aweme.commercialize.feed.photo.AdSlidePhotoRootModule;
import com.ss.android.ugc.aweme.commercialize.feed.photo.components.SlidesProgressBarDecorator;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.control.progressbar.presenter.StoryProgressPresenter;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailAwemeQModel;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.viewholder.LynxItemViewHolder;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.AlienCardTemplateComponent;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTActionModule;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTDislikeModule;
import com.ss.android.ugc.aweme.feed.bottombar.ab.FeedBottomBarReverseConfig;
import com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider;
import com.ss.android.ugc.aweme.feed.bottombar.provider.relatedvideo.FeedBottomMRelatedVideoBarProvider;
import com.ss.android.ugc.aweme.feed.component.FollowUpRevisitComponent;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.controller.PlayerControllerV2;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.ProgressBarConfig;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.multi_device_resume.MultiDeviceResumeComponent;
import com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeNewManager;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.AutoPlayComponent;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.danmaku.uimodule.DanmakuVerticalEntrance;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component.PadPIPComponent;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.helper.PadPIPHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.p0_gov_media.P0GovMediaSwitchV2;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomProgressPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.photos.TagView;
import com.ss.android.ugc.aweme.feed.quick.presenter.poi.FeedPoiSpuCardPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.screenshot_panel.launch.ScreenshotPanelLauncher;
import com.ss.android.ugc.aweme.feed.screenshot_panel.launch.ScreenshotPanelLauncher$tryRefreshData$1;
import com.ss.android.ugc.aweme.feed.screenshot_panel.register.ScreenshotComponent;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagContainer;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.feed.widget.LineProgressBar;
import com.ss.android.ugc.aweme.floatwindow.FloatWinMgr;
import com.ss.android.ugc.aweme.groot.log.QuestionnaireAILogger;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.holder.lynx.HorizonLynxViewHolder;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.hotspot.lynx.horizontallist.HotSpotHorizontalPhotoViewHolder;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapePiPBgPlayPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.LandscapeKeepBgPlayPresenter;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.FeedEpisodeActionPresenter;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.miniapp.utils.MiniAppDataUtils;
import com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.HostDowngradingOptServiceImpl;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationDialogFragment;
import com.ss.android.ugc.aweme.mix.refactor.dialog.PadSplitCompilationDialogFragment;
import com.ss.android.ugc.aweme.mix.refactor.extension.component.PlayletIAATaskComponent;
import com.ss.android.ugc.aweme.mix.refactor.extension.component.SelectionDialogComponent;
import com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam;
import com.ss.android.ugc.aweme.ml.video.channel.card.guide.CardClickGuideTrigger;
import com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder;
import com.ss.android.ugc.aweme.ml.video.channel.card.holder.PlayableVideoCardHolder;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.ui.gesture.MLChannelGestureContainer;
import com.ss.android.ugc.aweme.ml.video.channel.ui.gesture.MLChannelGestureDispatcher;
import com.ss.android.ugc.aweme.o.pip.OPiPService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.payment.adcharge.ADChargeFeedComponent;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.FeedAds2BtnPaymentBottomActionPresenter;
import com.ss.android.ugc.aweme.payment.feedrefresh.business.lvideo.LVideoPaymentRefreshComponent;
import com.ss.android.ugc.aweme.payment.qpresenter.ads.subpresenters.FeedPaymentCard2BtnPresenter;
import com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.FeedLVideoAdsBlurCoverPresenter;
import com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.FeedLVideoAdsPaymentBlockPresenter;
import com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.FeedLVideoAdsPaymentTagPresenter;
import com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentAnnieXCardPresenter;
import com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentTagPresenterV2;
import com.ss.android.ugc.aweme.payment.repurchase.lynx.EntBillAnnieXDialogFragment;
import com.ss.android.ugc.aweme.pinch.quick.presenter.FeedPinchPresenterV2;
import com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.commonfeed.RTSFeedPlayletAutoPlayContextImpl;
import com.ss.android.ugc.aweme.playlet.commonfeed.RTSFeedPlayletAutoPlayViewModel;
import com.ss.android.ugc.aweme.playlet.commonfeed.RTSPlayletVideoAutoPlayComponent;
import com.ss.android.ugc.aweme.playlet.history.PlayletProgressHistoryManager;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment;
import com.ss.android.ugc.aweme.playlet.pocket.pagetask.PlayletPlayIAAPageTask;
import com.ss.android.ugc.aweme.playlet.uimodule.PlayletBottomRootModule;
import com.ss.android.ugc.aweme.playlet.uimodule.presenter.PlayletInnerStickyBottomPresenter;
import com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiDCardService;
import com.ss.android.ugc.aweme.projectscreen_api.multi_device.search.MultiDeviceResumePortraitDialog;
import com.ss.android.ugc.aweme.projectscreen_api.multi_device.search.MultiDeviceResumeSearchDialog;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.ui.VideoConstraintLayout;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.aweme.xtab.XTabService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.SeriesStructV2;
import com.ss.ugc.aweme.TagBean;
import com.toutiao.proxyserver.Proxy;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.Sequence;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public class ALambdaS558S0200000_33 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(C09DR c09dr, InterfaceC1689750txq interfaceC1689750txq, int i) {
        super(0);
        this.$t = i;
        this.l1 = c09dr;
        this.l0 = interfaceC1689750txq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS558S0200000_33(InterfaceC791210Uu4 interfaceC791210Uu4, InterfaceC791210Uu4<Double> interfaceC791210Uu42, Double d) {
        super(0);
        this.$t = d;
        this.l0 = interfaceC791210Uu4;
        this.l1 = interfaceC791210Uu42;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(C1075890dzk c1075890dzk, FeedBottomProgressPresenter feedBottomProgressPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1075890dzk;
        this.l1 = feedBottomProgressPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(InterfaceC1659530tB6 interfaceC1659530tB6, PadPIPComponent padPIPComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1659530tB6;
        this.l1 = padPIPComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(InterfaceC1659530tB6 interfaceC1659530tB6, ADChargeFeedComponent aDChargeFeedComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1659530tB6;
        this.l1 = aDChargeFeedComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(InterfaceC1659530tB6 interfaceC1659530tB6, RTSPlayletVideoAutoPlayComponent rTSPlayletVideoAutoPlayComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1659530tB6;
        this.l1 = rTSPlayletVideoAutoPlayComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(InterfaceC1664930tJo interfaceC1664930tJo, GradientDrawable gradientDrawable, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1664930tJo;
        this.l1 = gradientDrawable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(C1667150tNO c1667150tNO, QuestionPresenter questionPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1667150tNO;
        this.l1 = questionPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS558S0200000_33(Activity activity, Activity activity2, AbstractC1697060u9d<Object> abstractC1697060u9d) {
        super(0);
        this.$t = abstractC1697060u9d;
        this.l0 = activity;
        this.l1 = activity2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(Context context, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(Context context, MLChannelGestureContainer mLChannelGestureContainer, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = mLChannelGestureContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(View view, HotSpotHorizontalPhotoViewHolder hotSpotHorizontalPhotoViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = hotSpotHorizontalPhotoViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(View view, PlayableVideoCardHolder playableVideoCardHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = playableVideoCardHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(HorizonModel horizonModel, NormalPhotosListPlayer normalPhotosListPlayer, int i) {
        super(0);
        this.$t = i;
        this.l0 = horizonModel;
        this.l1 = normalPhotosListPlayer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS558S0200000_33(GiftMVILynxGrowthTouchView giftMVILynxGrowthTouchView, GiftMVILynxGrowthTouchView giftMVILynxGrowthTouchView2, Map<String, Object> map) {
        super(0);
        this.$t = map;
        this.l1 = giftMVILynxGrowthTouchView;
        this.l0 = giftMVILynxGrowthTouchView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(CommentFeedImageVHPlayerPresenter commentFeedImageVHPlayerPresenter, CommentFeedFragment commentFeedFragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = commentFeedImageVHPlayerPresenter;
        this.l0 = commentFeedFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(CommerceAdComponent commerceAdComponent, InterfaceC1659530tB6 interfaceC1659530tB6, int i) {
        super(0);
        this.$t = i;
        this.l1 = commerceAdComponent;
        this.l0 = interfaceC1659530tB6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(AdFeedUIControlComponent adFeedUIControlComponent, Integer num, int i) {
        super(0);
        this.$t = i;
        this.l1 = adFeedUIControlComponent;
        this.l0 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(AdFeedPhotoDetailFragment adFeedPhotoDetailFragment, C1665340tKT c1665340tKT, int i) {
        super(0);
        this.$t = i;
        this.l1 = adFeedPhotoDetailFragment;
        this.l0 = c1665340tKT;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS558S0200000_33(SlidesProgressBarDecorator slidesProgressBarDecorator, SlidesProgressBarDecorator slidesProgressBarDecorator2, List<ProgressBarConfig> list) {
        super(0);
        this.$t = list;
        this.l1 = slidesProgressBarDecorator;
        this.l0 = slidesProgressBarDecorator2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS558S0200000_33(IDetailFeedContext iDetailFeedContext, IDetailFeedContext<CompilationPageParam> iDetailFeedContext2, SelectionDialogComponent selectionDialogComponent) {
        super(0);
        this.$t = selectionDialogComponent;
        this.l0 = iDetailFeedContext;
        this.l1 = iDetailFeedContext2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(LynxItemViewHolder lynxItemViewHolder, C1661240tDr c1661240tDr, int i) {
        super(0);
        this.$t = i;
        this.l1 = lynxItemViewHolder;
        this.l0 = c1661240tDr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(BulletHolderContainerView bulletHolderContainerView, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = bulletHolderContainerView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(IAlienCardComponentFactory iAlienCardComponentFactory, AlienCardTemplateComponent alienCardTemplateComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = iAlienCardComponentFactory;
        this.l1 = alienCardTemplateComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(ACTActionModule aCTActionModule, ACTActionModule.AnonymousClass1 anonymousClass1, int i) {
        super(0);
        this.$t = i;
        this.l0 = aCTActionModule;
        this.l1 = anonymousClass1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(ACTDislikeModule aCTDislikeModule, ACTDislikeModule.AnonymousClass1 anonymousClass1, int i) {
        super(0);
        this.$t = i;
        this.l0 = aCTDislikeModule;
        this.l1 = anonymousClass1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(FeedBottomMRelatedVideoBarProvider feedBottomMRelatedVideoBarProvider, VideoItemParams videoItemParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedBottomMRelatedVideoBarProvider;
        this.l0 = videoItemParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(FollowUpRevisitComponent followUpRevisitComponent, InterfaceC1659530tB6 interfaceC1659530tB6, int i) {
        super(0);
        this.$t = i;
        this.l1 = followUpRevisitComponent;
        this.l0 = interfaceC1659530tB6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(Aweme aweme, FeedLVideoAdsPaymentBlockPresenter feedLVideoAdsPaymentBlockPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = feedLVideoAdsPaymentBlockPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams, int i) {
        super(0);
        this.$t = i;
        this.l0 = bottomBarInfo;
        this.l1 = videoItemParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(VideoItemParams videoItemParams, C1683810toG c1683810toG, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoItemParams;
        this.l1 = c1683810toG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(VideoItemParams videoItemParams, IBottomBarProvider iBottomBarProvider, int i) {
        super(0);
        this.$t = i;
        this.l1 = videoItemParams;
        this.l0 = iBottomBarProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(VideoItemParams videoItemParams, BottomBarInfo bottomBarInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = videoItemParams;
        this.l0 = bottomBarInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(MultiDeviceResumeComponent multiDeviceResumeComponent, InterfaceC1659530tB6 interfaceC1659530tB6, int i) {
        super(0);
        this.$t = i;
        this.l1 = multiDeviceResumeComponent;
        this.l0 = interfaceC1659530tB6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(PadPIPComponent padPIPComponent, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = padPIPComponent;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(TagView.GraduallyHorizontalShowAnimation graduallyHorizontalShowAnimation, TagView tagView, int i) {
        super(0);
        this.$t = i;
        this.l0 = graduallyHorizontalShowAnimation;
        this.l1 = tagView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(FeedPoiSpuCardPresenter feedPoiSpuCardPresenter, QModel qModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedPoiSpuCardPresenter;
        this.l0 = qModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(TemplateTagContainer templateTagContainer, Object obj, int i) {
        super(0);
        this.$t = i;
        this.l1 = templateTagContainer;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(TemplateTagView templateTagView, Object obj, int i) {
        super(0);
        this.$t = i;
        this.l1 = templateTagView;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(HorizonLynxViewHolder horizonLynxViewHolder, CommonHorizonParams commonHorizonParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = horizonLynxViewHolder;
        this.l0 = commonHorizonParams;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS558S0200000_33(com.ss.android.ugc.aweme.kiwi.ui.QUIManager r3, com.ss.android.ugc.aweme.kiwi.ui.QUIModule r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 41: goto Lf;
                case 42: goto Lf;
                case 43: goto Lf;
                case 44: goto Lf;
                case 45: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 0
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS558S0200000_33.<init>(com.ss.android.ugc.aweme.kiwi.ui.QUIManager, com.ss.android.ugc.aweme.kiwi.ui.QUIModule, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(QUIModule qUIModule, QModel qModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = qUIModule;
        this.l0 = qModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS558S0200000_33(QLiveData qLiveData, QLiveData<T> qLiveData2, T t2) {
        super(0);
        this.$t = t2;
        this.l1 = qLiveData;
        this.l0 = qLiveData2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter, InterfaceC1689750txq interfaceC1689750txq, int i) {
        super(0);
        this.$t = i;
        this.l1 = landscapePiPBgPlayPresenter;
        this.l0 = interfaceC1689750txq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(FeedEpisodeActionPresenter feedEpisodeActionPresenter, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedEpisodeActionPresenter;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS558S0200000_33(HostDowngradingOptServiceImpl hostDowngradingOptServiceImpl, HostDowngradingOptServiceImpl hostDowngradingOptServiceImpl2, Function1<? super Long, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = hostDowngradingOptServiceImpl;
        this.l0 = hostDowngradingOptServiceImpl2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(PlayletIAATaskComponent playletIAATaskComponent, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = playletIAATaskComponent;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(MLChannelStaticCardModel mLChannelStaticCardModel, AbsDoubleColumnHolder absDoubleColumnHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = mLChannelStaticCardModel;
        this.l1 = absDoubleColumnHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(OPiPService oPiPService, C1683250tnM c1683250tnM, int i) {
        super(0);
        this.$t = i;
        this.l1 = oPiPService;
        this.l0 = c1683250tnM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(FeedAds2BtnPaymentBottomActionPresenter feedAds2BtnPaymentBottomActionPresenter, QModel qModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedAds2BtnPaymentBottomActionPresenter;
        this.l0 = qModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(LVideoPaymentRefreshComponent lVideoPaymentRefreshComponent, C1693640u47 c1693640u47, int i) {
        super(0);
        this.$t = i;
        this.l1 = lVideoPaymentRefreshComponent;
        this.l0 = c1693640u47;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(FeedPaymentCard2BtnPresenter feedPaymentCard2BtnPresenter, EntertainmentButtonInfo entertainmentButtonInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedPaymentCard2BtnPresenter;
        this.l0 = entertainmentButtonInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(FeedLVideoAdsBlurCoverPresenter feedLVideoAdsBlurCoverPresenter, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedLVideoAdsBlurCoverPresenter;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(FeedLVideoAdsPaymentTagPresenter feedLVideoAdsPaymentTagPresenter, C960790b06 c960790b06, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedLVideoAdsPaymentTagPresenter;
        this.l0 = c960790b06;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(FeedPaymentAnnieXCardPresenter feedPaymentAnnieXCardPresenter, AnnieXLynxModel annieXLynxModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedPaymentAnnieXCardPresenter;
        this.l0 = annieXLynxModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(FeedPaymentTagPresenterV2 feedPaymentTagPresenterV2, VideoItemParams videoItemParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedPaymentTagPresenterV2;
        this.l0 = videoItemParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(EntBillAnnieXDialogFragment entBillAnnieXDialogFragment, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = entBillAnnieXDialogFragment;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(FeedPinchPresenterV2 feedPinchPresenterV2, C1658270t94 c1658270t94, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedPinchPresenterV2;
        this.l0 = c1658270t94;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(PlayletPlayIAAPageTask playletPlayIAAPageTask, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = playletPlayIAAPageTask;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(PlayletInnerStickyBottomPresenter playletInnerStickyBottomPresenter, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.l1 = playletInnerStickyBottomPresenter;
        this.l0 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(VideoConstraintLayout videoConstraintLayout, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = videoConstraintLayout;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS558S0200000_33(List list, List<C305500BrV> list2, Ref.LongRef longRef) {
        super(0);
        this.$t = longRef;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS558S0200000_33(Function0 function0, Function0<Unit> function02, C1672810tWW c1672810tWW) {
        super(0);
        this.$t = c1672810tWW;
        this.l0 = function0;
        this.l1 = function02;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        return true;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        ((GiftMVILynxGrowthTouchView) aLambdaS558S0200000_33.l1).LJIJJ((Map) aLambdaS558S0200000_33.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        final LynxItemViewHolder lynxItemViewHolder = (LynxItemViewHolder) aLambdaS558S0200000_33.l1;
        final C1661240tDr c1661240tDr = (C1661240tDr) aLambdaS558S0200000_33.l0;
        return new JsEventSubscriber() { // from class: X.0te3
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws JSONException {
                String string;
                String containerId;
                int iLIZJ;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    string = params.getString("containerId");
                } else {
                    string = null;
                }
                if (!TextUtils.isEmpty(string)) {
                    HunterContainerView hunterContainerView = lynxItemViewHolder.n;
                    if (hunterContainerView != null) {
                        containerId = hunterContainerView.getContainerId();
                    } else {
                        containerId = null;
                    }
                    if (TextUtils.equals(string, containerId)) {
                        IPoiDCardService iPoiDCardServiceLJIJ = DCardServiceImpl.LJIJ();
                        HunterContainerView hunterContainerView2 = lynxItemViewHolder.n;
                        if (hunterContainerView2 != null) {
                            JSONObject jSONObject = new JSONObject();
                            LynxItemViewHolder lynxItemViewHolder2 = lynxItemViewHolder;
                            C1661240tDr c1661240tDr2 = c1661240tDr;
                            jSONObject.put("containerId", lynxItemViewHolder2.n.getContainerId());
                            if (iPoiDCardServiceLJIJ != null) {
                                c1661240tDr2.getClass();
                                iLIZJ = iPoiDCardServiceLJIJ.LIZJ(null);
                            } else {
                                iLIZJ = 0;
                            }
                            jSONObject.put("height", iLIZJ);
                            hunterContainerView2.LJIIZILJ("localLife.getLeftBottomHeightResult", jSONObject);
                        }
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        return new ACListenerS45S0200000_33((ACTActionModule) aLambdaS558S0200000_33.l0, (ACTActionModule.AnonymousClass1) aLambdaS558S0200000_33.l1, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        return new ACListenerS45S0200000_33((ACTDislikeModule) aLambdaS558S0200000_33.l0, (ACTDislikeModule.AnonymousClass1) aLambdaS558S0200000_33.l1, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        return new AObjectS87S0200000_33((FollowUpRevisitComponent) aLambdaS558S0200000_33.l1, (InterfaceC1659530tB6) aLambdaS558S0200000_33.l0, 19);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        return new AObjectS87S0200000_33((FollowUpRevisitComponent) aLambdaS558S0200000_33.l1, (InterfaceC1659530tB6) aLambdaS558S0200000_33.l0, 20);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        return new AObjectS87S0200000_33((MultiDeviceResumeComponent) aLambdaS558S0200000_33.l1, (InterfaceC1659530tB6) aLambdaS558S0200000_33.l0, 21);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        return new AObjectS87S0200000_33((AutoPlayComponent) aLambdaS558S0200000_33.l1, (InterfaceC1659530tB6) aLambdaS558S0200000_33.l0, 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        final FeedPhotosOptComponent feedPhotosOptComponent = (FeedPhotosOptComponent) aLambdaS558S0200000_33.l1;
        final InterfaceC1659530tB6 interfaceC1659530tB6 = (InterfaceC1659530tB6) aLambdaS558S0200000_33.l0;
        return new InterfaceC20106713f4() { // from class: X.0t6s
            @Override // X.InterfaceC20106713f4
            public final float LIZLLL(Aweme aweme) {
                return -1.0f;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJI(String str) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final String LJIIIIZZ(Aweme aweme, String str) {
                return null;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJIILIIL() {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJIJ() {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJIIZI(String str) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJJ(Aweme aweme) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJJJJ(MediaError mediaError, Aweme aweme) {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final void LJJJJJL() {
            }

            @Override // X.InterfaceC20106713f4
            public final String m7() {
                return "FeedPhotosOptComponent";
            }

            @Override // X.InterfaceC20106713f4
            public final boolean t6() {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final String LJIILL(Aweme aweme, String str) {
                Intent intent;
                String stringExtra;
                String desc;
                String aid;
                FragmentActivity activity;
                Fragment fragment = feedPhotosOptComponent.getFragment();
                if (fragment != null && (activity = fragment.getActivity()) != null) {
                    intent = activity.getIntent();
                } else {
                    intent = null;
                }
                if (intent != null) {
                    stringExtra = intent.getStringExtra("key_photos_keep_player_pause_aid");
                } else {
                    stringExtra = null;
                }
                Lazy lazy = PhotosALog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("check canNotResumePlay: ");
                sb.append(str);
                sb.append(' ');
                if (aweme != null) {
                    desc = aweme.getDesc();
                } else {
                    desc = null;
                }
                sb.append(desc);
                sb.append(" keepPauseAid ");
                sb.append(stringExtra);
                PhotosALog.LIZ("FeedPhotosOptComponent", StringBuilderCache.release(sb));
                if (Intrinsics.areEqual(str, "general_search") && stringExtra != null) {
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(stringExtra, aid)) {
                        intent.removeExtra("key_photos_keep_player_pause_aid");
                        interfaceC1659530tB6.feedPlayerContext().LJJIJIL(aweme, false);
                        interfaceC1659530tB6.feedPlayerContext().LJ().LIZJ();
                        return "general_search_photos_keep_pause";
                    }
                }
                return null;
            }

            @Override // X.InterfaceC20106713f4
            public final int LJJIJIIJI(Aweme aweme, String str, String enterMethod) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                return -1;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJIZ(IFeedViewHolder iFeedViewHolder, Aweme aweme, String enterMethod) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        final ScreenshotComponent screenshotComponent = (ScreenshotComponent) aLambdaS558S0200000_33.l1;
        final InterfaceC1659530tB6 interfaceC1659530tB6 = (InterfaceC1659530tB6) aLambdaS558S0200000_33.l0;
        return new InterfaceC1490310omA() { // from class: X.0tUy
            @Override // X.InterfaceC1490310omA
            public final void LIZIZ(int i, long j, String relativePath) {
                Intrinsics.checkNotNullParameter(relativePath, "relativePath");
            }

            @Override // X.InterfaceC1490310omA
            public final void LIZ(int i, long j, String absolutePath, String relativePath) {
                FragmentActivity fragmentActivity;
                Pair pair;
                IFeedViewHolder currentViewHolderP;
                Fragment fragmentPc1;
                Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
                Intrinsics.checkNotNullParameter(relativePath, "relativePath");
                ScreenshotComponent screenshotComponent2 = screenshotComponent;
                if (screenshotComponent2.j != Lifecycle.Event.ON_RESUME || (i & 2) != 0) {
                    return;
                }
                String who = screenshotComponent2.getEventType();
                if (Intrinsics.areEqual(who, "homepage_xtab")) {
                    who = XTabService.INSTANCE.getXTabName();
                }
                Set<String> set = C778880UaB.LIZ;
                Fragment fragment = screenshotComponent.getFragment();
                Intrinsics.checkNotNullParameter(who, "who");
                Set<String> set2 = C778880UaB.LIZ;
                String simpleName = null;
                if (set2.contains(who)) {
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                        AbstractC21647719h2.w.getClass();
                        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
                        if (fragmentActivity instanceof IMainActivity) {
                            ActivityResultCaller activityResultCallerYk1 = abstractC21647719h2LIZ.Yk1();
                            if (activityResultCallerYk1 instanceof InterfaceC2209291BSa) {
                                InterfaceC2209291BSa interfaceC2209291BSa = (InterfaceC2209291BSa) activityResultCallerYk1;
                                if (interfaceC2209291BSa.u2() instanceof InterfaceC1009270cGI) {
                                    if (Intrinsics.areEqual(XTabService.INSTANCE.getXTabName(), who)) {
                                        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
                                        if (iMFPageAbility != null) {
                                            fragmentPc1 = iMFPageAbility.Pc1();
                                        } else {
                                            fragmentPc1 = null;
                                        }
                                        if (Intrinsics.areEqual(fragmentPc1, fragment)) {
                                            pair = TuplesKt.to(Boolean.TRUE, "you are the cur fragment of xtab");
                                        } else {
                                            Boolean bool = Boolean.FALSE;
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("you aren't the cur fragment");
                                            sb.append(fragmentPc1);
                                            sb.append(" of xtab");
                                            pair = TuplesKt.to(bool, StringBuilderCache.release(sb));
                                        }
                                    } else {
                                        pair = TuplesKt.to(Boolean.FALSE, "you aren't the cur fragment of xtab");
                                    }
                                } else if (!Intrinsics.areEqual(interfaceC2209291BSa.getEnterFrom(), who) && interfaceC2209291BSa.u2() != fragment) {
                                    pair = TuplesKt.to(Boolean.FALSE, "you are the cur fragment of main fragment");
                                } else {
                                    pair = TuplesKt.to(Boolean.TRUE, "you are the cur fragment of main fragment");
                                }
                            } else if (activityResultCallerYk1 instanceof C1BXO) {
                                if (Intrinsics.areEqual(who, "homepage_familiar")) {
                                    pair = TuplesKt.to(Boolean.TRUE, "you are the familiar fragment");
                                } else {
                                    pair = TuplesKt.to(Boolean.FALSE, "you aren't the familiar fragment");
                                }
                            } else if (activityResultCallerYk1 instanceof C19WD) {
                                if (Intrinsics.areEqual(who, "homepage_follow")) {
                                    pair = TuplesKt.to(Boolean.TRUE, "you are the follow fragment");
                                } else {
                                    pair = TuplesKt.to(Boolean.FALSE, "you aren't the follow fragment");
                                }
                            } else {
                                pair = TuplesKt.to(Boolean.FALSE, "we lost your information unfortunately");
                            }
                        } else if (fragmentActivity instanceof AnonymousClass1463) {
                            if (fragment instanceof InterfaceC1688750twE) {
                                pair = TuplesKt.to(Boolean.TRUE, "you are the detail fragment");
                            } else {
                                pair = TuplesKt.to(Boolean.FALSE, "you aren't the detail fragment");
                            }
                        } else {
                            pair = TuplesKt.to(Boolean.FALSE, "you are neither MainActivity nor DetailActivity");
                        }
                        StringBuilder sb2 = new StringBuilder("adjudicate: ");
                        sb2.append(who);
                        sb2.append(", ");
                        if (fragment != null) {
                            simpleName = fragment.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(", suspects: ");
                        sb2.append(set2);
                        sb2.append(", sentencing: ");
                        sb2.append(pair);
                        ALog.w("SSPanelAdjudicator", sb2.toString());
                        if (((Boolean) pair.getFirst()).booleanValue() && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null && currentViewHolderP.getFeedPlayerView() != null) {
                            ScreenshotPanelLauncher$tryRefreshData$1 screenshotPanelLauncher$tryRefreshData$1 = ScreenshotPanelLauncher.LIZ;
                            ScreenshotPanelLauncher.LIZ("SSPanelComponent", absolutePath, i, screenshotComponent.LJJLIIJ(), screenshotComponent.getFragment(), screenshotComponent.getCurrentAweme(), who, interfaceC1659530tB6);
                        }
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        final HorizonLynxViewHolder horizonLynxViewHolder = (HorizonLynxViewHolder) aLambdaS558S0200000_33.l1;
        final CommonHorizonParams commonHorizonParams = (CommonHorizonParams) aLambdaS558S0200000_33.l0;
        return new JsEventSubscriber() { // from class: X.0te4
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws JSONException {
                String string;
                int iLIZJ;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                String containerId = null;
                if (params != null) {
                    string = params.getString("containerId");
                } else {
                    string = null;
                }
                if (!TextUtils.isEmpty(string)) {
                    HunterContainerView hunterContainerView = horizonLynxViewHolder.n;
                    if (hunterContainerView != null) {
                        containerId = hunterContainerView.getContainerId();
                    }
                    if (TextUtils.equals(string, containerId)) {
                        IPoiDCardService iPoiDCardServiceLJIJ = DCardServiceImpl.LJIJ();
                        HunterContainerView hunterContainerView2 = horizonLynxViewHolder.n;
                        if (hunterContainerView2 != null) {
                            JSONObject jSONObject = new JSONObject();
                            HorizonLynxViewHolder horizonLynxViewHolder2 = horizonLynxViewHolder;
                            CommonHorizonParams commonHorizonParams2 = commonHorizonParams;
                            jSONObject.put("containerId", horizonLynxViewHolder2.n.getContainerId());
                            if (iPoiDCardServiceLJIJ != null) {
                                iLIZJ = iPoiDCardServiceLJIJ.LIZJ(commonHorizonParams2.LJJIIZ);
                            } else {
                                iLIZJ = 0;
                            }
                            jSONObject.put("height", iLIZJ);
                            hunterContainerView2.LJIIZILJ("localLife.getLeftBottomHeightResult", jSONObject);
                        }
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS558S0200000_33 aLambdaS558S0200000_33) throws JSONException {
        QUIManager.unbind$unbindBlock((QUIManager) aLambdaS558S0200000_33.l1, (QUIModule) aLambdaS558S0200000_33.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        final CommerceAdComponent commerceAdComponent = (CommerceAdComponent) aLambdaS558S0200000_33.l1;
        final InterfaceC1659530tB6 interfaceC1659530tB6 = (InterfaceC1659530tB6) aLambdaS558S0200000_33.l0;
        return new FeedPlayContextObserver() { // from class: X.0tpW
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.O0 | FeedPlayContextObserver.Q0 | FeedPlayContextObserver.I0 | FeedPlayContextObserver.R0 | FeedPlayContextObserver.B0 | FeedPlayContextObserver.FLAG_PausePlay | FeedPlayContextObserver.S0 | FeedPlayContextObserver.F0 | FeedPlayContextObserver.FLAG_RenderFirstFrame;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void eN(FeedPlayingParam feedPlayingParam) {
                FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void wm(FeedResumeParam feedResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yF(boolean z) {
                FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void I1(FeedTryPreRenderParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ks(FeedSeekStartParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void PJ(FeedSeekEndParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void SL(FeedSubtitleInfoParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void a4(FeedPlayStopParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                commerceAdComponent.f9141m = false;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void In(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                CommerceAdComponent commerceAdComponent2 = commerceAdComponent;
                commerceAdComponent2.f9141m = false;
                param.LJIIIIZZ(Integer.valueOf(commerceAdComponent2.j));
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LI(FeedPausePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                if (interfaceC1659530tB6.getContextP() == null) {
                    return;
                }
                commerceAdComponent.q = System.currentTimeMillis();
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam param) {
                Aweme aweme;
                int showMaskTimes;
                Intrinsics.checkNotNullParameter(param, "param");
                Object obj = param.LIZ().get("last_aweme");
                if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null && aweme.isAd()) {
                    CommerceAdComponent commerceAdComponent2 = commerceAdComponent;
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ != null) {
                        showMaskTimes = awemeRawAdLIZIZ.getShowMaskTimes();
                    } else {
                        showMaskTimes = 0;
                    }
                    commerceAdComponent2.l = showMaskTimes;
                    commerceAdComponent.k = C0Y1L.LIZIZ().LJFF;
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yD(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                CommerceAdComponent commerceAdComponent2 = commerceAdComponent;
                if (commerceAdComponent2.f9141m) {
                    commerceAdComponent2.p = -1L;
                    commerceAdComponent2.q = -1L;
                    commerceAdComponent2.o = System.currentTimeMillis();
                }
                CommerceAdComponent commerceAdComponent3 = commerceAdComponent;
                commerceAdComponent3.f9141m = false;
                commerceAdComponent3.n = true;
                param.LJ(commerceAdComponent3.j);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void OG(FeedPlayReadyParam param) {
                Aweme aweme;
                int showMaskTimes;
                Intrinsics.checkNotNullParameter(param, "param");
                commerceAdComponent.n = true;
                if (!C21621719cq.LJJIII(param.LJ())) {
                    return;
                }
                IFeedViewHolder iFeedViewHolderLJ = param.LJ();
                if (iFeedViewHolderLJ != null) {
                    aweme = iFeedViewHolderLJ.getAweme();
                } else {
                    aweme = null;
                }
                CommerceAdComponent commerceAdComponent2 = commerceAdComponent;
                if (commerceAdComponent2.p != -1) {
                    commerceAdComponent2.p = -1L;
                }
                commerceAdComponent2.o = System.currentTimeMillis();
                commerceAdComponent.q = -1L;
                if (aweme != null && aweme.isAd()) {
                    CommerceAdComponent commerceAdComponent3 = commerceAdComponent;
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ != null) {
                        showMaskTimes = awemeRawAdLIZIZ.getShowMaskTimes();
                    } else {
                        showMaskTimes = 0;
                    }
                    commerceAdComponent3.l = showMaskTimes;
                }
                commerceAdComponent.k = 0;
                C0Y1L.LIZIZ().LJI = false;
                C0Y1L.LIZIZ().LJII = false;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void cI(FeedPlayFailedParam param) {
                final IFeedViewHolder currentViewHolderP;
                final Aweme aweme;
                final Video video;
                Intrinsics.checkNotNullParameter(param, "param");
                if (ViewLeakFixV3.LIZ()) {
                    currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP();
                } else {
                    Object obj = param.LIZ().get("view_holder");
                    if (obj instanceof IFeedViewHolder) {
                        currentViewHolderP = (IFeedViewHolder) obj;
                    } else {
                        currentViewHolderP = null;
                    }
                }
                final CommerceAdComponent commerceAdComponent2 = commerceAdComponent;
                final MediaError mediaErrorLIZJ = param.LIZJ();
                commerceAdComponent2.getClass();
                if (currentViewHolderP != null && (aweme = currentViewHolderP.getAweme()) != null && (video = aweme.getVideo()) != null && video.getPlayAddr() != null) {
                    Worker.postWorker(new Runnable() { // from class: X.14C7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException, IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                            IFeedViewHolder iFeedViewHolder;
                            JSONObject jSONObject;
                            Long creativeId;
                            String playerVersion;
                            String bitRatedRatioUri;
                            String strLIZ;
                            boolean z;
                            C20141413kf c20141413kf;
                            Field declaredField;
                            AtomicInteger atomicInteger;
                            int iIntValue;
                            C09DR c09drLJ;
                            JSONObject jSONObject2 = new JSONObject();
                            String logExtra = null;
                            try {
                                jSONObject2.put("sourceId", mediaErrorLIZJ.sourceId);
                                jSONObject2.put("errorCode", mediaErrorLIZJ.errorCode);
                                jSONObject2.put("errorExtra", mediaErrorLIZJ.errorExtra);
                                jSONObject2.put("h265", mediaErrorLIZJ.codecType);
                                IFeedViewHolder iFeedViewHolderLJIIL = ((PlayerControllerV2) commerceAdComponent2.a.feedPlayerContext().LIZIZ.mPlayerController).LJIIL();
                                if (iFeedViewHolderLJIIL != null && (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) != null) {
                                    playerVersion = c09drLJ.getPlayerVersion();
                                } else {
                                    playerVersion = null;
                                }
                                jSONObject2.put("playerVersion", playerVersion);
                                C2178221A6n c2178221A6n = C14CC.LIZ;
                                jSONObject2.put("netWorkQuality", c2178221A6n.LIZIZ().toString());
                                jSONObject2.put("netWorkSpeed", (int) c2178221A6n.LIZJ());
                                jSONObject2.put("playUrl", JsonParseUtils.LIZLLL(video.getProperPlayAddr()));
                                jSONObject2.put("playUrlIsLowBr", video.isLowBr());
                                jSONObject2.put("video_duration", video.getDuration());
                                C702002hr.LIZ(jSONObject2);
                                Object obj2 = mediaErrorLIZJ.extraInfo;
                                if (obj2 != null) {
                                    jSONObject2.put("extraInfo", obj2.toString());
                                }
                                File fileLJIIIIZZ = FileHelper.LJIIIIZZ(FileHelper.LJIIJJI());
                                VideoUrlModel properPlayAddr = video.getProperPlayAddr();
                                String str = "";
                                if (properPlayAddr == null || (bitRatedRatioUri = properPlayAddr.getBitRatedRatioUri()) == null) {
                                    bitRatedRatioUri = "";
                                }
                                if (C1020003s3.LIZIZ(bitRatedRatioUri)) {
                                    strLIZ = "";
                                } else {
                                    strLIZ = C20063913Vq.LIZ(bitRatedRatioUri);
                                }
                                if (fileLJIIIIZZ != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(fileLJIIIIZZ.getPath());
                                    sb.append('/');
                                    sb.append(strLIZ);
                                    String string = new C14C9(StringBuilderCache.release(sb)).toString();
                                    if (string != null) {
                                        str = string;
                                    }
                                }
                                jSONObject2.put("file", str);
                                jSONObject2.put("play_sdcard_writable", FileHelper.LJIILLIIL());
                                jSONObject2.put("play_network_available", NetworkStateManager.getInstance().LIZ());
                                try {
                                    long jLJII = BdFileSystem.LJII(C840820Wrt.LIZJ());
                                    long j = 0;
                                    if (jLJII == -1) {
                                        jLJII = 0;
                                    }
                                    jSONObject2.put("play_free_space", (jLJII / 1024) / 1024);
                                    Context contextLIZJ = C840820Wrt.LIZJ();
                                    if (Environment.getDataDirectory() != null) {
                                        try {
                                            StatFs statFs = new StatFs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(contextLIZJ).getParent());
                                            long blockSizeLong = statFs.getBlockSizeLong() * BdFileSystem.LIZ(statFs);
                                            if (blockSizeLong != -1) {
                                                j = blockSizeLong;
                                            }
                                        } catch (IllegalArgumentException unused) {
                                        }
                                    }
                                    jSONObject2.put("play_all_space", (j / 1024) / 1024);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.CommerceAdComponent$onPlayFailedInner$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                                jSONObject2.put("play_diskcache", false);
                                if (Proxy.LIZ != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                jSONObject2.put("play_diskLruCache", z);
                                try {
                                    Field declaredField2 = C20141413kf.class.getDeclaredField("LJIILJJIL");
                                    if (declaredField2 != null) {
                                        declaredField2.setAccessible(true);
                                        Object obj3 = declaredField2.get(null);
                                        if ((obj3 instanceof C20141413kf) && (c20141413kf = (C20141413kf) obj3) != null && (declaredField = C20141413kf.class.getDeclaredField("LIZJ")) != null) {
                                            declaredField.setAccessible(true);
                                            Object obj4 = declaredField.get(c20141413kf);
                                            if (obj4 instanceof AtomicInteger) {
                                                atomicInteger = (AtomicInteger) obj4;
                                            } else {
                                                atomicInteger = null;
                                            }
                                            if (atomicInteger != null) {
                                                iIntValue = atomicInteger.intValue();
                                            } else {
                                                iIntValue = -1;
                                            }
                                            jSONObject2.put("proxyserver_state", iIntValue);
                                        }
                                    }
                                } catch (Error e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.f.CommerceAdComponent$onPlayFailedInner$1", "ru", "java/lang/Error", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                } catch (Exception e3) {
                                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com1.f.CommerceAdComponent$onPlayFailedInner$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                }
                            } catch (Exception e4) {
                                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com1.f.CommerceAdComponent$onPlayFailedInner$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                            }
                            IFeedViewHolder iFeedViewHolder2 = currentViewHolderP;
                            if (iFeedViewHolder2 != null && C21621719cq.LJIIJ(iFeedViewHolder2.getAweme())) {
                                try {
                                    jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                                    Aweme aweme2 = aweme;
                                    jSONObject.put("aweme_id", aweme2.getAid());
                                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
                                    if (awemeRawAdLIZIZ != null) {
                                        creativeId = awemeRawAdLIZIZ.getCreativeId();
                                    } else {
                                        creativeId = null;
                                    }
                                    jSONObject.put("creative_id", creativeId);
                                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
                                    if (awemeRawAdLIZIZ2 != null) {
                                        logExtra = awemeRawAdLIZIZ2.getLogExtra();
                                    }
                                    jSONObject.put("log_extra", logExtra);
                                } catch (Exception e5) {
                                    CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.com1.f.CommerceAdComponent$onPlayFailedInner$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    jSONObject = new JSONObject();
                                }
                                TerminalMonitor.monitorStatusRate("aweme_ad_media_play_error_rate", 1, jSONObject);
                                TerminalMonitor.monitorStatusRate("aweme_ad_media_play_error", 1, jSONObject);
                                FeedRawAdLogServiceImpl.LJLLI().LJJJJJL(commerceAdComponent2.a.getContextP(), aweme);
                            }
                            if (NetworkStateManager.getInstance().LIZ() && (iFeedViewHolder = currentViewHolderP) != null && C21621719cq.LJIIJJI(iFeedViewHolder.getAweme())) {
                                C427540Gir.LIZ(1, 1, aweme);
                                JSONObject jSONObject3 = new JSONObject();
                                try {
                                    jSONObject3.put("alarm_reason", "fail_to_play");
                                    jSONObject3.put("group_id", aweme.getAid());
                                } catch (Exception e6) {
                                    CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.com1.f.CommerceAdComponent$onPlayFailedInner$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                                }
                                MobClick mobClickObtain = MobClick.obtain();
                                mobClickObtain.setEventName("ad_alarm");
                                mobClickObtain.setLabelName("homepage_hot");
                                mobClickObtain.setJsonObject(jSONObject3);
                                MobClickHelper.onEvent(mobClickObtain);
                            }
                        }
                    });
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam param) {
                IFeedViewHolder currentViewHolderP;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(param, "param");
                commerceAdComponent.p = -1L;
                C0Y1L.LIZIZ().LJFF = commerceAdComponent.k;
                Object obj = null;
                if (ViewLeakFixV3.LIZ()) {
                    currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP();
                } else {
                    Object obj2 = param.LIZ().get("view_holder");
                    if (obj2 instanceof IFeedViewHolder) {
                        currentViewHolderP = (IFeedViewHolder) obj2;
                    } else {
                        currentViewHolderP = null;
                    }
                }
                Object obj3 = param.LIZ().get("is_check_ad_mask");
                if (!(obj3 instanceof Boolean)) {
                    obj3 = null;
                }
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(obj3, bool)) {
                    if (currentViewHolderP != null) {
                        aweme = currentViewHolderP.getAweme();
                    } else {
                        aweme = null;
                    }
                    if (CommonAdDataBaseUtils.LJJLIIIJL(aweme)) {
                        C1030420coP.LIZJ().LIZLLL(commerceAdComponent.j);
                    }
                    if (MiniAppDataUtils.LIZIZ(aweme)) {
                        C1030420coP.LIZJ().LIZLLL(commerceAdComponent.j);
                    }
                    Object obj4 = param.LIZ().get("is_show_ad_mask");
                    if (!(obj4 instanceof Boolean)) {
                        obj4 = null;
                    }
                    if (Intrinsics.areEqual(obj4, bool)) {
                        Object obj5 = param.LIZ().get("is_show_ad_layout");
                        if (obj5 instanceof Boolean) {
                            obj = obj5;
                        }
                        if (Intrinsics.areEqual(obj, bool)) {
                            commerceAdComponent.f9141m = true;
                            C0Y1L.LIZIZ().LIZLLL = true;
                            C0Y1L.LIZIZ().LJ = true;
                        } else {
                            commerceAdComponent.l++;
                        }
                    }
                }
                commerceAdComponent.o = System.currentTimeMillis();
            }

            /* JADX WARN: Removed duplicated region for block: B:38:0x009c  */
            /* JADX WARN: Removed duplicated region for block: B:78:0x0138 A[PHI: r5 r6
              0x0138: PHI (r5v4 boolean) = (r5v3 boolean), (r5v3 boolean), (r5v6 boolean), (r5v6 boolean), (r5v6 boolean) binds: [B:75:0x0132, B:76:0x0134, B:37:0x009a, B:39:0x00a0, B:52:0x00cc] A[DONT_GENERATE, DONT_INLINE]
              0x0138: PHI (r6v3 boolean) = (r6v2 boolean), (r6v2 boolean), (r6v5 boolean), (r6v5 boolean), (r6v5 boolean) binds: [B:75:0x0132, B:76:0x0134, B:37:0x009a, B:39:0x00a0, B:52:0x00cc] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:83:0x0140  */
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void nm(com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam r9) {
                /*
                    Method dump skipped, instructions count: 349
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1684590tpW.nm(com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam):void");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        C09DR c09dr = (C09DR) aLambdaS558S0200000_33.l1;
        if (c09dr != null) {
            c09dr.LJLZ((InterfaceC1689750txq) aLambdaS558S0200000_33.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        C09DR c09dr = (C09DR) aLambdaS558S0200000_33.l1;
        if (c09dr != null) {
            c09dr.LLJIJIL((InterfaceC1689750txq) aLambdaS558S0200000_33.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        ((FeedEpisodeActionPresenter) aLambdaS558S0200000_33.l1).LJJJJLI((Aweme) aLambdaS558S0200000_33.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        final CommerceAdComponent commerceAdComponent = (CommerceAdComponent) aLambdaS558S0200000_33.l1;
        final InterfaceC1659530tB6 interfaceC1659530tB6 = (InterfaceC1659530tB6) aLambdaS558S0200000_33.l0;
        return new InterfaceC1690480tz1() { // from class: X.0tpX
            @Override // X.InterfaceC1690480tz1
            public final void LIZJ(boolean z) {
            }

            @Override // X.InterfaceC1690480tz1
            public final void LJJIIJ() {
                commerceAdComponent.q = System.currentTimeMillis();
            }

            @Override // X.InterfaceC1690480tz1
            public final void LJ(IFeedViewHolder iFeedViewHolder) {
                commerceAdComponent.getClass();
                C21615119bm c21615119bmLJL = CommerceAdComponent.LJL(iFeedViewHolder);
                if (c21615119bmLJL != null) {
                    c21615119bmLJL.LJIIJ();
                }
            }

            @Override // X.InterfaceC1690480tz1
            public final void LJII(IFeedViewHolder iFeedViewHolder) {
                Aweme aweme;
                if (iFeedViewHolder != null) {
                    aweme = iFeedViewHolder.getAweme();
                } else {
                    aweme = null;
                }
                commerceAdComponent.getClass();
                C21615119bm c21615119bmLJL = CommerceAdComponent.LJL(iFeedViewHolder);
                if (aweme != null && c21615119bmLJL != null) {
                    CommerceAdComponent commerceAdComponent2 = commerceAdComponent;
                    if (!commerceAdComponent2.f9141m) {
                        commerceAdComponent2.LJJZ();
                        c21615119bmLJL.LJ(commerceAdComponent.j + 1, commerceAdComponent.LJLIL(), aweme.getAid());
                    }
                }
            }

            @Override // X.InterfaceC1690480tz1
            public final void LJJ(IFeedViewHolder iFeedViewHolder, Aweme aweme) {
                Aweme aweme2;
                AwemeRawAd awemeRawAdLIZIZ;
                boolean zLIZ;
                boolean z = false;
                if (commerceAdComponent.n) {
                    LJJJJIZL(aweme, false, iFeedViewHolder);
                }
                CommerceAdComponent commerceAdComponent2 = commerceAdComponent;
                commerceAdComponent2.j = 0;
                commerceAdComponent2.n = false;
                if (iFeedViewHolder != null && (aweme2 = iFeedViewHolder.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                    AdEventData adEventData = awemeRawAdLIZIZ.getAdEventData();
                    if (adEventData != null) {
                        zLIZ = C1020003s3.LIZ(adEventData.getTokenType(), "ec_scroll");
                    } else {
                        zLIZ = false;
                        if (awemeRawAdLIZIZ == null) {
                            return;
                        }
                    }
                    if (C2401111IsM.LIZIZ.LLIIL(aweme2, commerceAdComponent.getEventType())) {
                        z = true;
                    }
                    InterfaceC1659530tB6 interfaceC1659530tB62 = interfaceC1659530tB6;
                    if (awemeRawAdLIZIZ.getAdStyleType() == 25 || awemeRawAdLIZIZ.getAdStyleType() == 27 || zLIZ || z) {
                        interfaceC1659530tB62.feedPlayerContext().LIZIZ.getBaseVariables().LJIIJ(aweme2);
                    }
                }
            }

            @Override // X.InterfaceC1690480tz1
            public final void LJJJJIZL(Aweme aweme, boolean z, IFeedViewHolder iFeedViewHolder) {
                String aid;
                InterfaceC1668730tPw commerceDelegate;
                BaseListFragmentPanel baseListFragmentPanel;
                CommerceAdComponent commerceAdComponent2 = commerceAdComponent;
                commerceAdComponent2.LJJZ();
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                long jLJLIL = commerceAdComponent2.LJLIL();
                if (C21621719cq.LJIILJJIL(iFeedViewHolder)) {
                    InterfaceC1659530tB6 interfaceC1659530tB62 = commerceAdComponent2.a;
                    IFeedViewHolder viewHolderByAwemeId = null;
                    String aid2 = null;
                    viewHolderByAwemeId = null;
                    if ((interfaceC1659530tB62 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB62) != null) {
                        if (aweme != null) {
                            aid2 = aweme.getAid();
                        }
                        viewHolderByAwemeId = baseListFragmentPanel.getViewHolderByAwemeId(aid2);
                    }
                    if (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null && viewHolderByAwemeId != null && (commerceDelegate = viewHolderByAwemeId.getCommerceDelegate()) != null) {
                        commerceDelegate.LLLLJI(commerceAdComponent2.getContext(), aweme, jLJLIL, commerceAdComponent2.j + 1);
                    }
                }
                if (C21621719cq.LJJIII(iFeedViewHolder)) {
                    Intrinsics.checkNotNull(iFeedViewHolder);
                    C21615119bm c21615119bmLJL = CommerceAdComponent.LJL(iFeedViewHolder);
                    if (c21615119bmLJL != null && !commerceAdComponent2.f9141m) {
                        int i = commerceAdComponent2.j + 1;
                        if (CommonAdDataBaseUtils.LJJJJJL(commerceAdComponent2.getEventType())) {
                            i = commerceAdComponent2.k + 1;
                        }
                        if (z && aweme != null) {
                            c21615119bmLJL.LJIIL(aweme.getAid(), i, jLJLIL, aweme);
                        } else {
                            c21615119bmLJL.LJIIL(aid, i, jLJLIL, aweme);
                        }
                    }
                    commerceAdComponent2.a.feedPlayerContext().LIZIZ.getBaseVariables().LJIIJ(iFeedViewHolder.getAweme());
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        super/*com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent*/.LLI((C1693640u47) aLambdaS558S0200000_33.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        ((FeedPaymentCard2BtnPresenter) aLambdaS558S0200000_33.l1).LJJLIIIJ((EntertainmentButtonInfo) aLambdaS558S0200000_33.l0, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        ((FeedPaymentCard2BtnPresenter) aLambdaS558S0200000_33.l1).LJJLIIIJ((EntertainmentButtonInfo) aLambdaS558S0200000_33.l0, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        ((FeedPaymentCard2BtnPresenter) aLambdaS558S0200000_33.l1).LJJLIIIJ((EntertainmentButtonInfo) aLambdaS558S0200000_33.l0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        ((FeedPaymentCard2BtnPresenter) aLambdaS558S0200000_33.l1).LJJLIIIJ((EntertainmentButtonInfo) aLambdaS558S0200000_33.l0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        ((FeedPaymentCard2BtnPresenter) aLambdaS558S0200000_33.l1).LJJLIIIJ((EntertainmentButtonInfo) aLambdaS558S0200000_33.l0, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        ((FeedPaymentCard2BtnPresenter) aLambdaS558S0200000_33.l1).LJJLIIIJ((EntertainmentButtonInfo) aLambdaS558S0200000_33.l0, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        ((InterfaceC791210Uu4) aLambdaS558S0200000_33.l0).accept((Double) aLambdaS558S0200000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        ((RTSFeedPlayletAutoPlayViewModel) aLambdaS558S0200000_33.l1).LJJIIZI((Aweme) aLambdaS558S0200000_33.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        HorizonModel horizonModel = (HorizonModel) aLambdaS558S0200000_33.l0;
        Intrinsics.checkNotNull(horizonModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel");
        return Boolean.valueOf(C1660490tCe.LJIILL((CommonHorizonModel) horizonModel, ((NormalPhotosListPlayer) aLambdaS558S0200000_33.l1).o.getCurrentPosition()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        SlidesProgressBarDecorator slidesProgressBarDecorator = (SlidesProgressBarDecorator) aLambdaS558S0200000_33.l1;
        Aweme aweme = (Aweme) aLambdaS558S0200000_33.l0;
        slidesProgressBarDecorator.getClass();
        SlidesProgressBarDecorator.LIZJ(aweme, "resource_loading_failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        StoryProgressPresenter storyProgressPresenter = (StoryProgressPresenter) aLambdaS558S0200000_33.l1;
        Pair<Float, String> pair = (Pair) aLambdaS558S0200000_33.l0;
        Intrinsics.checkNotNull(pair);
        storyProgressPresenter.q0(pair);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from((Activity) aLambdaS558S0200000_33.l0);
        ((AbstractC1697060u9d) aLambdaS558S0200000_33.l1).LIZIZ();
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d325b, null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        ((Function0) aLambdaS558S0200000_33.l0).invoke();
        ((C1672810tWW) aLambdaS558S0200000_33.l1).LJIIL(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        ((InterfaceC1664930tJo) aLambdaS558S0200000_33.l0).LIZ().setBackground((GradientDrawable) aLambdaS558S0200000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        FeedBottomMRelatedVideoBarProvider feedBottomMRelatedVideoBarProvider = (FeedBottomMRelatedVideoBarProvider) aLambdaS558S0200000_33.l1;
        VideoItemParams videoItemParams = (VideoItemParams) aLambdaS558S0200000_33.l0;
        feedBottomMRelatedVideoBarProvider.getClass();
        FeedBottomMRelatedVideoBarProvider.LJIIZILJ(videoItemParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        return ((InterfaceC1659530tB6) aLambdaS558S0200000_33.l0).getScrollSwitchStateManagerP(((PadPIPComponent) aLambdaS558S0200000_33.l1).LJJLIIJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        QUIManager qUIManager = (QUIManager) aLambdaS558S0200000_33.l1;
        QUIModule qUIModule = (QUIModule) aLambdaS558S0200000_33.l0;
        qUIManager.setVisibility(qUIModule, qUIModule.getVisibility$kiwi_release());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        C1672170tVU.LIZ(0L, ((QUIManager) aLambdaS558S0200000_33.l1).getUiManagerKey(), ((QUIModule) aLambdaS558S0200000_33.l0).getModuleKey(), AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "buildModule.start");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        C1672170tVU.LIZ(0L, ((QUIManager) aLambdaS558S0200000_33.l1).getUiManagerKey(), ((QUIModule) aLambdaS558S0200000_33.l0).getModuleKey(), AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "initModule.start");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        QUIModule qUIModule = (QUIModule) aLambdaS558S0200000_33.l1;
        qUIModule.setVisibility$kiwi_release(qUIModule.visibility((QModel) aLambdaS558S0200000_33.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        C1672170tVU.LIZ(0L, ((QUIManager) aLambdaS558S0200000_33.l0).getUiManagerKey(), ((QUIModule) aLambdaS558S0200000_33.l1).getModuleKey(), AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "init module");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        C09DR c09dr = ((LandscapePiPBgPlayPresenter) aLambdaS558S0200000_33.l1).i;
        if (c09dr != null) {
            c09dr.LJLZ((InterfaceC1689750txq) aLambdaS558S0200000_33.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        C09DR c09dr = ((LandscapePiPBgPlayPresenter) aLambdaS558S0200000_33.l1).i;
        if (c09dr != null) {
            c09dr.LLJIJIL((InterfaceC1689750txq) aLambdaS558S0200000_33.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        C09DR c09dr = ((LandscapeKeepBgPlayPresenter) aLambdaS558S0200000_33.l1).w;
        if (c09dr != null) {
            c09dr.LJLZ((InterfaceC1689750txq) aLambdaS558S0200000_33.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        C09DR c09dr = ((LandscapeKeepBgPlayPresenter) aLambdaS558S0200000_33.l1).w;
        if (c09dr != null) {
            c09dr.LLJIJIL((InterfaceC1689750txq) aLambdaS558S0200000_33.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        View view = (View) aLambdaS558S0200000_33.l0;
        PlayableVideoCardHolder playableVideoCardHolder = (PlayableVideoCardHolder) aLambdaS558S0200000_33.l1;
        return new C1687210ttk(view, playableVideoCardHolder.k, playableVideoCardHolder.i, playableVideoCardHolder.getAdapterPosition());
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        Context context = (Context) aLambdaS558S0200000_33.l0;
        final MLChannelGestureContainer mLChannelGestureContainer = (MLChannelGestureContainer) aLambdaS558S0200000_33.l1;
        return new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.0tqZ
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                MLChannelGestureContainer mLChannelGestureContainer2 = mLChannelGestureContainer;
                if (!mLChannelGestureContainer2.v) {
                    MLChannelGestureDispatcher mLChannelGestureDispatcher = mLChannelGestureContainer2.u;
                    if (mLChannelGestureDispatcher != null) {
                        Iterator it = ((List) mLChannelGestureDispatcher.LIZ.getValue()).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1685250tqa) it.next()).LIZ();
                        }
                    }
                    MLChannelGestureContainer mLChannelGestureContainer3 = mLChannelGestureContainer;
                    mLChannelGestureContainer3.v = true;
                    mLChannelGestureContainer3.w = true;
                }
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        return new C1701130uGC((InterfaceC1659530tB6) aLambdaS558S0200000_33.l0, (C1695010u6K) ((RTSPlayletVideoAutoPlayComponent) aLambdaS558S0200000_33.l1).j.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        return new C1701210uGK((InterfaceC1659530tB6) aLambdaS558S0200000_33.l0, (C1697370uA8) ((RTSPlayletVideoAutoPlayComponent) aLambdaS558S0200000_33.l1).k.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        InterfaceC1659530tB6 interfaceC1659530tB6 = (InterfaceC1659530tB6) aLambdaS558S0200000_33.l0;
        return new C1701110uGA(interfaceC1659530tB6, new RTSFeedPlayletAutoPlayContextImpl(interfaceC1659530tB6, (C1695010u6K) ((RTSPlayletVideoAutoPlayComponent) aLambdaS558S0200000_33.l1).j.getValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        PlayletPlayIAAPageTask playletPlayIAAPageTask = (PlayletPlayIAAPageTask) aLambdaS558S0200000_33.l1;
        C1697090u9g.LJIILJJIL(playletPlayIAAPageTask.LIZIZ, "ce_iaacontent_freeenter_close", playletPlayIAAPageTask.LJ((Aweme) aLambdaS558S0200000_33.l0), null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        final BulletContainerView bulletContainerView = (BulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((BulletHolderContainerView) aLambdaS558S0200000_33.l1, R.id.csh);
        Activity activity = ViewUtils.getActivity((Context) aLambdaS558S0200000_33.l0);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        Lifecycle lifecycle = ((ComponentActivity) activity).getLifecycle();
        final BulletHolderContainerView bulletHolderContainerView = (BulletHolderContainerView) aLambdaS558S0200000_33.l1;
        lifecycle.addObserver(new GenericLifecycleObserver(bulletHolderContainerView, bulletContainerView) { // from class: X.0tdP
            public final /* synthetic */ BulletContainerView a;

            {
                this.a = bulletContainerView;
                bulletHolderContainerView.p = this;
            }

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (C276520Alr.LIZ[event.ordinal()] == 1) {
                    this.a.release();
                }
            }
        });
        return bulletContainerView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        String tabName;
        C0CX4 c0cx4 = FeedBottomBarReverseConfig.LIZ;
        String str = ((BottomBarInfo) aLambdaS558S0200000_33.l0).id;
        String eventType = ((VideoItemParams) aLambdaS558S0200000_33.l1).getEventType();
        FeedParam feedParamLJJ = ((VideoItemParams) aLambdaS558S0200000_33.l1).LJJ();
        if (feedParamLJJ != null) {
            tabName = feedParamLJJ.getTabName();
        } else {
            tabName = null;
        }
        return Boolean.valueOf(!FeedBottomBarReverseConfig.LIZ(str, eventType, tabName));
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        String strLJIJJLI;
        boolean z;
        Aweme aweme = ((VideoItemParams) aLambdaS558S0200000_33.l1).getAweme();
        IBottomBarProvider iBottomBarProvider = (IBottomBarProvider) aLambdaS558S0200000_33.l0;
        if (iBottomBarProvider != null) {
            strLJIJJLI = iBottomBarProvider.LJIJJLI();
        } else {
            strLJIJJLI = null;
        }
        if (C19QB.LIZ(aweme, strLJIJJLI) && P0GovMediaSwitchV2.LIZ()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        Sequence<View> children = ViewGroupKt.getChildren((TemplateTagContainer) aLambdaS558S0200000_33.l1);
        Object obj = aLambdaS558S0200000_33.l0;
        for (KeyEvent.Callback callback : children) {
            if (callback instanceof InterfaceC687070QqU) {
                ((InterfaceC687070QqU) callback).release(obj);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        Sequence<View> children = ViewGroupKt.getChildren((TemplateTagView) aLambdaS558S0200000_33.l1);
        Object obj = aLambdaS558S0200000_33.l0;
        for (KeyEvent.Callback callback : children) {
            if (callback instanceof InterfaceC687070QqU) {
                ((InterfaceC687070QqU) callback).release(obj);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        String uiManagerKey = ((QUIManager) aLambdaS558S0200000_33.l1).getUiManagerKey();
        String moduleKey = ((QUIModule) aLambdaS558S0200000_33.l0).getModuleKey();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createView.start: ");
        sb.append(((QUIModule) aLambdaS558S0200000_33.l0).getModuleKey());
        C1672170tVU.LIZ(0L, uiManagerKey, moduleKey, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        ((QLiveData) aLambdaS558S0200000_33.l1).mValue = aLambdaS558S0200000_33.l0;
        ((QLiveData) aLambdaS558S0200000_33.l1).liveData.setValue(aLambdaS558S0200000_33.l0);
        MutableLiveData mutableLiveData = ((QLiveData) aLambdaS558S0200000_33.l1).delayLiveData;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(aLambdaS558S0200000_33.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        String eventType;
        PlayletIAATaskComponent playletIAATaskComponent = (PlayletIAATaskComponent) aLambdaS558S0200000_33.l1;
        Aweme aweme = (Aweme) aLambdaS558S0200000_33.l0;
        CompilationPageParam compilationPageParamLJII = playletIAATaskComponent.LJII();
        if (compilationPageParamLJII != null) {
            eventType = compilationPageParamLJII.getEventType();
        } else {
            eventType = null;
        }
        C1697090u9g.LJIILJJIL(eventType, "ce_iaacontent_freeenter_close", playletIAATaskComponent.LJIIIIZZ(aweme), null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        InterfaceC1699710uDu interfaceC1699710uDu;
        ActivityResultCaller fragmentP = ((IDetailFeedContext) aLambdaS558S0200000_33.l0).getFeedContext().getFragmentP();
        if (!(fragmentP instanceof InterfaceC1699710uDu) || (interfaceC1699710uDu = (InterfaceC1699710uDu) fragmentP) == null) {
            return null;
        }
        SelectionDialogComponent selectionDialogComponent = (SelectionDialogComponent) aLambdaS558S0200000_33.l1;
        C1299380joD c1299380joD = PadSplitCompilationDialogFragment.Companion;
        MixVideoParam mixVideoParamLJI = selectionDialogComponent.LJI();
        c1299380joD.getClass();
        PadSplitCompilationDialogFragment padSplitCompilationDialogFragment = new PadSplitCompilationDialogFragment();
        padSplitCompilationDialogFragment.setMixFlowProvider(interfaceC1699710uDu);
        padSplitCompilationDialogFragment.setMixParam(mixVideoParamLJI);
        padSplitCompilationDialogFragment.setCompilationActivity(selectionDialogComponent.LIZ());
        selectionDialogComponent.LJIIJ(padSplitCompilationDialogFragment);
        return padSplitCompilationDialogFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        InterfaceC1699710uDu interfaceC1699710uDu;
        ActivityResultCaller fragmentP = ((IDetailFeedContext) aLambdaS558S0200000_33.l0).getFeedContext().getFragmentP();
        if (!(fragmentP instanceof InterfaceC1699710uDu) || (interfaceC1699710uDu = (InterfaceC1699710uDu) fragmentP) == null) {
            return null;
        }
        SelectionDialogComponent selectionDialogComponent = (SelectionDialogComponent) aLambdaS558S0200000_33.l1;
        C1699290uDE c1699290uDE = CompilationDialogFragment.Companion;
        MixVideoParam mixVideoParamLJI = selectionDialogComponent.LJI();
        c1699290uDE.getClass();
        CompilationDialogFragment compilationDialogFragment = new CompilationDialogFragment();
        compilationDialogFragment.setMixFlowProvider(interfaceC1699710uDu);
        compilationDialogFragment.setMixParam(mixVideoParamLJI);
        selectionDialogComponent.LJIIJ(compilationDialogFragment);
        return compilationDialogFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        AbsDoubleColumnHolder absDoubleColumnHolder;
        View view;
        if (((MLChannelStaticCardModel) aLambdaS558S0200000_33.l0).e && (view = (absDoubleColumnHolder = (AbsDoubleColumnHolder) aLambdaS558S0200000_33.l1).itemView) != null) {
            C112K c112k = C112J.LIZJ;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C112J c112jLIZ = C112K.LIZ(c112k, context, absDoubleColumnHolder);
            PopViewManager.LJIIIIZZ(absDoubleColumnHolder, new String[]{"ml_channel_card_click_guide_holder"}, new ALambdaS864S0100000_33(absDoubleColumnHolder, 602));
            PopViewManager.LJIIJJI(c112jLIZ, CardClickGuideTrigger.LIZ);
        }
        ((AbsDoubleColumnHolder) aLambdaS558S0200000_33.l1).t2();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        FeedLVideoAdsBlurCoverPresenter feedLVideoAdsBlurCoverPresenter = (FeedLVideoAdsBlurCoverPresenter) aLambdaS558S0200000_33.l1;
        View view = (View) aLambdaS558S0200000_33.l0;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.lighten.loader.SmartImageView");
        feedLVideoAdsBlurCoverPresenter.E = (SmartImageView) view;
        SmartImageView smartImageView = ((FeedLVideoAdsBlurCoverPresenter) aLambdaS558S0200000_33.l1).E;
        if (smartImageView != null) {
            ViewExtensionsKt.makeGone(smartImageView);
        }
        ((FeedLVideoAdsBlurCoverPresenter) aLambdaS558S0200000_33.l1).G = -1.0f;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        QUIManager uiManager;
        if (C1693080u3D.LJIIJ((Aweme) aLambdaS558S0200000_33.l0) && !C1693090u3E.LIZLLL((Aweme) aLambdaS558S0200000_33.l0)) {
            QContext qContext = ((FeedLVideoAdsPaymentBlockPresenter) aLambdaS558S0200000_33.l1).getQContext();
            if (qContext != null && (uiManager = qContext.getUiManager()) != null) {
                uiManager.setVisibility(DanmakuVerticalEntrance.class, 8);
            }
            ((FeedLVideoAdsPaymentBlockPresenter) aLambdaS558S0200000_33.l1).I = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        FeedPaymentTagPresenterV2 feedPaymentTagPresenterV2 = (FeedPaymentTagPresenterV2) aLambdaS558S0200000_33.l1;
        if (feedPaymentTagPresenterV2.f == null) {
            feedPaymentTagPresenterV2.LJJLIIIJILLIZJL();
        }
        ((FeedPaymentTagPresenterV2) aLambdaS558S0200000_33.l1).LJJLL((VideoItemParams) aLambdaS558S0200000_33.l0, null);
        ((FeedPaymentTagPresenterV2) aLambdaS558S0200000_33.l1).LJJLI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        C1655810t56 c1655810t56;
        QLiveData<Integer> qLiveData;
        Integer value;
        FeedPinchPresenterV2 feedPinchPresenterV2 = (FeedPinchPresenterV2) aLambdaS558S0200000_33.l1;
        InterfaceC1657860t8P interfaceC1657860t8P = feedPinchPresenterV2.n;
        boolean z = true;
        if (interfaceC1657860t8P == null || interfaceC1657860t8P.Vq(feedPinchPresenterV2.k) != 0 || (C21629519e6.LJJJIL(((C1658270t94) aLambdaS558S0200000_33.l0).LJII) && ((c1655810t56 = ((FeedPinchPresenterV2) aLambdaS558S0200000_33.l1).f) == null || (qLiveData = c1655810t56.z) == null || (value = qLiveData.getValue()) == null || value.intValue() != 0))) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment = (SeriesVideoPlayDetailPageFragment) aLambdaS558S0200000_33.l1;
        seriesVideoPlayDetailPageFragment.H3.bind(PlayletBottomRootModule.class, new DetailAwemeQModel((Aweme) aLambdaS558S0200000_33.l0, seriesVideoPlayDetailPageFragment.u.LLILIL(), ((SeriesVideoPlayDetailPageFragment) aLambdaS558S0200000_33.l1).q.getEventType()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        PlayletInnerStickyBottomPresenter playletInnerStickyBottomPresenter = (PlayletInnerStickyBottomPresenter) aLambdaS558S0200000_33.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadFail, error: ");
        sb.append(((Throwable) aLambdaS558S0200000_33.l0).getMessage());
        playletInnerStickyBottomPresenter.W(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.Boolean] */
    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        VideoItemParams videoItemParams = (VideoItemParams) aLambdaS558S0200000_33.l1;
        BottomBarInfo bottomBarInfo = (BottomBarInfo) aLambdaS558S0200000_33.l0;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
        boolean z = true;
        if (!zBooleanValue && C791380UuL.LIZ(videoItemParams) == 0 && C791230Uu6.LIZ(videoItemParams) == 0 && C1701720uH9.LIZIZ.LIZLLL(videoItemParams)) {
            List<String> list = C1701690uH6.LIZ;
            if (bottomBarInfo.id == null || (!C1701690uH6.LIZ.contains(r1))) {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        QLiveData<Boolean> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData2;
        if (C1692800u2l.LIZJ(((VideoItemParams) aLambdaS558S0200000_33.l0).getAweme())) {
            FeedItemFragmentVM feedItemFragmentVM2 = ((C1683810toG) aLambdaS558S0200000_33.l1).u;
            if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE) && (feedItemFragmentVM = ((C1683810toG) aLambdaS558S0200000_33.l1).u) != null && (qLiveData2 = feedItemFragmentVM.g5) != null) {
                qLiveData2.setValue(Boolean.FALSE);
            }
            ((VideoItemParams) aLambdaS558S0200000_33.l0).getAweme().setShouldStopAweme(true);
            ((C1683810toG) aLambdaS558S0200000_33.l1).getQuery().LJJIJLIJ(0);
        } else {
            ((C1683810toG) aLambdaS558S0200000_33.l1).getQuery().LJIIL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS558S0200000_33 aLambdaS558S0200000_33) throws JSONException {
        if (((List) aLambdaS558S0200000_33.l0).isEmpty()) {
            JSONObject jSONObject = MultiDeviceResumeNewManager.LIZLLL;
            C1679480thH.LIZIZ(((Ref.LongRef) aLambdaS558S0200000_33.l1).element, (List) aLambdaS558S0200000_33.l0, jSONObject);
            if (MultiDeviceResumeNewManager.LIZJ == ScreenMode.PORTRAIT) {
                MultiDeviceResumePortraitDialog.Companion.getClass();
                C1679520thL.LIZIZ(3, null);
            } else {
                MultiDeviceResumeSearchDialog.Companion.getClass();
                C07GR.LIZ(3, null);
            }
        } else if (MultiDeviceResumeNewManager.LIZJ == ScreenMode.PORTRAIT) {
            QmiHandler.removeCallbacksAndMessages2(MultiDeviceResumeNewManager.LJI, null);
            JSONObject jSONObject2 = MultiDeviceResumeNewManager.LIZLLL;
            C1679480thH.LIZIZ(((Ref.LongRef) aLambdaS558S0200000_33.l1).element, (List) aLambdaS558S0200000_33.l0, jSONObject2);
            C1679520thL c1679520thL = MultiDeviceResumePortraitDialog.Companion;
            List list = (List) aLambdaS558S0200000_33.l0;
            c1679520thL.getClass();
            C1679520thL.LIZIZ(2, list);
        } else {
            QmiHandler.removeCallbacksAndMessages2(MultiDeviceResumeNewManager.LJI, null);
            JSONObject jSONObject3 = MultiDeviceResumeNewManager.LIZLLL;
            C1679480thH.LIZIZ(((Ref.LongRef) aLambdaS558S0200000_33.l1).element, (List) aLambdaS558S0200000_33.l0, jSONObject3);
            C07GR c07gr = MultiDeviceResumeSearchDialog.Companion;
            List list2 = (List) aLambdaS558S0200000_33.l0;
            c07gr.getClass();
            C07GR.LIZ(2, list2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        String string;
        View view;
        WeakReference<View> weakReference = ((PadPIPComponent) aLambdaS558S0200000_33.l1).L1;
        if (weakReference != null && (view = weakReference.get()) != null) {
            view.setVisibility(8);
        }
        QmiHandler.removeMessages2(((PadPIPComponent) aLambdaS558S0200000_33.l1).j, 30);
        PadPIPComponent padPIPComponent = (PadPIPComponent) aLambdaS558S0200000_33.l1;
        padPIPComponent.C = null;
        padPIPComponent.F = false;
        padPIPComponent.P2 = null;
        Bundle bundle = (Bundle) aLambdaS558S0200000_33.l0;
        if (bundle == null || (string = bundle.getString("close_type")) == null) {
            string = "click";
        }
        FloatWinMgr floatWinMgr = ((PadPIPComponent) aLambdaS558S0200000_33.l1).A;
        if (floatWinMgr != null) {
            floatWinMgr.LIZIZ((Bundle) aLambdaS558S0200000_33.l0, new ALambdaS84S1000000_33(string, 1));
        }
        PadPIPHelper.LIZ.getClass();
        PadPIPHelper.LJI = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        if (TextUtils.equals(((C1075890dzk) aLambdaS558S0200000_33.l0).LIZ, "on_page_selected")) {
            ((FeedBottomProgressPresenter) aLambdaS558S0200000_33.l1).q = true;
        } else if (TextUtils.equals(((C1075890dzk) aLambdaS558S0200000_33.l0).LIZ, "on_page_unselected")) {
            FeedBottomProgressPresenter feedBottomProgressPresenter = (FeedBottomProgressPresenter) aLambdaS558S0200000_33.l1;
            feedBottomProgressPresenter.q = false;
            feedBottomProgressPresenter.s = false;
            feedBottomProgressPresenter.y.LIZJ(feedBottomProgressPresenter.LJJIJLIJ());
            LineProgressBar lineProgressBar = ((FeedBottomProgressPresenter) aLambdaS558S0200000_33.l1).r;
            if (lineProgressBar != null) {
                lineProgressBar.clearAnimation();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        final TagView.GraduallyHorizontalShowAnimation graduallyHorizontalShowAnimation = (TagView.GraduallyHorizontalShowAnimation) aLambdaS558S0200000_33.l0;
        final TagView tagView = (TagView) aLambdaS558S0200000_33.l1;
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.46f, 0.0f, 0.18f, 1.0f));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS226S0200000_33(graduallyHorizontalShowAnimation, tagView, 1));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0tJU
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                graduallyHorizontalShowAnimation.LIZJ = 2;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                tagView.b.LJIIL(false);
                Function2<TagBean, TagView, Unit> onShowSuccessCallback = tagView.getOnShowSuccessCallback();
                if (onShowSuccessCallback != null) {
                    onShowSuccessCallback.invoke(tagView.getBean(), tagView);
                }
            }
        });
        return valueAnimatorOfFloat;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        FragmentActivity fragmentActivity;
        Activity activity = ViewUtils.getActivity(((View) aLambdaS558S0200000_33.l0).getContext());
        if (activity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activity;
        } else {
            fragmentActivity = null;
        }
        CommonHorizonConfig.Builder builder = new CommonHorizonConfig.Builder();
        builder.enterFrom(HorizonEnterFrom.SEARCH);
        builder.autoPlay(true);
        builder.dragEnabled(false);
        builder.pinchEnabled(false);
        builder.showStickerTag(false);
        builder.enableLoopPlay(true);
        CommonHorizonConfig commonHorizonConfigBuild = builder.build();
        CommonHorizonParams commonHorizonParams = new CommonHorizonParams();
        HotSpotHorizontalPhotoViewHolder hotSpotHorizontalPhotoViewHolder = (HotSpotHorizontalPhotoViewHolder) aLambdaS558S0200000_33.l1;
        commonHorizonParams.LIZIZ = fragmentActivity;
        commonHorizonParams.setLifecycleOwner(fragmentActivity);
        commonHorizonParams.setEventType("trending_page");
        hotSpotHorizontalPhotoViewHolder.getClass();
        commonHorizonConfigBuild.configProvider(AFLambdaS391S0000000_33.get$arr$(157));
        commonHorizonParams.setConfig(commonHorizonConfigBuild);
        ViewGroup viewGroup = ((HotSpotHorizontalPhotoViewHolder) aLambdaS558S0200000_33.l1).l;
        Intrinsics.checkNotNullExpressionValue(viewGroup, "access$getMPhotosContainer$p(...)");
        CommonHorizonView commonHorizonView = new CommonHorizonView(viewGroup, commonHorizonParams);
        commonHorizonView.D.LJIIJJI = new ACListenerS16S0200000_2((HotSpotHorizontalPhotoViewHolder) aLambdaS558S0200000_33.l1, (View) aLambdaS558S0200000_33.l0, 607);
        return commonHorizonView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        String eventType = ((InterfaceC1659530tB6) aLambdaS558S0200000_33.l0).getFeedParamP().getEventType();
        if (Intrinsics.areEqual(eventType, "compilation_play")) {
            return (C1681230tk6) ViewModelProviders.of(((ADChargeFeedComponent) aLambdaS558S0200000_33.l1).LJJLIIJ()).get(C1691470u0c.class);
        }
        if (Intrinsics.areEqual(eventType, "playlet")) {
            return (C1681230tk6) ViewModelProviders.of(((ADChargeFeedComponent) aLambdaS558S0200000_33.l1).LJJLIIJ()).get(C1691240u0F.class);
        }
        return (C1681230tk6) ViewModelProviders.of(((ADChargeFeedComponent) aLambdaS558S0200000_33.l1).LJJLIIJ()).get(C1681250tk8.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        FeedLVideoAdsPaymentTagPresenter feedLVideoAdsPaymentTagPresenter = (FeedLVideoAdsPaymentTagPresenter) aLambdaS558S0200000_33.l1;
        feedLVideoAdsPaymentTagPresenter.LJJJZ(feedLVideoAdsPaymentTagPresenter.getQContext().context().getString(R.string.__res_0x7f111b7f, C555120Lj9.LIZ(((C960790b06) aLambdaS558S0200000_33.l0).LIZ * 1000, Boolean.FALSE)));
        FeedLVideoAdsPaymentTagPresenter feedLVideoAdsPaymentTagPresenter2 = (FeedLVideoAdsPaymentTagPresenter) aLambdaS558S0200000_33.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("剩余观看时长:");
        sb.append(C555120Lj9.LIZ(((C960790b06) aLambdaS558S0200000_33.l0).LIZ * 1000, Boolean.FALSE));
        feedLVideoAdsPaymentTagPresenter2.LJJJJLI(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        QUIManager qUIManager = ((AdFeedPhotoDetailFragment) aLambdaS558S0200000_33.l1).c;
        QUIManager qUIManager2 = null;
        if (qUIManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootUIManager");
            qUIManager = null;
        }
        AdSlidePhotoRootModule adSlidePhotoRootModule = ((AdFeedPhotoDetailFragment) aLambdaS558S0200000_33.l1).d;
        if (adSlidePhotoRootModule == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootModule");
            adSlidePhotoRootModule = null;
        }
        Context contextRequireContext = ((AdFeedPhotoDetailFragment) aLambdaS558S0200000_33.l1).requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init((QUIModule) adSlidePhotoRootModule, contextRequireContext, true);
        QUIManager qUIManager3 = ((AdFeedPhotoDetailFragment) aLambdaS558S0200000_33.l1).c;
        if (qUIManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootUIManager");
        } else {
            qUIManager2 = qUIManager3;
        }
        qUIManager2.bind(AdSlidePhotoRootModule.class, (C1665340tKT) aLambdaS558S0200000_33.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        long jIntValue;
        String str;
        PlayletProgressHistoryManager playletProgressHistoryManager = PlayletProgressHistoryManager.LIZ;
        Context context = (Context) aLambdaS558S0200000_33.l1;
        String aid = ((Aweme) aLambdaS558S0200000_33.l0).getAid();
        if (aid == null) {
            aid = "";
        }
        String seriesId = ((Aweme) aLambdaS558S0200000_33.l0).getSeriesId();
        Intrinsics.checkNotNullExpressionValue(seriesId, "getSeriesId(...)");
        Integer num = ((Aweme) aLambdaS558S0200000_33.l0).duration;
        if (num != null) {
            jIntValue = num.intValue();
        } else {
            jIntValue = 0;
        }
        Aweme aweme = (Aweme) aLambdaS558S0200000_33.l0;
        SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
        if (seriesStructV2 != null) {
            str = seriesStructV2.desc;
        } else {
            str = null;
        }
        PlayletProgressHistoryManager.LIZLLL(jIntValue, context, Long.valueOf(aweme.getSeriesCurrentEpisode()), aid, seriesId, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        ((VideoConstraintLayout) aLambdaS558S0200000_33.l1).e = C092D.LIZ((Context) aLambdaS558S0200000_33.l0);
        ((VideoConstraintLayout) aLambdaS558S0200000_33.l1).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) aLambdaS558S0200000_33.l0, R.color.__res_0x7f0603d9));
        ((VideoConstraintLayout) aLambdaS558S0200000_33.l1).setMaxHeight(((Number) IPadCommonServiceDelegate.INSTANCE.LJJIIJ(new ALambdaS844S0100000_13((Context) aLambdaS558S0200000_33.l0, 712), new ALambdaS832S0100000_1((Context) aLambdaS558S0200000_33.l0, 444))).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS558S0200000_33 aLambdaS558S0200000_33) throws JSONException {
        if (((List) aLambdaS558S0200000_33.l0).isEmpty()) {
            JSONObject jSONObject = MultiDeviceResumeNewManager.LIZLLL;
            C1679480thH.LIZIZ(((Ref.LongRef) aLambdaS558S0200000_33.l1).element, (List) aLambdaS558S0200000_33.l0, jSONObject);
            C1679480thH.LJII(((Ref.LongRef) aLambdaS558S0200000_33.l1).element, (List) aLambdaS558S0200000_33.l0, jSONObject);
            if (MultiDeviceResumeNewManager.LIZJ == ScreenMode.PORTRAIT) {
                MultiDeviceResumePortraitDialog.Companion.getClass();
                C1679520thL.LIZIZ(3, null);
            } else {
                MultiDeviceResumeSearchDialog.Companion.getClass();
                C07GR.LIZ(3, null);
            }
        } else if (MultiDeviceResumeNewManager.LIZJ == ScreenMode.PORTRAIT) {
            JSONObject jSONObject2 = MultiDeviceResumeNewManager.LIZLLL;
            C1679480thH.LIZIZ(((Ref.LongRef) aLambdaS558S0200000_33.l1).element, (List) aLambdaS558S0200000_33.l0, jSONObject2);
            C1679480thH.LJII(((Ref.LongRef) aLambdaS558S0200000_33.l1).element, (List) aLambdaS558S0200000_33.l0, jSONObject2);
            C1679520thL c1679520thL = MultiDeviceResumePortraitDialog.Companion;
            List list = (List) aLambdaS558S0200000_33.l0;
            c1679520thL.getClass();
            C1679520thL.LIZIZ(2, list);
        } else {
            JSONObject jSONObject3 = MultiDeviceResumeNewManager.LIZLLL;
            C1679480thH.LIZIZ(((Ref.LongRef) aLambdaS558S0200000_33.l1).element, (List) aLambdaS558S0200000_33.l0, jSONObject3);
            C1679480thH.LJII(((Ref.LongRef) aLambdaS558S0200000_33.l1).element, (List) aLambdaS558S0200000_33.l0, jSONObject3);
            C07GR c07gr = MultiDeviceResumeSearchDialog.Companion;
            List list2 = (List) aLambdaS558S0200000_33.l0;
            c07gr.getClass();
            C07GR.LIZ(2, list2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        Object objCreateFailure;
        if (StringExtKt.isNotNullOrEmpty(((C1667150tNO) aLambdaS558S0200000_33.l0).LIZIZ.schema)) {
            ((QuestionPresenter) aLambdaS558S0200000_33.l1).videoItemParams.getAweme().questionnaire = ((C1667150tNO) aLambdaS558S0200000_33.l0).LIZIZ;
            ((QuestionPresenter) aLambdaS558S0200000_33.l1).videoItemParams.getAweme().update(((QuestionPresenter) aLambdaS558S0200000_33.l1).videoItemParams.getAweme());
            ((QuestionPresenter) aLambdaS558S0200000_33.l1).U(true);
            C1667170tNQ.LIZJ.add(((C1667150tNO) aLambdaS558S0200000_33.l0).LIZ);
        } else {
            C1667150tNO c1667150tNO = (C1667150tNO) aLambdaS558S0200000_33.l0;
            QuestionPresenter questionPresenter = (QuestionPresenter) aLambdaS558S0200000_33.l1;
            try {
                Aweme aweme = c1667150tNO.LIZJ;
                objCreateFailure = null;
                if (aweme != null) {
                    InsertResult insertResultLJIIJJI = questionPresenter.videoItemParams.mFeedContext.feedDataContext().LJIIJJI("question", aweme, questionPresenter.videoItemParams.mFeedContext.feedDataContext().getCurrentPosition() + 1);
                    if (insertResultLJIIJJI != null && insertResultLJIIJJI.getStatusCode() == 1) {
                        Lazy lazy = QuestionnaireAILogger.LIZ;
                        String eventType = questionPresenter.videoItemParams.getEventType();
                        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("questionnaire-21 insert error: ");
                        sb.append(insertResultLJIIJJI.LIZIZ);
                        QuestionnaireAILogger.LIZ(eventType, StringBuilderCache.release(sb), null);
                    }
                    objCreateFailure = insertResultLJIIJJI;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.con6.interestselection.QuestionPresenter$onLongVideoQuestionEvent$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        Integer enableSmartColor;
        CommentFeedImageVHPlayerPresenter commentFeedImageVHPlayerPresenter = (CommentFeedImageVHPlayerPresenter) aLambdaS558S0200000_33.l1;
        commentFeedImageVHPlayerPresenter.getClass();
        CommonHorizonConfig.Builder builder = new CommonHorizonConfig.Builder();
        builder.enterFrom(HorizonEnterFrom.FEED);
        AnimateOptConfig animateOptConfig = C1065530dj2.LIZ;
        boolean z4 = false;
        if (animateOptConfig != null && (enableSmartColor = animateOptConfig.getEnableSmartColor()) != null && enableSmartColor.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        builder.adapterBackGroundColorByBitmap(z);
        PhotosService photosService = PhotosService.LIZIZ;
        builder.scrollAnimationDuration(photosService.getSlidesPhotoScrollAnimationDuration(commentFeedImageVHPlayerPresenter.h, 700L));
        builder.clipPlayDuration(photosService.LJIIJ(commentFeedImageVHPlayerPresenter.h));
        builder.progressInterval(500L);
        if (C152300bO.LIZ == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        builder.closeImgPreload(z2);
        builder.pageType(0);
        builder.supportStableView(true);
        builder.scaleType(HorizonScaleType.FIT_CENTER);
        builder.autoPlay(false);
        builder.dragEnabled(true);
        C1035830cx8 c1035830cx8 = commentFeedImageVHPlayerPresenter.d;
        if (c1035830cx8 != null && c1035830cx8.LJJI) {
            z3 = true;
        } else {
            z3 = false;
        }
        builder.muteVideo(z3);
        builder.enableLoopPlay(false);
        builder.importantForAccessibility(2);
        if (C152500bQ.LIZ) {
            builder.setImageLoadLightenBuilderHook(AFLambdaS446S0000000_33.get$arr$(11));
        }
        C1035830cx8 c1035830cx82 = commentFeedImageVHPlayerPresenter.d;
        if (c1035830cx82 != null) {
            str = c1035830cx82.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "BROWSE")) {
            builder.firstImageFadeDuration(0);
        }
        CommonHorizonConfig commonHorizonConfigBuild = builder.build();
        commonHorizonConfigBuild.LIZLLL = true;
        CommonHorizonParams commonHorizonParams = new CommonHorizonParams();
        CommentFeedFragment commentFeedFragment = (CommentFeedFragment) aLambdaS558S0200000_33.l0;
        CommentFeedImageVHPlayerPresenter commentFeedImageVHPlayerPresenter2 = (CommentFeedImageVHPlayerPresenter) aLambdaS558S0200000_33.l1;
        commonHorizonParams.LIZIZ = commentFeedFragment.getActivity();
        commonHorizonParams.setFragment(commentFeedFragment);
        commonHorizonParams.setLifecycleOwner(commentFeedFragment);
        commonHorizonParams.setEventType("trending_page");
        C1035830cx8 c1035830cx83 = commentFeedImageVHPlayerPresenter2.d;
        if (c1035830cx83 != null && c1035830cx83.LJIIL) {
            z4 = true;
        }
        commonHorizonParams.LJ("is_hotspot_resize", new C1660540tCj(z4));
        commonHorizonConfigBuild.configProvider(new ALambdaS917S0100000_33(commentFeedImageVHPlayerPresenter2, 173));
        commonHorizonParams.setConfig(commonHorizonConfigBuild);
        return new CommonHorizonView(((CommentFeedImageVHPlayerPresenter) aLambdaS558S0200000_33.l1).i, commonHorizonParams);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        Object objCreateFailure;
        boolean z;
        WindowManager.LayoutParams layoutParams;
        ((HostDowngradingOptServiceImpl) aLambdaS558S0200000_33.l1).getClass();
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.WindowManagerGlobal");
            Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("getInstance", new Class[0]);
            declaredMethod.setAccessible(true);
            ArrayList arrayList = null;
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mParams");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            if (obj instanceof ArrayList) {
                arrayList = (ArrayList) obj;
            }
            if (Build.VERSION.SDK_INT >= 26 && C1748690vUu.LIZIZ(arrayList) && arrayList != null && (layoutParams = (WindowManager.LayoutParams) CollectionsKt___CollectionsKt.last((List) arrayList)) != null && layoutParams.type == 2038) {
                z = true;
            } else {
                z = false;
            }
            objCreateFailure = Boolean.valueOf(z);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.dep1.HostDowngradingOptServiceImpl", "hasFloatView", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) objCreateFailure).booleanValue();
        if (DebugUtil.isLocalTest()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("release video , hasFloatView:");
            sb.append(zBooleanValue);
            BdpLogger.d("HostDowngradingOptServiceImpl", StringBuilderCache.release(sb));
        }
        if (!zBooleanValue) {
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).release();
            BdpPool bdpPool = BdpPool.INSTANCE;
            NoticeSessionUtilsKt.LJ(1000L, new ALambdaS842S0100000_11((Function1) aLambdaS558S0200000_33.l0, (Function1<? super Bundle, Unit>) 491));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        Integer numValueOf;
        AdFeedUIControlComponent adFeedUIControlComponent = (AdFeedUIControlComponent) aLambdaS558S0200000_33.l1;
        Integer num = (Integer) aLambdaS558S0200000_33.l0;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        adFeedUIControlComponent.getClass();
        switch (iIntValue) {
            case 1:
                adFeedUIControlComponent.LJJLIIIJLJLI(AdFeedUIControlComponent.AdFeedUIControlAnim.HIDE_ANIMATION_TYPE_TO_BOTTOM);
                break;
            case 2:
                adFeedUIControlComponent.LJJLIIIJLLLLLLLZ(AdFeedUIControlComponent.AdFeedUIControlAnim.SHOW_ANIMATION_TYPE_FROM_BOTTOM);
                break;
            case 3:
                adFeedUIControlComponent.LJJLIIIJLJLI(AdFeedUIControlComponent.AdFeedUIControlAnim.HIDE_ANIMATION_TYPE_TO_LEFT);
                break;
            case 4:
                adFeedUIControlComponent.LJJLIIIJLLLLLLLZ(AdFeedUIControlComponent.AdFeedUIControlAnim.SHOW_ANIMATION_TYPE_FROM_LEFT);
                break;
            case 5:
                adFeedUIControlComponent.LJJLIIIJLJLI(AdFeedUIControlComponent.AdFeedUIControlAnim.HIDE_ANIMATION_TYPE_TO_RIGHT);
                break;
            case 6:
                adFeedUIControlComponent.LJJLIIIJLLLLLLLZ(AdFeedUIControlComponent.AdFeedUIControlAnim.SHOW_ANIMATION_TYPE_FROM_RIGHT);
                break;
            case 7:
                C1675180taL c1675180taLLIZ = WeakStyleComponentShowPositionExp.LIZ();
                if (c1675180taLLIZ != null && (numValueOf = Integer.valueOf(c1675180taLLIZ.LIZIZ())) != null) {
                    if (numValueOf.intValue() == 1) {
                        AdFeedUIControlComponent.LJJLIIIJL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(adFeedUIControlComponent.a.getRootView(), R.id.bh4));
                        break;
                    } else if (numValueOf.intValue() == 2) {
                        AdFeedUIControlComponent.LJJLIIIJL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(adFeedUIControlComponent.a.getRootView(), R.id._4lb_res_0x7f0ac672));
                        break;
                    }
                }
                break;
            case 8:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(adFeedUIControlComponent.a.getRootView(), R.id.bh4);
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                layoutParams.height = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(adFeedUIControlComponent.a.getRootView(), R.id._4lb_res_0x7f0ac672);
                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                layoutParams2.height = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams2);
                break;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        Function0<? extends View> function0;
        BaseFeedPlayerView baseFeedPlayerView;
        IFeedPlayerAbility feedPlayerAbility;
        IFeedViewHolder currentViewHolderP;
        InterfaceC1653540t1R interfaceC1653540t1R;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        WeakReference<View> weakReference;
        if (C1093580eSH.LIZIZ.LIZIZ().LJIIIIZZ(((FeedPinchPresenterV2) aLambdaS558S0200000_33.l1).videoItemParams.getAweme(), ((FeedPinchPresenterV2) aLambdaS558S0200000_33.l1).videoItemParams.getEventType())) {
            FeedItemFragmentVM feedItemFragmentVM = ((FeedPinchPresenterV2) aLambdaS558S0200000_33.l1).e;
            if (feedItemFragmentVM == null || (weakReference = feedItemFragmentVM.U6) == null) {
                return null;
            }
            return weakReference.get();
        }
        if (!C21629519e6.LJJLIIIJILLIZJL(((FeedPinchPresenterV2) aLambdaS558S0200000_33.l1).j) && !C21629519e6.LJIJJ(((FeedPinchPresenterV2) aLambdaS558S0200000_33.l1).j)) {
            Aweme aweme = ((C1658270t94) aLambdaS558S0200000_33.l0).LJII;
            if (aweme != null && MusicCardExtKt.LIZIZ(aweme)) {
                VideoItemParams videoItemParams = ((FeedPinchPresenterV2) aLambdaS558S0200000_33.l1).d;
                if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null) {
                    currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP();
                } else {
                    currentViewHolderP = null;
                }
                if (!(currentViewHolderP instanceof InterfaceC1653540t1R) || (interfaceC1653540t1R = (InterfaceC1653540t1R) currentViewHolderP) == null) {
                    return null;
                }
                return interfaceC1653540t1R.LIZIZ();
            }
            AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
            FeedPinchPresenterV2 feedPinchPresenterV2 = (FeedPinchPresenterV2) aLambdaS558S0200000_33.l1;
            if (anonymousClass1454.LJIIJJI(feedPinchPresenterV2.j, feedPinchPresenterV2.h)) {
                return ((FeedPinchPresenterV2) aLambdaS558S0200000_33.l1).V();
            }
            if (AggregatedPlayerRefactorExperiment.LJFF()) {
                VideoItemParams videoItemParams2 = ((FeedPinchPresenterV2) aLambdaS558S0200000_33.l1).d;
                if (videoItemParams2 == null || (feedPlayerAbility = videoItemParams2.getFeedPlayerAbility()) == null) {
                    return null;
                }
                return feedPlayerAbility.getVideoView();
            }
            VideoItemParams videoItemParams3 = ((FeedPinchPresenterV2) aLambdaS558S0200000_33.l1).d;
            if (videoItemParams3 == null || (baseFeedPlayerView = videoItemParams3.mBaseFeedPlayerView) == null) {
                return null;
            }
            return baseFeedPlayerView.getVideoView();
        }
        C1655810t56 c1655810t56 = ((FeedPinchPresenterV2) aLambdaS558S0200000_33.l1).f;
        if (c1655810t56 == null || (function0 = c1655810t56.Yk1().H) == null) {
            return null;
        }
        return function0.invoke();
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        SlidesProgressBarDecorator slidesProgressBarDecorator = (SlidesProgressBarDecorator) aLambdaS558S0200000_33.l1;
        List<ProgressBarConfig> list = (List) aLambdaS558S0200000_33.l0;
        slidesProgressBarDecorator.getClass();
        if (list != null && !list.isEmpty()) {
            Pair<SmartImageView, SmartImageView> pairLIZ = slidesProgressBarDecorator.LIZ();
            slidesProgressBarDecorator.LIZLLL = pairLIZ;
            pairLIZ.getFirst().setAlpha(0.0f);
            pairLIZ.getSecond().setAlpha(0.0f);
            Pair<SmartImageView, SmartImageView> pairLIZ2 = slidesProgressBarDecorator.LIZ();
            slidesProgressBarDecorator.LIZJ = pairLIZ2;
            pairLIZ2.getFirst().setAlpha(0.0f);
            pairLIZ2.getSecond().setAlpha(0.0f);
            InterfaceC1667680tOF interfaceC1667680tOF = slidesProgressBarDecorator.LJIIIZ;
            if (interfaceC1667680tOF != null) {
                interfaceC1667680tOF.setProgressBarDrawPositionListener(slidesProgressBarDecorator.LJIIJ);
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (ProgressBarConfig progressBarConfig : list) {
                String strLIZIZ = progressBarConfig.LIZIZ();
                String str = "";
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                String strLIZ = progressBarConfig.LIZ();
                if (strLIZ != null) {
                    str = strLIZ;
                }
                arrayList.add(TuplesKt.to(strLIZIZ, str));
            }
            List<Pair<String, String>> list2 = CollectionsKt___CollectionsKt.toList(arrayList);
            InterfaceC1667680tOF interfaceC1667680tOF2 = slidesProgressBarDecorator.LJIIIZ;
            if (interfaceC1667680tOF2 != null) {
                interfaceC1667680tOF2.setProgressColor(list2);
            }
            InterfaceC1667680tOF interfaceC1667680tOF3 = slidesProgressBarDecorator.LJIIIZ;
            if (interfaceC1667680tOF3 != null) {
                interfaceC1667680tOF3.q8(C151100bC.LIZ);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$35(kotlin.jvm.internal.ALambdaS558S0200000_33 r12) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS558S0200000_33.invoke$35(kotlin.jvm.internal.ALambdaS558S0200000_33):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$57(kotlin.jvm.internal.ALambdaS558S0200000_33 r17) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS558S0200000_33.invoke$57(kotlin.jvm.internal.ALambdaS558S0200000_33):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$64(kotlin.jvm.internal.ALambdaS558S0200000_33 r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS558S0200000_33.invoke$64(kotlin.jvm.internal.ALambdaS558S0200000_33):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS558S0200000_33 aLambdaS558S0200000_33) {
        String string;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        String str = "";
        String string2 = null;
        ViewParent parent = null;
        try {
            AnnieXLynxModelBuilder annieXLynxModelBuilder = new AnnieXLynxModelBuilder("webcast", new LinkedHashMap(), new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, false, null, false, 1.0f), false);
            EntBillAnnieXDialogFragment entBillAnnieXDialogFragment = (EntBillAnnieXDialogFragment) aLambdaS558S0200000_33.l1;
            Uri uri = entBillAnnieXDialogFragment.currentUri;
            String str2 = entBillAnnieXDialogFragment.enterFrom;
            if (str2 == null) {
                str2 = "";
            }
            AnnieXLynxModel annieXLynxModelBuild = annieXLynxModelBuilder.build(uri, true, null, null, str2);
            EntBillAnnieXDialogFragment entBillAnnieXDialogFragment2 = (EntBillAnnieXDialogFragment) aLambdaS558S0200000_33.l1;
            if (entBillAnnieXDialogFragment2.annieView == null) {
                entBillAnnieXDialogFragment2.annieView = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, (Context) aLambdaS558S0200000_33.l0, annieXLynxModelBuild);
            }
            EntBillAnnieXDialogFragment entBillAnnieXDialogFragment3 = (EntBillAnnieXDialogFragment) aLambdaS558S0200000_33.l1;
            AnnieXLynxView annieXLynxView = entBillAnnieXDialogFragment3.annieView;
            if (annieXLynxView != null) {
                annieXLynxView.load(annieXLynxModelBuild, entBillAnnieXDialogFragment3.createContentProviderFactory(), (EntBillAnnieXDialogFragment) aLambdaS558S0200000_33.l1);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initAnnieX loadUrl ");
            Uri uri2 = ((EntBillAnnieXDialogFragment) aLambdaS558S0200000_33.l1).currentUri;
            if (uri2 != null) {
                string = uri2.toString();
            } else {
                string = null;
            }
            sb.append(string);
            ALog.d("EntBillAnnieXDF", StringBuilderCache.release(sb));
            try {
                ViewGroup viewGroup3 = ((EntBillAnnieXDialogFragment) aLambdaS558S0200000_33.l1).containerRoot;
                if (viewGroup3 != null && viewGroup3.getChildCount() > 0 && (viewGroup2 = ((EntBillAnnieXDialogFragment) aLambdaS558S0200000_33.l1).containerRoot) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                }
                AnnieXLynxView annieXLynxView2 = ((EntBillAnnieXDialogFragment) aLambdaS558S0200000_33.l1).annieView;
                if (annieXLynxView2 != null) {
                    parent = annieXLynxView2.getParent();
                }
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, ((EntBillAnnieXDialogFragment) aLambdaS558S0200000_33.l1).annieView);
                }
                EventCenter.registerJsEventSubscriber("close_auto_pay_ent_bill", (EntBillAnnieXDialogFragment) aLambdaS558S0200000_33.l1);
                EntBillAnnieXDialogFragment entBillAnnieXDialogFragment4 = (EntBillAnnieXDialogFragment) aLambdaS558S0200000_33.l1;
                ViewGroup viewGroup4 = entBillAnnieXDialogFragment4.containerRoot;
                if (viewGroup4 != null) {
                    viewGroup4.addView(entBillAnnieXDialogFragment4.annieView, -1, -1);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.rep17.ly.EntBillAnnieXDialogFragment$initAnnieView$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("load Annie View to Parent error,");
                sb2.append(e);
                ALog.e("EntBillAnnieXDF", StringBuilderCache.release(sb2));
                EntBillAnnieXDialogFragment entBillAnnieXDialogFragment5 = (EntBillAnnieXDialogFragment) aLambdaS558S0200000_33.l1;
                Aweme aweme = entBillAnnieXDialogFragment5.currentAweme;
                String string3 = entBillAnnieXDialogFragment5.currentUri.toString();
                if (string3 != null) {
                    str = string3;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("加载EntBillAnnieXDialogFragment addView错误:");
                sb3.append(e.getMessage());
                AnonymousClass0993.LIZ(aweme, str, false, 103, StringBuilderCache.release(sb3));
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pay.rep17.ly.EntBillAnnieXDialogFragment$initAnnieView$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" initAnnieX loadUrl fail ");
            Uri uri3 = ((EntBillAnnieXDialogFragment) aLambdaS558S0200000_33.l1).currentUri;
            if (uri3 != null) {
                string2 = uri3.toString();
            }
            sb4.append(string2);
            sb4.append(", e:");
            sb4.append(e2);
            ALog.e("EntBillAnnieXDF", StringBuilderCache.release(sb4));
            EntBillAnnieXDialogFragment entBillAnnieXDialogFragment6 = (EntBillAnnieXDialogFragment) aLambdaS558S0200000_33.l1;
            Aweme aweme2 = entBillAnnieXDialogFragment6.currentAweme;
            String string4 = entBillAnnieXDialogFragment6.currentUri.toString();
            if (string4 != null) {
                str = string4;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("初始化annie crash:");
            sb5.append(e2.getMessage());
            AnonymousClass0993.LIZ(aweme2, str, false, 102, StringBuilderCache.release(sb5));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$66(kotlin.jvm.internal.ALambdaS558S0200000_33 r15) {
        /*
            Method dump skipped, instructions count: 834
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS558S0200000_33.invoke$66(kotlin.jvm.internal.ALambdaS558S0200000_33):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008d A[Catch: Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:3:0x000d, B:5:0x0015, B:6:0x0029, B:20:0x005c, B:23:0x0066, B:25:0x008d, B:26:0x0096, B:28:0x009e, B:29:0x00a9, B:31:0x00b1, B:32:0x00cb, B:34:0x00d3, B:35:0x00e3, B:37:0x0115, B:38:0x0119, B:13:0x0043, B:16:0x004e), top: B:73:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009e A[Catch: Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:3:0x000d, B:5:0x0015, B:6:0x0029, B:20:0x005c, B:23:0x0066, B:25:0x008d, B:26:0x0096, B:28:0x009e, B:29:0x00a9, B:31:0x00b1, B:32:0x00cb, B:34:0x00d3, B:35:0x00e3, B:37:0x0115, B:38:0x0119, B:13:0x0043, B:16:0x004e), top: B:73:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b1 A[Catch: Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:3:0x000d, B:5:0x0015, B:6:0x0029, B:20:0x005c, B:23:0x0066, B:25:0x008d, B:26:0x0096, B:28:0x009e, B:29:0x00a9, B:31:0x00b1, B:32:0x00cb, B:34:0x00d3, B:35:0x00e3, B:37:0x0115, B:38:0x0119, B:13:0x0043, B:16:0x004e), top: B:73:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d3 A[Catch: Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:3:0x000d, B:5:0x0015, B:6:0x0029, B:20:0x005c, B:23:0x0066, B:25:0x008d, B:26:0x0096, B:28:0x009e, B:29:0x00a9, B:31:0x00b1, B:32:0x00cb, B:34:0x00d3, B:35:0x00e3, B:37:0x0115, B:38:0x0119, B:13:0x0043, B:16:0x004e), top: B:73:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0115 A[Catch: Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:3:0x000d, B:5:0x0015, B:6:0x0029, B:20:0x005c, B:23:0x0066, B:25:0x008d, B:26:0x0096, B:28:0x009e, B:29:0x00a9, B:31:0x00b1, B:32:0x00cb, B:34:0x00d3, B:35:0x00e3, B:37:0x0115, B:38:0x0119, B:13:0x0043, B:16:0x004e), top: B:73:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012e A[Catch: Exception -> 0x0207, TryCatch #1 {Exception -> 0x0207, blocks: (B:40:0x0126, B:42:0x012e, B:44:0x0134, B:46:0x013c, B:47:0x013f, B:49:0x0147, B:50:0x014b, B:52:0x014f, B:55:0x0156, B:56:0x015f, B:58:0x0167), top: B:75:0x0126 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0147 A[Catch: Exception -> 0x0207, TryCatch #1 {Exception -> 0x0207, blocks: (B:40:0x0126, B:42:0x012e, B:44:0x0134, B:46:0x013c, B:47:0x013f, B:49:0x0147, B:50:0x014b, B:52:0x014f, B:55:0x0156, B:56:0x015f, B:58:0x0167), top: B:75:0x0126 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x014f A[Catch: Exception -> 0x0207, TryCatch #1 {Exception -> 0x0207, blocks: (B:40:0x0126, B:42:0x012e, B:44:0x0134, B:46:0x013c, B:47:0x013f, B:49:0x0147, B:50:0x014b, B:52:0x014f, B:55:0x0156, B:56:0x015f, B:58:0x0167), top: B:75:0x0126 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0167 A[Catch: Exception -> 0x0207, TRY_LEAVE, TryCatch #1 {Exception -> 0x0207, blocks: (B:40:0x0126, B:42:0x012e, B:44:0x0134, B:46:0x013c, B:47:0x013f, B:49:0x0147, B:50:0x014b, B:52:0x014f, B:55:0x0156, B:56:0x015f, B:58:0x0167), top: B:75:0x0126 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$77(kotlin.jvm.internal.ALambdaS558S0200000_33 r13) {
        /*
            Method dump skipped, instructions count: 611
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS558S0200000_33.invoke$77(kotlin.jvm.internal.ALambdaS558S0200000_33):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x030e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$78(kotlin.jvm.internal.ALambdaS558S0200000_33 r39) {
        /*
            Method dump skipped, instructions count: 1000
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS558S0200000_33.invoke$78(kotlin.jvm.internal.ALambdaS558S0200000_33):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = seriesVideoPlayDetailPageFragment;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(ScreenshotComponent screenshotComponent, InterfaceC1659530tB6 interfaceC1659530tB6, int i) {
        super(0);
        this.$t = i;
        this.l1 = screenshotComponent;
        this.l0 = interfaceC1659530tB6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(FeedPhotosOptComponent feedPhotosOptComponent, InterfaceC1659530tB6 interfaceC1659530tB6, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedPhotosOptComponent;
        this.l0 = interfaceC1659530tB6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(AutoPlayComponent autoPlayComponent, InterfaceC1659530tB6 interfaceC1659530tB6, int i) {
        super(0);
        this.$t = i;
        this.l1 = autoPlayComponent;
        this.l0 = interfaceC1659530tB6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS558S0200000_33(StoryProgressPresenter storyProgressPresenter, StoryProgressPresenter storyProgressPresenter2, Pair<Float, String> pair) {
        super(0);
        this.$t = pair;
        this.l1 = storyProgressPresenter;
        this.l0 = storyProgressPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(LandscapeKeepBgPlayPresenter landscapeKeepBgPlayPresenter, InterfaceC1689750txq interfaceC1689750txq, int i) {
        super(0);
        this.$t = i;
        this.l1 = landscapeKeepBgPlayPresenter;
        this.l0 = interfaceC1689750txq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(SlidesProgressBarDecorator slidesProgressBarDecorator, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = slidesProgressBarDecorator;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS558S0200000_33(RTSFeedPlayletAutoPlayViewModel rTSFeedPlayletAutoPlayViewModel, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = rTSFeedPlayletAutoPlayViewModel;
        this.l0 = aweme;
    }
}
