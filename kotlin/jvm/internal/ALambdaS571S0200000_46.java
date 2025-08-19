package kotlin.jvm.internal;

import X.AbstractC2183141APl;
import X.C0M4N;
import X.C0WV3;
import X.C0XNL;
import X.C1016980cSj;
import X.C11JD;
import X.C1516505pw;
import X.C1688430tvi;
import X.C1701930uHU;
import X.C1726060uuP;
import X.C1921660zzt;
import X.C1AFV;
import X.C1ATG;
import X.C1AXP;
import X.C1AYJ;
import X.C1AYN;
import X.C1B01;
import X.C1B50;
import X.C1B52;
import X.C1B5B;
import X.C1B5T;
import X.C1B5U;
import X.C1B63;
import X.C1B7O;
import X.C1B9F;
import X.C1BGL;
import X.C1BLU;
import X.C1BM6;
import X.C1BM8;
import X.C1BMF;
import X.C1BMR;
import X.C1BMS;
import X.C1BR7;
import X.C1BTG;
import X.C1BVV;
import X.C1CA8;
import X.C21331418Td;
import X.C2180431AFa;
import X.C2180481AFf;
import X.C2184461AUn;
import X.C2187081Abv;
import X.C2189121AfD;
import X.C2191111AiQ;
import X.C2191221Aib;
import X.C2191661AjJ;
import X.C2192311AkM;
import X.C2192731Al2;
import X.C2193341Am1;
import X.C2193971An2;
import X.C2194291AnY;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2196101AqT;
import X.C2196351Aqs;
import X.C2196411Aqy;
import X.C2197561Asp;
import X.C2198611AuW;
import X.C2199101AvJ;
import X.C2207391BKs;
import X.C2207481BLb;
import X.C2207501BLd;
import X.C2207551BLi;
import X.C2208101BNl;
import X.C2209401BSl;
import X.C2209671BTm;
import X.C23435090c;
import X.InterfaceC1665400tKZ;
import X.InterfaceC2180441AFb;
import X.InterfaceC2180461AFd;
import X.InterfaceC2186311Aag;
import X.InterfaceC2187131Ac0;
import X.InterfaceC2193541AmL;
import X.InterfaceC2196611ArI;
import X.InterfaceC2205021BBp;
import X.InterfaceC2208671BPq;
import X.InterfaceC2210131BVg;
import X.InterfaceC756550TfG;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS104S0200000_4;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayKotlinExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.fluent.cache.ListCacheFirst;
import com.bytedance.ies.fluent.cache.ListCacheSecond;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.utils.ViewExposeChecker$CustomDetectorFactory$createDetector$1;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments;
import com.bytedance.ies.xelement.defaultimpl.player.impl.plugin.mediasession.notification.NotificationFactory;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper;
import com.ss.android.ugc.aweme.c2feed.helper.SurfaceSlidesAnimModelProvider;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.impl.dislike.ActionPanel;
import com.ss.android.ugc.aweme.c2page.impl.dislike.LPPresenter;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2InnerAnimPixelCopyOpt;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.mob.MobComponent;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.dislike.C2ActionPanel;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.dislike.C2DislikePanelFoldOpt;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.dislike.C2LPPresenter;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.support.SupportOldArcComponent;
import com.ss.android.ugc.aweme.c2page.impl.viewmodel.DislikeVM;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewTabIconStyleExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewVerticalLayoutConfig;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewWindowLayoutConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.detail.ui.indicator.DetailFeedUnReadVideoNumIndicatorLayoutManager;
import com.ss.android.ugc.aweme.detail.ui.indicator.DetailFeedUnReadVideoNumIndicatorRecyclerView;
import com.ss.android.ugc.aweme.detail.ui.indicator.DetailFeedUnReadVideoNumIndicatorView;
import com.ss.android.ugc.aweme.dsp.MusicLunaActivity;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CopyrightStatus;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog;
import com.ss.android.ugc.aweme.dsp.luna.LunaDownloadButton;
import com.ss.android.ugc.aweme.dsp.luna.MainTitleTagStyle;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailFragment;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailViewModel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.avatar_entrance.FeedAvatarEntranceIdentify;
import com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory;
import com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceService;
import com.ss.android.ugc.aweme.feed.avatar_entrance.impl.FeedAvatarEntranceImpl;
import com.ss.android.ugc.aweme.feed.avatar_entrance.ui.FeedAvatarEntranceRootLayout;
import com.ss.android.ugc.aweme.feed.component.MFPreviewObserveComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryPresenter;
import com.ss.android.ugc.aweme.feed.ui.C2LongClickFrameLayout;
import com.ss.android.ugc.aweme.feed.ui.FeedC2EntryLongPressPopupWindow;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketDetailResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketOpenResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketPromotionInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSendParams;
import com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel;
import com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketDetailPanel;
import com.ss.android.ugc.aweme.fund.redpacket.preview.RedPacketPreviewDetailPanel;
import com.ss.android.ugc.aweme.fund.redpacket.settings.IMRedPacketCommonConfig;
import com.ss.android.ugc.aweme.fund.transfer.def.TransferDetailStatus;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferDetailResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferOpenResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferReceiveParams;
import com.ss.android.ugc.aweme.fund.transfer.panel.TransferOpenPanel;
import com.ss.android.ugc.aweme.fund.transfer.viewmodel.TransferReceiveViewModel;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MABackPressComponent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.banner.window.BannerWindow;
import com.ss.android.ugc.aweme.innerpush.tools.BannerViewVisibleDetector;
import com.ss.android.ugc.aweme.innerpush.tools.PageUtil;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.live.soloktv.util.NewInstanceFactory;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresher;
import com.ss.android.ugc.aweme.miniluna.vip.ILunaVipPopupTrigger;
import com.ss.android.ugc.aweme.miniluna.vip.view.CommonSnackBar;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.LyricsLiveDataController;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.shortlyrics.ShortLyricViewController;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLVideoDynamicInsertConfig;
import com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.InsertType;
import com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.MLVideoPublishActionComponent;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.MobMissCardComponent;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.PublishInsertComponent;
import com.ss.android.ugc.aweme.modules.topBar.more.RelatedDislikeModule;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.SkeletonFullSpanCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoPresenter;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoRootScene;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import com.ss.ttvideoengine.VideoEngineInfos;
import defpackage.v2;
import dmt.viewpager.DmtViewPager;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS319S0300000_46;
import kotlin.jvm.internal.ALambdaS327S0300000_4;
import kotlin.jvm.internal.ALambdaS582S0200000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public class ALambdaS571S0200000_46 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(InterfaceC756550TfG interfaceC756550TfG, VECutVideoPresenter vECutVideoPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC756550TfG;
        this.l1 = vECutVideoPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS571S0200000_46(C1AFV c1afv, C1AFV<Object, Object, Object> c1afv2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = c1afv;
        this.l0 = c1afv2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS571S0200000_46(InterfaceC2180461AFd interfaceC2180461AFd, InterfaceC2180461AFd<Object> interfaceC2180461AFd2, C2180481AFf<Object, Object, Object> c2180481AFf) {
        super(0);
        this.$t = c2180481AFf;
        this.l0 = interfaceC2180461AFd;
        this.l1 = interfaceC2180461AFd2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS571S0200000_46(C2180481AFf c2180481AFf, C2180481AFf<Object, Object, Object> c2180481AFf2, InterfaceC2180461AFd<Object> interfaceC2180461AFd) {
        super(0);
        this.$t = interfaceC2180461AFd;
        this.l1 = c2180481AFf;
        this.l0 = c2180481AFf2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(InterfaceC2186311Aag interfaceC2186311Aag, ProfileNaviEditorViewModel profileNaviEditorViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC2186311Aag;
        this.l1 = profileNaviEditorViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(C2189121AfD c2189121AfD, PageContext pageContext, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2189121AfD;
        this.l1 = pageContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(C2193341Am1 c2193341Am1, CommonSnackBar commonSnackBar, int i) {
        super(0);
        this.$t = i;
        this.l1 = c2193341Am1;
        this.l0 = commonSnackBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(C2194291AnY c2194291AnY, MDLunaDataSource mDLunaDataSource, int i) {
        super(0);
        this.$t = i;
        this.l1 = c2194291AnY;
        this.l0 = mDLunaDataSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(C2194581Ao1 c2194581Ao1, MusicPlaylistDetailViewModel musicPlaylistDetailViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2194581Ao1;
        this.l1 = musicPlaylistDetailViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS571S0200000_46(C2196411Aqy c2196411Aqy, C2196411Aqy c2196411Aqy2, BaseGuideUseLunaNewStyleDialog<T> baseGuideUseLunaNewStyleDialog) {
        super(0);
        this.$t = baseGuideUseLunaNewStyleDialog;
        this.l0 = c2196411Aqy;
        this.l1 = c2196411Aqy2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(C1BLU c1blu, FeedC2RecommendEntryPresenter feedC2RecommendEntryPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1blu;
        this.l1 = feedC2RecommendEntryPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(C1BMR c1bmr, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1bmr;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(C2209401BSl c2209401BSl, C1016980cSj c1016980cSj, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2209401BSl;
        this.l1 = c1016980cSj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(Context context, C2199101AvJ c2199101AvJ, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = c2199101AvJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(Context context, DetailFeedUnReadVideoNumIndicatorView detailFeedUnReadVideoNumIndicatorView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = detailFeedUnReadVideoNumIndicatorView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(View view, View view2, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l0 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(View view, ViewExposeChecker$CustomDetectorFactory$createDetector$1 viewExposeChecker$CustomDetectorFactory$createDetector$1, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = viewExposeChecker$CustomDetectorFactory$createDetector$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(View view, LPPresenter lPPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = lPPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(View view, C2LPPresenter c2LPPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = c2LPPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(ViewGroup viewGroup, MobMissCardComponent mobMissCardComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = viewGroup;
        this.l1 = mobMissCardComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(Fragment fragment, KClass kClass, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragment;
        this.l1 = kClass;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(FragmentActivity fragmentActivity, View view, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(FragmentActivity fragmentActivity, MusicPlaylistDetailFragment musicPlaylistDetailFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = musicPlaylistDetailFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(FragmentActivity fragmentActivity, C2LongClickFrameLayout c2LongClickFrameLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = c2LongClickFrameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(NotificationFactory notificationFactory, ComponentName componentName, int i) {
        super(0);
        this.$t = i;
        this.l1 = notificationFactory;
        this.l0 = componentName;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(IMGuessFacialFragment iMGuessFacialFragment, Typeface typeface, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMGuessFacialFragment;
        this.l0 = typeface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(IPlayable iPlayable, MainTitleTagStyle mainTitleTagStyle, int i) {
        super(0);
        this.$t = i;
        this.l1 = iPlayable;
        this.l0 = mainTitleTagStyle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(IPlayable iPlayable, PageContext pageContext, int i) {
        super(0);
        this.$t = i;
        this.l0 = iPlayable;
        this.l1 = pageContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS571S0200000_46(MusicLunaActivity musicLunaActivity, MusicLunaActivity musicLunaActivity2, List<C2191111AiQ> list) {
        super(0);
        this.$t = list;
        this.l1 = musicLunaActivity;
        this.l0 = musicLunaActivity2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(MFPreviewObserveComponent mFPreviewObserveComponent, PreviewState previewState, int i) {
        super(0);
        this.$t = i;
        this.l1 = mFPreviewObserveComponent;
        this.l0 = previewState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(MFPreviewObserveComponent mFPreviewObserveComponent, Ref.BooleanRef booleanRef, int i) {
        super(0);
        this.$t = i;
        this.l1 = mFPreviewObserveComponent;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(Aweme aweme, LPPresenter lPPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = lPPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(Aweme aweme, C2LPPresenter c2LPPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = c2LPPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(RedPacketReceiveActivity redPacketReceiveActivity, RedPacketSendParams redPacketSendParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = redPacketReceiveActivity;
        this.l0 = redPacketSendParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(RedPacketPromotionInfo redPacketPromotionInfo, RedPacketDetailPanel redPacketDetailPanel, int i) {
        super(0);
        this.$t = i;
        this.l0 = redPacketPromotionInfo;
        this.l1 = redPacketDetailPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(RedPacketPreviewDetailPanel redPacketPreviewDetailPanel, C2184461AUn c2184461AUn, int i) {
        super(0);
        this.$t = i;
        this.l0 = redPacketPreviewDetailPanel;
        this.l1 = c2184461AUn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(TransferOpenPanel transferOpenPanel, TransferOpenResponse transferOpenResponse, int i) {
        super(0);
        this.$t = i;
        this.l1 = transferOpenPanel;
        this.l0 = transferOpenResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(MFTopTabComponent mFTopTabComponent, InterfaceC2208671BPq interfaceC2208671BPq, int i) {
        super(0);
        this.$t = i;
        this.l1 = mFTopTabComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(MFTopTabComponent mFTopTabComponent, Integer num, int i) {
        super(0);
        this.$t = i;
        this.l1 = mFTopTabComponent;
        this.l0 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(MABackPressComponent mABackPressComponent, TabRouteConfig tabRouteConfig, int i) {
        super(0);
        this.$t = i;
        this.l1 = mABackPressComponent;
        this.l0 = tabRouteConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(BaseBannerView baseBannerView, BannerWindow bannerWindow, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseBannerView;
        this.l1 = bannerWindow;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(LyricsLiveDataController lyricsLiveDataController, C2198611AuW c2198611AuW, int i) {
        super(0);
        this.$t = i;
        this.l1 = lyricsLiveDataController;
        this.l0 = c2198611AuW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(ShortLyricViewController shortLyricViewController, C2193971An2 c2193971An2, int i) {
        super(0);
        this.$t = i;
        this.l1 = shortLyricViewController;
        this.l0 = c2193971An2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(MLVideoPublishActionComponent mLVideoPublishActionComponent, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = mLVideoPublishActionComponent;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(PublishInsertComponent publishInsertComponent, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = publishInsertComponent;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(RelatedDislikeModule relatedDislikeModule, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = relatedDislikeModule;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(AbsCard absCard, C2Model c2Model, int i) {
        super(0);
        this.$t = i;
        this.l0 = absCard;
        this.l1 = c2Model;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(ProfileNaviEditorViewModel profileNaviEditorViewModel, InterfaceC2186311Aag interfaceC2186311Aag, int i) {
        super(0);
        this.$t = i;
        this.l1 = profileNaviEditorViewModel;
        this.l0 = interfaceC2186311Aag;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS571S0200000_46(Function0 function0, Function0<Unit> function02, FeedC2EntryLongPressPopupWindow feedC2EntryLongPressPopupWindow) {
        super(0);
        this.$t = feedC2EntryLongPressPopupWindow;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(Ref.BooleanRef booleanRef, TransferReceiveViewModel transferReceiveViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = booleanRef;
        this.l1 = transferReceiveViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(JSONObject jSONObject, JSONObject jSONObject2, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONObject;
        this.l1 = jSONObject2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ProfileNaviEditorViewModel.Hl1((Ref.IntRef) aLambdaS571S0200000_46.l1, (Function0) aLambdaS571S0200000_46.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ProfileNaviEditorViewModel.Hl1((Ref.IntRef) aLambdaS571S0200000_46.l1, (Function0) aLambdaS571S0200000_46.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ProfileNaviEditorViewModel.Hl1((Ref.IntRef) aLambdaS571S0200000_46.l1, (Function0) aLambdaS571S0200000_46.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ((ProfileNaviEditorViewModel) aLambdaS571S0200000_46.l1).Ul1(0, (InterfaceC2186311Aag) aLambdaS571S0200000_46.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ((IMGuessFacialFragment) aLambdaS571S0200000_46.l1).YV((Typeface) aLambdaS571S0200000_46.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        final SupportOldArcComponent supportOldArcComponent = (SupportOldArcComponent) aLambdaS571S0200000_46.l1;
        final Fragment fragment = (Fragment) aLambdaS571S0200000_46.l0;
        return new InterfaceC2205021BBp() { // from class: X.1B8Q
            @Override // X.InterfaceC2205021BBp
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC2205151BCc
            public final Fragment getFragment() {
                return fragment;
            }

            @Override // X.C1BBX
            public final C2Feed LIZIZ() {
                return supportOldArcComponent.d;
            }

            @Override // X.InterfaceC2205021BBp
            public final C1B63 LJFF() {
                return supportOldArcComponent.e;
            }

            @Override // X.InterfaceC2205151BCc
            public final FragmentActivity getActivity() {
                return fragment.getActivity();
            }

            @Override // X.InterfaceC2205151BCc
            public final Context getContext() {
                return fragment.getContext();
            }

            @Override // X.InterfaceC2205021BBp
            public final C1BCG getPageConfig() {
                return new C1BCG(supportOldArcComponent);
            }

            @Override // X.C1BBX
            public final C2Scene getScene() {
                return supportOldArcComponent.b.LJ;
            }

            @Override // X.InterfaceC2205021BBp
            public final C20294814Ml LIZ() {
                return ((MobComponent) supportOldArcComponent.c.getValue()).LIZ();
            }

            @Override // X.InterfaceC2205021BBp
            public final C1BCP LIZJ() {
                return ((MobComponent) supportOldArcComponent.c.getValue()).f;
            }

            @Override // X.InterfaceC2205021BBp
            public final C1BCR LJ() {
                return ((MobComponent) supportOldArcComponent.c.getValue()).h;
            }

            @Override // X.C1BBX
            public final String getEventType() {
                return supportOldArcComponent.b.LJ.getValue();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        return ((MusicLunaActivity) aLambdaS571S0200000_46.l1).c4((List) aLambdaS571S0200000_46.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ((BaseOpenPanel) aLambdaS571S0200000_46.l1).LJJJI((RedPacketOpenResponse) aLambdaS571S0200000_46.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ((BaseOpenPanel) aLambdaS571S0200000_46.l1).LJJJI((RedPacketOpenResponse) aLambdaS571S0200000_46.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ((RedPacketPreviewDetailPanel) aLambdaS571S0200000_46.l0).LJIIL((C2184461AUn) aLambdaS571S0200000_46.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        InterfaceC2210131BVg interfaceC2210131BVg = ((MFTopTabComponent) aLambdaS571S0200000_46.l1).n;
        if (interfaceC2210131BVg != null) {
            interfaceC2210131BVg.LIZLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ((MFTopTabComponent) aLambdaS571S0200000_46.l1).LLJ(null, (Integer) aLambdaS571S0200000_46.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        LyricsLiveDataController lyricsLiveDataController = (LyricsLiveDataController) aLambdaS571S0200000_46.l1;
        lyricsLiveDataController.a.setValue((C2198611AuW) aLambdaS571S0200000_46.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        return ((AbsCard) aLambdaS571S0200000_46.l0).onCardPerfMobExtraProvide((C2Model) aLambdaS571S0200000_46.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ((CutVideoRootScene) aLambdaS571S0200000_46.l1).LLJJIJIL((Bundle) aLambdaS571S0200000_46.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ProfileNaviEditorViewModel.Hl1((Ref.IntRef) aLambdaS571S0200000_46.l1, (Function0) aLambdaS571S0200000_46.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        final InterfaceC2180461AFd interfaceC2180461AFd = (InterfaceC2180461AFd) aLambdaS571S0200000_46.l0;
        ((C2180481AFf) aLambdaS571S0200000_46.l1).LIZLLL.getClass();
        final Map map = null;
        return new InterfaceC2180441AFb<Item>(interfaceC2180461AFd, map) { // from class: X.1AFc
            public final Map<Item, Integer> LIZ;

            {
                Intrinsics.checkNotNullParameter(interfaceC2180461AFd, "origin");
                Intrinsics.checkNotNullParameter(map, "firstLevels");
                this.LIZ = map;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ((C1AFV) aLambdaS571S0200000_46.l1).LIZ.LJFF(null);
        Function0 function0 = (Function0) aLambdaS571S0200000_46.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        Context context = ((NotificationFactory) aLambdaS571S0200000_46.l1).LIZ;
        Intent intent = new Intent();
        intent.setComponent((ComponentName) aLambdaS571S0200000_46.l0);
        intent.putExtra("command_from_notification", 2);
        return PendingIntent.getBroadcast(context, 2, intent, 201326592);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        Context context = ((NotificationFactory) aLambdaS571S0200000_46.l1).LIZ;
        Intent intent = new Intent();
        intent.setComponent((ComponentName) aLambdaS571S0200000_46.l0);
        intent.putExtra("command_from_notification", 1);
        return PendingIntent.getBroadcast(context, 1, intent, 201326592);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        return C1CA8.LIZIZ(((NotificationFactory) aLambdaS571S0200000_46.l1).LIZ, (ComponentName) aLambdaS571S0200000_46.l0, 512L);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        return C1CA8.LIZIZ(((NotificationFactory) aLambdaS571S0200000_46.l1).LIZ, (ComponentName) aLambdaS571S0200000_46.l0, 32L);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        return C1CA8.LIZIZ(((NotificationFactory) aLambdaS571S0200000_46.l1).LIZ, (ComponentName) aLambdaS571S0200000_46.l0, 16L);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.1APm] */
    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        Context context = (Context) aLambdaS571S0200000_46.l0;
        final DetailFeedUnReadVideoNumIndicatorView detailFeedUnReadVideoNumIndicatorView = (DetailFeedUnReadVideoNumIndicatorView) aLambdaS571S0200000_46.l1;
        return new DetailFeedUnReadVideoNumIndicatorLayoutManager(context, new AbstractC2183141APl() { // from class: X.1APm
            public float LIZ;

            @Override // X.AbstractC2183141APl
            public final void LIZ(View view, DetailFeedUnReadVideoNumIndicatorRecyclerView detailFeedUnReadVideoNumIndicatorRecyclerView) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                int position;
                if (detailFeedUnReadVideoNumIndicatorRecyclerView == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gax)) == null) {
                    return;
                }
                RecyclerView.LayoutManager layoutManager = detailFeedUnReadVideoNumIndicatorRecyclerView.getLayoutManager();
                if (layoutManager != null) {
                    position = layoutManager.getPosition(view);
                } else {
                    position = -1;
                }
                if (position == detailFeedUnReadVideoNumIndicatorView.getMCurIndex()) {
                    detailFeedUnReadVideoNumIndicatorView.setScaleX(1.0f);
                    detailFeedUnReadVideoNumIndicatorView.setScaleY(1.0f);
                    return;
                }
                DetailFeedUnReadVideoNumIndicatorView detailFeedUnReadVideoNumIndicatorView2 = detailFeedUnReadVideoNumIndicatorView;
                float fAbs = Math.abs(0.5f - ((view.getY() / detailFeedUnReadVideoNumIndicatorRecyclerView.getHeight()) + ((view.getHeight() / 2.0f) / detailFeedUnReadVideoNumIndicatorRecyclerView.getHeight())));
                this.LIZ = fAbs;
                this.LIZ = Math.min(fAbs, 0.65f);
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                float f = this.LIZ;
                float f2 = detailFeedUnReadVideoNumIndicatorView2.d;
                if (f < f2) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    return;
                }
                float fMax = Math.max((f - 0.65f) / (f2 - 0.65f), 0.0f);
                int i = detailFeedUnReadVideoNumIndicatorView2.e;
                layoutParams.width = i;
                layoutParams.height = i;
                view.setScaleX(fMax);
                view.setScaleY(fMax);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        LunaDownloadButton mDownloadButton;
        if (((C2196411Aqy) aLambdaS571S0200000_46.l0).LJFF && (mDownloadButton = ((BaseGuideUseLunaNewStyleDialog) aLambdaS571S0200000_46.l1).getMDownloadButton()) != null) {
            mDownloadButton.LJIIL(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        LunaDownloadButton mDownloadButton;
        if (((C2196411Aqy) aLambdaS571S0200000_46.l0).LJFF && (mDownloadButton = ((BaseGuideUseLunaNewStyleDialog) aLambdaS571S0200000_46.l1).getMDownloadButton()) != null) {
            mDownloadButton.LJIIL(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        Lazy<VipRefresher> lazy = VipRefresher.f;
        return (Boolean) C2191661AjJ.LIZ().LJIIL(null, new ALambdaS554S0200000_29((C2189121AfD) aLambdaS571S0200000_46.l0, (PageContext) aLambdaS571S0200000_46.l1, 32));
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        Lazy<VipRefresher> lazy = VipRefresher.f;
        return (Boolean) C2191661AjJ.LIZ().LJIILJJIL(null, new ALambdaS571S0200000_46((C2189121AfD) aLambdaS571S0200000_46.l0, (PageContext) aLambdaS571S0200000_46.l1, 38));
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ((View) aLambdaS571S0200000_46.l1).setVisibility(0);
        ((View) aLambdaS571S0200000_46.l0).setVisibility(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        Function0 function0 = (Function0) aLambdaS571S0200000_46.l0;
        if (function0 != null) {
            function0.invoke();
        }
        EventBusWrapper.unregister((FeedC2EntryLongPressPopupWindow) aLambdaS571S0200000_46.l1);
        FeedC2EntryLongPressPopupWindow.LIZ((FeedC2EntryLongPressPopupWindow) aLambdaS571S0200000_46.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ((TransferOpenPanel) aLambdaS571S0200000_46.l1).LJJ(((TransferOpenResponse) aLambdaS571S0200000_46.l0).LJJLJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ((TransferOpenPanel) aLambdaS571S0200000_46.l1).LJIL(((TransferOpenResponse) aLambdaS571S0200000_46.l0).LJJLIIJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        if (((Ref.BooleanRef) aLambdaS571S0200000_46.l0).element) {
            ((LiveData) ((TransferReceiveViewModel) aLambdaS571S0200000_46.l1).l.getValue()).setValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        MABackPressComponent mABackPressComponent = (MABackPressComponent) aLambdaS571S0200000_46.l1;
        TabRouteConfig tabRouteConfig = (TabRouteConfig) aLambdaS571S0200000_46.l0;
        mABackPressComponent.getClass();
        MABackPressComponent.LLIIIL(tabRouteConfig);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        MABackPressComponent mABackPressComponent = (MABackPressComponent) aLambdaS571S0200000_46.l1;
        TabRouteConfig tabRouteConfig = (TabRouteConfig) aLambdaS571S0200000_46.l0;
        mABackPressComponent.getClass();
        MABackPressComponent.LLIIIL(tabRouteConfig);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        return new C1ATG(((Fragment) aLambdaS571S0200000_46.l0).getViewModelStore(), new NewInstanceFactory()).LIZ(JvmClassMappingKt.getJavaClass((KClass) aLambdaS571S0200000_46.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ((ShortLyricViewController) aLambdaS571S0200000_46.l1).LJ.setValue((C2193971An2) aLambdaS571S0200000_46.l0);
        ((ShortLyricViewController) aLambdaS571S0200000_46.l1).LJI.setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ((C1B52) aLambdaS571S0200000_46.l1).wM(new C1B50((C1B5U) aLambdaS571S0200000_46.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ViewGroup viewGroup = (ViewGroup) aLambdaS571S0200000_46.l0;
        if (viewGroup != null) {
            final MobMissCardComponent mobMissCardComponent = (MobMissCardComponent) aLambdaS571S0200000_46.l1;
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.1B4W
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    mobMissCardComponent.LJJIIJZLJL(0, "INIT_DATA_SUCCESS", false);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        C0M4N c0m4n = ((RelatedDislikeModule) aLambdaS571S0200000_46.l1).j;
        if (c0m4n != null) {
            c0m4n.wM(new C2208101BNl((Context) aLambdaS571S0200000_46.l0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        C0M4N c0m4n = ((RelatedDislikeModule) aLambdaS571S0200000_46.l1).j;
        if (c0m4n != null) {
            c0m4n.wM(new C2208101BNl((Context) aLambdaS571S0200000_46.l0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        return new C1ATG(((Fragment) aLambdaS571S0200000_46.l0).getViewModelStore(), new com.ss.android.ugc.aweme.tools_detail.common.utils.NewInstanceFactory()).LIZ(JvmClassMappingKt.getJavaClass((KClass) aLambdaS571S0200000_46.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        return new C1ATG(((Fragment) aLambdaS571S0200000_46.l0).getViewModelStore(), new com.ss.android.ugc.aweme.tools_detail.common.utils.NewInstanceFactory()).LIZ(JvmClassMappingKt.getJavaClass((KClass) aLambdaS571S0200000_46.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ((C2194291AnY) aLambdaS571S0200000_46.l1).a.onMusicClick(((MDLunaDataSource) aLambdaS571S0200000_46.l0).getId(), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        C1B7O c1b7o = new C1B7O(((SkeletonFullSpanCard) aLambdaS571S0200000_46.l1).d, (C2Feed) aLambdaS571S0200000_46.l0);
        c1b7o.setC2Feed((C2Feed) aLambdaS571S0200000_46.l0);
        return c1b7o;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ((InterfaceC756550TfG) aLambdaS571S0200000_46.l0).onCompileDone();
        ((VECutVideoPresenter) aLambdaS571S0200000_46.l1).destroy();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ((InterfaceC756550TfG) aLambdaS571S0200000_46.l0).onCompileDone();
        ((VECutVideoPresenter) aLambdaS571S0200000_46.l1).destroy();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        return new C1ATG(((Fragment) aLambdaS571S0200000_46.l0).getViewModelStore(), new com.ss.android.ugc.aweme.tools_detail.common.utils.NewInstanceFactory()).LIZ(JvmClassMappingKt.getJavaClass((KClass) aLambdaS571S0200000_46.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        return new C1ATG(((Fragment) aLambdaS571S0200000_46.l0).getViewModelStore(), new com.ss.android.ugc.aweme.tools_detail.common.utils.NewInstanceFactory()).LIZ(JvmClassMappingKt.getJavaClass((KClass) aLambdaS571S0200000_46.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("category: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l0);
        sb.append(",\n extra: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("category: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l0);
        sb.append(",\n extra: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("category: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l0);
        sb.append(",\n extra: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        InterfaceC2187131Ac0 category = ((InterfaceC2186311Aag) aLambdaS571S0200000_46.l0).getCategory();
        if (category != null) {
            ProfileNaviEditorViewModel profileNaviEditorViewModel = (ProfileNaviEditorViewModel) aLambdaS571S0200000_46.l1;
            C2187081Abv c2187081AbvSl1 = profileNaviEditorViewModel.sl1(category);
            if (c2187081AbvSl1 != null) {
                profileNaviEditorViewModel.setStateImmediate(new ALambdaS930S0100000_46(c2187081AbvSl1, 780));
            }
            profileNaviEditorViewModel.El1();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("category: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l0);
        sb.append(",\n extra: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("category: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l0);
        sb.append(",\n extra: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("category: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l0);
        sb.append(",\n extra: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("category: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l0);
        sb.append(",\n extra: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ((C2180481AFf) aLambdaS571S0200000_46.l1).LIZLLL.getClass();
        InterfaceC2180461AFd interfaceC2180461AFd = (InterfaceC2180461AFd) aLambdaS571S0200000_46.l0;
        ((C2180481AFf) aLambdaS571S0200000_46.l1).LIZJ.getClass();
        final Map map = null;
        Intrinsics.checkNotNull(null);
        final C2180481AFf c2180481AFf = (C2180481AFf) aLambdaS571S0200000_46.l1;
        return new C2180431AFa(new ListCacheFirst(interfaceC2180461AFd, null, null, new Function1<Object, Unit>() { // from class: com.bytedance.ies.fluent.FluentManager$first$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                InterfaceC2180461AFd<Object> interfaceC2180461AFd2;
                if (obj == null) {
                    map.clear();
                    map.clear();
                    Iterator it = ((LinkedHashMap) c2180481AFf.LJIILJJIL).values().iterator();
                    while (it.hasNext()) {
                        Object obj2 = ((C2180431AFa) it.next()).LIZ;
                        if ((obj2 instanceof ListCacheSecond) && obj2 != null) {
                            throw null;
                        }
                    }
                    ((LinkedHashMap) c2180481AFf.LJIILJJIL).clear();
                } else {
                    map.remove(obj);
                    List<Pair> list = MapsKt___MapsKt.toList(map);
                    Map<Object, Object> map2 = map;
                    for (Pair pair : list) {
                        if (Intrinsics.areEqual(pair.getSecond(), obj)) {
                            map2.remove(pair.getFirst());
                        }
                    }
                    C2180431AFa<Object> c2180431AFaRemove = c2180481AFf.LJIILJJIL.remove(obj);
                    if (c2180431AFaRemove == null) {
                        interfaceC2180461AFd2 = null;
                    } else {
                        interfaceC2180461AFd2 = c2180431AFaRemove.LIZ;
                    }
                    if ((interfaceC2180461AFd2 instanceof ListCacheSecond) && interfaceC2180461AFd2 != null) {
                        throw null;
                    }
                }
                return Unit.INSTANCE;
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        View view = (View) aLambdaS571S0200000_46.l0;
        C1BR7 c1br7 = new C1BR7((DmtViewPager) view, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jje));
        ViewExposeChecker$CustomDetectorFactory$createDetector$1 viewExposeChecker$CustomDetectorFactory$createDetector$1 = (ViewExposeChecker$CustomDetectorFactory$createDetector$1) aLambdaS571S0200000_46.l1;
        C1BGL c1bglLIZ = viewExposeChecker$CustomDetectorFactory$createDetector$1.LIZ();
        Intrinsics.checkNotNullParameter(c1bglLIZ, "<set-?>");
        c1br7.LIZLLL = c1bglLIZ;
        View viewLIZIZ = viewExposeChecker$CustomDetectorFactory$createDetector$1.LIZIZ();
        Intrinsics.checkNotNullParameter(viewLIZIZ, "<set-?>");
        c1br7.LJ = viewLIZIZ;
        return c1br7;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("category: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l0);
        sb.append(",\n extra: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        DislikeVM dislikeVM;
        NextLiveData<Pair<Boolean, String>> nextLiveData;
        String aid = ((Aweme) aLambdaS571S0200000_46.l0).getAid();
        if (aid != null && (dislikeVM = (DislikeVM) ((LPPresenter) aLambdaS571S0200000_46.l1).LJIIJJI.getValue()) != null && (nextLiveData = dislikeVM.b) != null) {
            nextLiveData.setValue(new Pair<>(Boolean.TRUE, aid));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        if (((Number) C2InnerAnimPixelCopyOpt.LIZ.getValue()).intValue() > 0) {
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS571S0200000_46.l0;
            View view = (View) aLambdaS571S0200000_46.l1;
            Intrinsics.checkNotNull(view);
            return new SurfaceSlidesAnimModelProvider(fragmentActivity, view, null, 24);
        }
        View view2 = (View) aLambdaS571S0200000_46.l1;
        Intrinsics.checkNotNull(view2);
        return new C0WV3(view2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("category: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l0);
        sb.append(",\n extra: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        DislikeVM dislikeVM;
        NextLiveData<Pair<Boolean, String>> nextLiveData;
        String aid = ((Aweme) aLambdaS571S0200000_46.l0).getAid();
        if (aid != null && (dislikeVM = (DislikeVM) ((C2LPPresenter) aLambdaS571S0200000_46.l1).LJIIJJI.getValue()) != null && (nextLiveData = dislikeVM.b) != null) {
            nextLiveData.setValue(new Pair<>(Boolean.TRUE, aid));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        if (((Number) C2InnerAnimPixelCopyOpt.LIZ.getValue()).intValue() > 0) {
            return new SurfaceSlidesAnimModelProvider((FragmentActivity) aLambdaS571S0200000_46.l0, (View) aLambdaS571S0200000_46.l1, null, 24);
        }
        return new C0WV3((View) aLambdaS571S0200000_46.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ((Function2) aLambdaS571S0200000_46.l1).invoke(Boolean.FALSE, null);
        CompletionBlock completionBlock = (CompletionBlock) aLambdaS571S0200000_46.l0;
        XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC2196611ArI.class);
        InterfaceC2196611ArI interfaceC2196611ArI = (InterfaceC2196611ArI) xBaseModelCreateModel;
        interfaceC2196611ArI.setClickArea(DirectToLunaClickArea.CONFIRM.getValue());
        interfaceC2196611ArI.setActivePopStatus(C2197561Asp.LIZIZ());
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateModel, null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("category: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l0);
        sb.append(",\n extra: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        TrackPlayable trackPlayable;
        Track track;
        IPlayable iPlayable = (IPlayable) aLambdaS571S0200000_46.l0;
        if (!(iPlayable instanceof TrackPlayable) || (trackPlayable = (TrackPlayable) iPlayable) == null || (track = trackPlayable.getTrack()) == null) {
            return null;
        }
        return (Unit) C2192311AkM.LIZ(track, new ALambdaS877S0100000_46((PageContext) aLambdaS571S0200000_46.l1, 364));
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        C2192731Al2 c2192731Al2;
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog((FragmentActivity) aLambdaS571S0200000_46.l0);
        asyncServiceAsyncSpi.execute(new ALambdaS522S0200000_50((FragmentActivity) aLambdaS571S0200000_46.l0, (MusicPlaylistDetailFragment) aLambdaS571S0200000_46.l1, 31));
        C2191221Aib c2191221Aib = ((MusicPlaylistDetailFragment) aLambdaS571S0200000_46.l1).v;
        if (c2191221Aib != null && (c2192731Al2 = c2191221Aib.LIZIZ) != null) {
            c2192731Al2.pause(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        boolean z;
        CopyrightStatus copyrightStatus = ((C2194521Anv) ((C2194581Ao1) aLambdaS571S0200000_46.l0)).LJIJ;
        if (copyrightStatus != null && copyrightStatus.canPlay()) {
            z = true;
        } else {
            z = false;
        }
        MusicLoggerUtil.LJJLIIIJJIZ(Boolean.valueOf(z), (C2194521Anv) ((C2194581Ao1) aLambdaS571S0200000_46.l0), ((MusicPlaylistDetailViewModel) aLambdaS571S0200000_46.l1).e, "playlist_detail");
        ((MusicPlaylistDetailViewModel) aLambdaS571S0200000_46.l1).el1((C2194581Ao1) aLambdaS571S0200000_46.l0, true, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        String str;
        DuxTextView duxTextViewLLIIZ = ((MFPreviewObserveComponent) aLambdaS571S0200000_46.l1).LLIIZ();
        PreviewState previewState = (PreviewState) aLambdaS571S0200000_46.l0;
        duxTextViewLLIIZ.setTranslationX(0.0f);
        if (Intrinsics.areEqual(previewState, PreviewState.NORMAL_TO_DOUBLE_PREVIEW.INSTANCE)) {
            str = "双列";
        } else if (Intrinsics.areEqual(previewState, PreviewState.NORMAL_TO_SINGLE_PREVIEW.INSTANCE)) {
            str = "单列";
        } else {
            str = "";
        }
        duxTextViewLLIIZ.setText(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        String str;
        DuxTextView duxTextViewLLIILZL = ((MFPreviewObserveComponent) aLambdaS571S0200000_46.l1).LLIILZL();
        PreviewState previewState = (PreviewState) aLambdaS571S0200000_46.l0;
        duxTextViewLLIILZL.setAlpha(1.0f);
        duxTextViewLLIILZL.setTranslationX(0.0f);
        if (Intrinsics.areEqual(previewState, PreviewState.NORMAL_TO_DOUBLE_PREVIEW.INSTANCE)) {
            str = "单列";
        } else if (Intrinsics.areEqual(previewState, PreviewState.NORMAL_TO_SINGLE_PREVIEW.INSTANCE)) {
            str = "双列";
        } else {
            str = "";
        }
        duxTextViewLLIILZL.setText(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        String strLJIIJJI;
        TextView textView = (TextView) ((MFPreviewObserveComponent) aLambdaS571S0200000_46.l1).n.getValue();
        PreviewState previewState = (PreviewState) aLambdaS571S0200000_46.l0;
        if (!Intrinsics.areEqual(previewState, PreviewState.NORMAL_TO_DOUBLE_PREVIEW.INSTANCE) ? !Intrinsics.areEqual(previewState, PreviewState.NORMAL_TO_SINGLE_PREVIEW.INSTANCE) || (strLJIIJJI = C2PreviewWindowLayoutConfig.LIZIZ().LJIIJJI()) == null : (strLJIIJJI = C2PreviewWindowLayoutConfig.LIZIZ().LJ()) == null) {
            strLJIIJJI = "";
        }
        textView.setText(strLJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("category: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l0);
        sb.append(",\n extra: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        if (((C1BLU) aLambdaS571S0200000_46.l0).LIZ) {
            Keva keva = C2207481BLb.LIZ;
            C2207481BLb.LIZIZ = true;
            C2207481BLb.LJI();
            C2207501BLd.LIZ.getClass();
            C2207501BLd.LIZJ();
            C2207551BLi.LIZ();
            ((FeedC2RecommendEntryPresenter) aLambdaS571S0200000_46.l1).LJJJJZ();
        }
        FeedC2RecommendEntryPresenter feedC2RecommendEntryPresenter = (FeedC2RecommendEntryPresenter) aLambdaS571S0200000_46.l1;
        if (((C1BLU) aLambdaS571S0200000_46.l0).LIZ) {
            C2LongClickFrameLayout c2LongClickFrameLayout = feedC2RecommendEntryPresenter.q;
            if (c2LongClickFrameLayout != null) {
                ViewExtensionsKt.LJIIIIZZ(c2LongClickFrameLayout);
            }
        } else {
            C2LongClickFrameLayout c2LongClickFrameLayout2 = feedC2RecommendEntryPresenter.q;
            if (c2LongClickFrameLayout2 != null) {
                ViewExtensionsKt.makeGone(c2LongClickFrameLayout2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        C1AYJ c1ayj = C1AYJ.LIZ;
        RedPacketReceiveActivity ctx = (RedPacketReceiveActivity) aLambdaS571S0200000_46.l1;
        RedPacketSendParams redPacketSendParams = (RedPacketSendParams) aLambdaS571S0200000_46.l0;
        redPacketSendParams.setDelayTime(-1L);
        c1ayj.getClass();
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        c1ayj.LJIIIIZZ(ctx, false, redPacketSendParams);
        ((RedPacketReceiveActivity) aLambdaS571S0200000_46.l1).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        BaseOpenPanel baseOpenPanel = (BaseOpenPanel) aLambdaS571S0200000_46.l1;
        FragmentActivity fragmentActivity = baseOpenPanel.a;
        ALambdaS571S0200000_46 aLambdaS571S0200000_462 = new ALambdaS571S0200000_46(baseOpenPanel, (RedPacketOpenResponse) aLambdaS571S0200000_46.l0, 56);
        IMRedPacketCommonConfig.LIZ.getClass();
        CJPayKotlinExtensionsKt.postDelaySafely(fragmentActivity, aLambdaS571S0200000_462, IMRedPacketCommonConfig.LIZ().getDelayTime());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        String teaSource;
        RedPacketInfo redPacketInfoLJJZZI;
        C1726060uuP.LIZIZ(((RedPacketPromotionInfo) aLambdaS571S0200000_46.l0).getPageUrl(), "red_packet_detail");
        RedPacketDetailResponse value = ((RedPacketDetailPanel) aLambdaS571S0200000_46.l1).LJJIJ().ql1().getValue();
        if (value == null || (redPacketInfoLJJZZI = value.LJJZZI()) == null || (teaSource = redPacketInfoLJJZZI.getTeaSource()) == null) {
            teaSource = "";
        }
        C1AYN.LJIIJJI(teaSource, "lynx_promotion_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("category: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l0);
        sb.append(",\n extra: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ((TransferOpenPanel) aLambdaS571S0200000_46.l1).LJIL(((TransferOpenResponse) aLambdaS571S0200000_46.l0).LJJLIIJ());
        TransferOpenPanel transferOpenPanel = (TransferOpenPanel) aLambdaS571S0200000_46.l1;
        String transferOrderNo = ((TransferOpenResponse) aLambdaS571S0200000_46.l0).getTransferOrderNo();
        transferOpenPanel.getClass();
        TransferOpenPanel.LJIJJLI(1, transferOrderNo);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ((TransferOpenPanel) aLambdaS571S0200000_46.l1).LJJ(((TransferOpenResponse) aLambdaS571S0200000_46.l0).LJJLJ());
        TransferOpenPanel transferOpenPanel = (TransferOpenPanel) aLambdaS571S0200000_46.l1;
        String transferOrderNo = ((TransferOpenResponse) aLambdaS571S0200000_46.l0).getTransferOrderNo();
        transferOpenPanel.getClass();
        TransferOpenPanel.LJIJJLI(0, transferOrderNo);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("category: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l0);
        sb.append(",\n extra: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        BannerViewVisibleDetector bannerViewVisibleDetector = BannerViewVisibleDetector.INSTANCE;
        Activity currentActivity = PageUtil.INSTANCE.getCurrentActivity();
        View view = null;
        if (currentActivity != null && (window = currentActivity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) {
            view = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        }
        bannerViewVisibleDetector.detectCoveredOnAnimEnd(view, (BaseBannerView) aLambdaS571S0200000_46.l0, (BannerWindow) aLambdaS571S0200000_46.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ILunaVipPopupTrigger iLunaVipPopupTrigger;
        C2193341Am1 c2193341Am1 = (C2193341Am1) aLambdaS571S0200000_46.l1;
        InterfaceC2193541AmL interfaceC2193541AmL = c2193341Am1.a;
        if ((interfaceC2193541AmL instanceof ILunaVipPopupTrigger) && (iLunaVipPopupTrigger = (ILunaVipPopupTrigger) interfaceC2193541AmL) != null) {
            iLunaVipPopupTrigger.ho(ILunaVipPopupTrigger.Type.POP_UP, ((CommonSnackBar) aLambdaS571S0200000_46.l0).LJIIIZ, "vip_song_skip_toast", c2193341Am1.LJJIII());
        }
        CommonSnackBar commonSnackBar = (CommonSnackBar) aLambdaS571S0200000_46.l0;
        C1B01 c1b01 = C1B01.LIZIZ;
        commonSnackBar.LJIILJJIL(C1B01.LJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("category: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l0);
        sb.append(",\n extra: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("category: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l0);
        sb.append(",\n extra: ");
        sb.append((JSONObject) aLambdaS571S0200000_46.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nodeSwitchLiveData[");
        C2209401BSl c2209401BSl = (C2209401BSl) aLambdaS571S0200000_46.l0;
        if (c2209401BSl != null) {
            str = c2209401BSl.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("] is null, switchInfo: ");
        sb.append((C1016980cSj) aLambdaS571S0200000_46.l1);
        ALog.e("Tetris-ObserveManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nodeSwitchLiveData[");
        C2209401BSl c2209401BSl = (C2209401BSl) aLambdaS571S0200000_46.l0;
        if (c2209401BSl != null) {
            str = c2209401BSl.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("] is null, switchInfo: ");
        sb.append((C1016980cSj) aLambdaS571S0200000_46.l1);
        ALog.e("Tetris-ObserveManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nodeSwitchLiveData[");
        C2209401BSl c2209401BSl = (C2209401BSl) aLambdaS571S0200000_46.l0;
        if (c2209401BSl != null) {
            str = c2209401BSl.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("] is null, switchInfo: ");
        sb.append((C1016980cSj) aLambdaS571S0200000_46.l1);
        ALog.e("Tetris-ObserveManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        ProfileNaviEditorViewModel profileNaviEditorViewModel;
        C2187081Abv c2187081AbvSl1;
        InterfaceC2187131Ac0 category = ((InterfaceC2186311Aag) aLambdaS571S0200000_46.l0).getCategory();
        if (category != null && (c2187081AbvSl1 = (profileNaviEditorViewModel = (ProfileNaviEditorViewModel) aLambdaS571S0200000_46.l1).sl1(category)) != null) {
            profileNaviEditorViewModel.setStateImmediate(new ALambdaS930S0100000_46(c2187081AbvSl1, 780));
        }
        ((ProfileNaviEditorViewModel) aLambdaS571S0200000_46.l1).El1();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        if (Build.VERSION.SDK_INT >= 31) {
            NotificationFactory notificationFactory = (NotificationFactory) aLambdaS571S0200000_46.l1;
            ComponentName componentName = (ComponentName) aLambdaS571S0200000_46.l0;
            Context applicationContext = notificationFactory.LIZ.getApplicationContext();
            Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(applicationContext.getPackageManager(), applicationContext.getPackageName());
            if (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage == null) {
                return notificationFactory.LIZ(componentName);
            }
            PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(applicationContext, 3, intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage, 201326592);
            Intrinsics.checkNotNullExpressionValue(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity, "getActivity(context, COM…ingIntent.FLAG_IMMUTABLE)");
            return pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity;
        }
        return ((NotificationFactory) aLambdaS571S0200000_46.l1).LIZ((ComponentName) aLambdaS571S0200000_46.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        FragmentActivity activity;
        int i = 1;
        ((View) aLambdaS571S0200000_46.l0).getParent().requestDisallowInterceptTouchEvent(true);
        final LPPresenter lPPresenter = (LPPresenter) aLambdaS571S0200000_46.l1;
        lPPresenter.getClass();
        if (IPadCommonServiceDelegate.INSTANCE.isPad() && (activity = lPPresenter.LJFF.getFragment().getActivity()) != null) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            final BreakPointUpdate breakPointUpdate = new BreakPointUpdate(i, DuxWindowAdaptManager.LJIIIZ(), DuxWindowAdaptManager.LJIIJ(), DuxWindowAdaptManager.LJI(null));
            BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) activity);
            breakPointConfig.setOrientation(3);
            lPPresenter.LJIILJJIL = DuxWindowAdaptManager.LIZ(breakPointConfig, new OnBreakPointChangeListener() { // from class: X.1BCx
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
                    Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
                    if (Intrinsics.areEqual(breakPointUpdate, windowSizeWithPageSize)) {
                        return;
                    }
                    LPPresenter lPPresenter2 = lPPresenter;
                    ActionPanel actionPanel = lPPresenter2.LJIIIZ;
                    if (actionPanel != null) {
                        actionPanel.LIZ();
                    }
                    DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                    Observer<BreakPointUpdate> observer = lPPresenter2.LJIILJJIL;
                    duxWindowAdaptManager.getClass();
                    DuxWindowAdaptManager.LJIJ(observer);
                    lPPresenter2.LJIILJJIL = null;
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        FragmentActivity activity;
        int i = 1;
        ((View) aLambdaS571S0200000_46.l0).getParent().requestDisallowInterceptTouchEvent(true);
        final C2LPPresenter c2LPPresenter = (C2LPPresenter) aLambdaS571S0200000_46.l1;
        c2LPPresenter.getClass();
        if ((IPadCommonServiceDelegate.INSTANCE.isPad() || (((Boolean) C2DislikePanelFoldOpt.LIZ.getValue()).booleanValue() && IFoldCommonServiceDelegate.INSTANCE.isFoldDevice())) && (activity = c2LPPresenter.LJFF.getFragment().getActivity()) != null) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            final BreakPointUpdate breakPointUpdate = new BreakPointUpdate(i, DuxWindowAdaptManager.LJIIIZ(), DuxWindowAdaptManager.LJIIJ(), DuxWindowAdaptManager.LJI(null));
            BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) activity);
            breakPointConfig.setOrientation(3);
            c2LPPresenter.LJIILIIL = DuxWindowAdaptManager.LIZ(breakPointConfig, new OnBreakPointChangeListener() { // from class: X.1BCy
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
                    Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
                    if (Intrinsics.areEqual(breakPointUpdate, windowSizeWithPageSize)) {
                        return;
                    }
                    C2LPPresenter c2LPPresenter2 = c2LPPresenter;
                    C2ActionPanel c2ActionPanel = c2LPPresenter2.LJIIIZ;
                    if (c2ActionPanel != null) {
                        c2ActionPanel.LIZLLL();
                    }
                    DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                    Observer<BreakPointUpdate> observer = c2LPPresenter2.LJIILIIL;
                    duxWindowAdaptManager.getClass();
                    DuxWindowAdaptManager.LJIJ(observer);
                    c2LPPresenter2.LJIILIIL = null;
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        FeedAvatarEntranceRootLayout feedAvatarEntranceRootLayout;
        C1BMR c1bmr = (C1BMR) aLambdaS571S0200000_46.l1;
        FeedAvatarEntranceIdentify feedAvatarEntranceIdentifyLJFF = c1bmr.LJJIZ().LJFF();
        if (feedAvatarEntranceIdentifyLJFF != null) {
            c1bmr.f4604t = feedAvatarEntranceIdentifyLJFF;
            final C1BMR c1bmr2 = (C1BMR) aLambdaS571S0200000_46.l1;
            FeedAvatarEntranceRootLayout feedAvatarEntranceRootLayout2 = c1bmr2.q;
            if (feedAvatarEntranceRootLayout2 != null) {
                final View view = (View) aLambdaS571S0200000_46.l0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(feedAvatarEntranceRootLayout2, new View.OnLongClickListener() { // from class: X.1BMQ
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view2) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view2);
                        }
                        OperateMonitor.onLongClick(view2, C1BMQ.class.getName());
                        return LIZ(this, view2);
                    }

                    public static boolean LIZ(C1BMQ c1bmq, View view2) throws Throwable {
                        FeedAvatarEntranceIdentify feedAvatarEntranceIdentify;
                        IFeedAvatarEntranceFactory iFeedAvatarEntranceFactoryLJFF;
                        final IFeedAvatarEntranceService iFeedAvatarEntranceServiceLJII;
                        final IFeedAvatarEntranceFactory iFeedAvatarEntranceFactoryLJFF2;
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",3,");
                                sb.append(c1bmq.toString());
                                sb.append(',');
                                if (view2 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.avatar_entrance.q.FeedAvatarEntrancePresenter$onAsyncBind$1$1", "com_ss_android_ugc_aweme_feed_avatar_entrance_quick_FeedAvatarEntrancePresenter$onAsyncBind$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        C1BMR c1bmr3 = c1bmr2;
                        IFeedAvatarEntranceService iFeedAvatarEntranceService = c1bmr3.s;
                        boolean z = false;
                        if (iFeedAvatarEntranceService != null && (feedAvatarEntranceIdentify = c1bmr3.f4604t) != null && (iFeedAvatarEntranceFactoryLJFF = iFeedAvatarEntranceService.LJFF(feedAvatarEntranceIdentify)) != null) {
                            int[] iArr = new int[2];
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, iFeedAvatarEntranceFactoryLJFF.LIZJ());
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
                                float f = iArr[0];
                                C1BMT c1bmt = new C1BMT(new RectF(f, iArr[1], view2.getWidth() + f, iArr[1] + view2.getWidth()), iFeedAvatarEntranceFactoryLJFF.LJII(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredWidth(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredHeight());
                                C1BMR c1bmr4 = c1bmr2;
                                FragmentActivity activity = c1bmr2.LJJIZ().fragment.getActivity();
                                if (activity != null) {
                                    c1bmr4.u = new C1BMS(activity);
                                    C1BMR c1bmr5 = c1bmr2;
                                    final C1BMS c1bms = c1bmr5.u;
                                    if (c1bms != null) {
                                        View anchorView = view;
                                        final VideoItemParams videoItemParams = c1bmr5.LJJIZ();
                                        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
                                        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                                        final FeedAvatarEntranceIdentify feedAvatarEntranceIdentifyLJFF2 = videoItemParams.LJFF();
                                        if (feedAvatarEntranceIdentifyLJFF2 != null && (iFeedAvatarEntranceServiceLJII = FeedAvatarEntranceImpl.LJII()) != null && (iFeedAvatarEntranceFactoryLJFF2 = iFeedAvatarEntranceServiceLJII.LJFF(feedAvatarEntranceIdentifyLJFF2)) != null) {
                                            RectF rectF = c1bmt.LIZ;
                                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c1bms.LIZ), c1bmt.LIZIZ, c1bms.LIZLLL, false);
                                            FrameLayout frameLayout = c1bms.LIZLLL;
                                            if (frameLayout != null) {
                                                frameLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                            }
                                            View view3 = c1bms.LIZIZ;
                                            if (view3 != null) {
                                                view3.setBackgroundColor(771751936);
                                            }
                                            float f2 = 48;
                                            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                            int i = ((int) rectF.left) - ((iRoundToInt - c1bmt.LIZJ) / 2);
                                            int statusBarHeight = (((int) rectF.top) - ((iRoundToInt2 - c1bmt.LIZLLL) / 2)) - UIUtils.getStatusBarHeight(c1bms.LIZ);
                                            FrameLayout frameLayout2 = c1bms.LIZLLL;
                                            if (frameLayout2 != null) {
                                                ViewUtilsKt.LJII(frameLayout2, i, statusBarHeight, 0, 0);
                                            }
                                            View view4 = c1bms.LIZIZ;
                                            if (view4 != null) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS40S0100000_2(c1bms, 2037));
                                            }
                                            View view5 = c1bms.LIZJ;
                                            if (view5 != null) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.feed.avatar_entrance.ui.FeedAvatarMaskEntrancePopupWindow$show$2
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view6) {
                                                        ViewEventTracker.onViewClick(view6);
                                                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                                            LIZ(this, view6);
                                                        } else {
                                                            OperateMonitor.onClick(view6, FeedAvatarMaskEntrancePopupWindow$show$2.class.getName());
                                                            LIZ(this, view6);
                                                        }
                                                    }

                                                    public static void LIZ(FeedAvatarMaskEntrancePopupWindow$show$2 feedAvatarMaskEntrancePopupWindow$show$2, View view6) {
                                                        String simpleName2;
                                                        feedAvatarMaskEntrancePopupWindow$show$2.getClass();
                                                        FeedAvatarEntranceIdentify entrance = feedAvatarEntranceIdentifyLJFF2;
                                                        VideoItemParams videoItemParams2 = videoItemParams;
                                                        Intrinsics.checkNotNullParameter(entrance, "entrance");
                                                        Intrinsics.checkNotNullParameter(videoItemParams2, "videoItemParams");
                                                        Task.callInBackground(new ACallableS104S0200000_4(entrance, videoItemParams2, 6));
                                                        C1BMS c1bms2 = c1bms;
                                                        VideoItemParams videoItemParams3 = videoItemParams;
                                                        String strLJI = iFeedAvatarEntranceFactoryLJFF2.LJI();
                                                        ALambdaS319S0300000_46 aLambdaS319S0300000_46 = new ALambdaS319S0300000_46(iFeedAvatarEntranceServiceLJII, feedAvatarEntranceIdentifyLJFF2, c1bms, 13);
                                                        c1bms2.getClass();
                                                        FragmentActivity activity2 = videoItemParams3.feedItemFragment.getActivity();
                                                        if (activity2 != null) {
                                                            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity2);
                                                            duxAlertDialogBuilder.title(strLJI);
                                                            duxAlertDialogBuilder.message("隐藏后可长按视频添加");
                                                            duxAlertDialogBuilder.negativeButton("取消", new ALambdaS582S0200000_4(videoItemParams3, c1bms2, 5));
                                                            duxAlertDialogBuilder.positiveButton("隐藏", new ALambdaS327S0300000_4((Function0) aLambdaS319S0300000_46, (Function0<Unit>) videoItemParams3, (VideoItemParams) c1bms2, (C1BMS) 0));
                                                            duxAlertDialogBuilder.show();
                                                        }
                                                        try {
                                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                                String strLIZ2 = v2.LIZ();
                                                                StringBuilder sb2 = new StringBuilder();
                                                                sb2.append(System.currentTimeMillis());
                                                                sb2.append(",2,");
                                                                sb2.append(feedAvatarMaskEntrancePopupWindow$show$2.toString());
                                                                sb2.append(',');
                                                                if (view6 == null) {
                                                                    simpleName2 = null;
                                                                } else {
                                                                    simpleName2 = view6.getClass().getSimpleName();
                                                                }
                                                                sb2.append(simpleName2);
                                                                sb2.append(',');
                                                                sb2.append(strLIZ2);
                                                                C0XNL.LIZJ.LIZ(sb2.toString());
                                                            }
                                                        } catch (Exception e2) {
                                                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.avatar_entrance.ui.FeedAvatarMaskEntrancePopupWindow$show$2", "com_ss_android_ugc_aweme_feed_avatar_entrance_ui_FeedAvatarMaskEntrancePopupWindow$show$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                                        }
                                                    }
                                                });
                                            }
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c1bms, anchorView, 0, 0, 0);
                                            View view6 = c1bms.LJ;
                                            if (view6 != null) {
                                                ViewExtensionsKt.LJIIIIZZ(view6);
                                            }
                                            Task.callInBackground(new ACallableS104S0200000_4(feedAvatarEntranceIdentifyLJFF2, videoItemParams, 7));
                                            FeedAvatarEntranceRootLayout feedAvatarEntranceRootLayout3 = c1bmr2.q;
                                            if (feedAvatarEntranceRootLayout3 != null) {
                                                ViewExtensionsKt.LJII(feedAvatarEntranceRootLayout3);
                                            }
                                        }
                                    }
                                    final C1BMR c1bmr6 = c1bmr2;
                                    C1BMS c1bms2 = c1bmr6.u;
                                    if (c1bms2 != null) {
                                        c1bms2.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.1BMU
                                            @Override // android.widget.PopupWindow.OnDismissListener
                                            public final void onDismiss() {
                                                FeedAvatarEntranceRootLayout feedAvatarEntranceRootLayout4;
                                                C1BMR c1bmr7 = c1bmr6;
                                                c1bmr7.u = null;
                                                IFeedAvatarEntranceService iFeedAvatarEntranceService2 = c1bmr7.s;
                                                if (iFeedAvatarEntranceService2 != null && iFeedAvatarEntranceService2.LIZIZ(c1bmr7.f4604t) && (feedAvatarEntranceRootLayout4 = c1bmr6.q) != null) {
                                                    ViewExtensionsKt.LJIIIIZZ(feedAvatarEntranceRootLayout4);
                                                }
                                            }
                                        });
                                    }
                                    z = true;
                                }
                            }
                        }
                        Boolean boolValueOf = Boolean.valueOf(z);
                        if (boolValueOf != null) {
                            return boolValueOf.booleanValue();
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
            }
            C1BMR c1bmr3 = (C1BMR) aLambdaS571S0200000_46.l1;
            FeedAvatarEntranceRootLayout feedAvatarEntranceRootLayout3 = c1bmr3.q;
            if (feedAvatarEntranceRootLayout3 != null) {
                feedAvatarEntranceRootLayout3.setOnChildClickListener(new ALambdaS835S0100000_4(c1bmr3, 196));
            }
            C1BMR c1bmr4 = (C1BMR) aLambdaS571S0200000_46.l1;
            IFeedAvatarEntranceService iFeedAvatarEntranceService = c1bmr4.s;
            if (iFeedAvatarEntranceService != null) {
                FeedAvatarEntranceIdentify feedAvatarEntranceIdentify = c1bmr4.f4604t;
                if (feedAvatarEntranceIdentify != null) {
                    iFeedAvatarEntranceService.LIZ(feedAvatarEntranceIdentify, c1bmr4.r);
                }
            } else {
                FeedAvatarEntranceRootLayout feedAvatarEntranceRootLayout4 = c1bmr4.q;
                if (feedAvatarEntranceRootLayout4 != null) {
                    ViewExtensionsKt.makeGone(feedAvatarEntranceRootLayout4);
                }
            }
            C1BMR c1bmr5 = (C1BMR) aLambdaS571S0200000_46.l1;
            IFeedAvatarEntranceService iFeedAvatarEntranceService2 = c1bmr5.s;
            if (iFeedAvatarEntranceService2 != null && iFeedAvatarEntranceService2.LIZIZ(c1bmr5.f4604t) && (feedAvatarEntranceRootLayout = ((C1BMR) aLambdaS571S0200000_46.l1).q) != null) {
                ViewExtensionsKt.LJIIIIZZ(feedAvatarEntranceRootLayout);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        String strLIZLLL;
        TextView textView = (TextView) ((MFPreviewObserveComponent) aLambdaS571S0200000_46.l1).j.getValue();
        PreviewState previewState = (PreviewState) aLambdaS571S0200000_46.l0;
        if (!Intrinsics.areEqual(previewState, PreviewState.NORMAL_TO_DOUBLE_PREVIEW.INSTANCE) ? !Intrinsics.areEqual(previewState, PreviewState.NORMAL_TO_SINGLE_PREVIEW.INSTANCE) || (strLIZLLL = ((C1921660zzt) C2PreviewVerticalLayoutConfig.LIZIZ.getValue()).LIZLLL()) == null : (strLIZLLL = ((C1921660zzt) C2PreviewVerticalLayoutConfig.LIZIZ.getValue()).LIZ()) == null) {
            strLIZLLL = "";
        }
        textView.setText(strLIZLLL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        String strCurrentShowTab;
        if (C2PreviewTabIconStyleExp.LIZ()) {
            MFPreviewObserveComponent mFPreviewObserveComponent = (MFPreviewObserveComponent) aLambdaS571S0200000_46.l1;
            KProperty<Object>[] kPropertyArr = MFPreviewObserveComponent.T;
            mFPreviewObserveComponent.LLILZLL(false);
        }
        C2MoveAnimHelper c2MoveAnimHelper = C2MoveAnimHelper.LIZ;
        FragmentActivity activity = ((MFPreviewObserveComponent) aLambdaS571S0200000_46.l1).getActivity();
        c2MoveAnimHelper.getClass();
        InterfaceC1665400tKZ interfaceC1665400tKZLJIILIIL = C2MoveAnimHelper.LJIILIIL(activity);
        Aweme currentItem = null;
        if (interfaceC1665400tKZLJIILIIL != null) {
            currentItem = interfaceC1665400tKZLJIILIIL.getCurrentItem();
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || (strCurrentShowTab = topTabAbility.currentShowTab(true)) == null) {
            strCurrentShowTab = "";
        }
        C2MoveAnimHelper.LJIL(currentItem, "click_small_window_refresh", strCurrentShowTab, ((Ref.BooleanRef) aLambdaS571S0200000_46.l0).element);
        if (!C2PreviewTabIconStyleExp.LIZ()) {
            MFPreviewObserveComponent mFPreviewObserveComponent2 = (MFPreviewObserveComponent) aLambdaS571S0200000_46.l1;
            KProperty<Object>[] kPropertyArr2 = MFPreviewObserveComponent.T;
            mFPreviewObserveComponent2.LLILZLL(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        String strCurrentShowTab;
        if (C2PreviewTabIconStyleExp.LIZ()) {
            MFPreviewObserveComponent mFPreviewObserveComponent = (MFPreviewObserveComponent) aLambdaS571S0200000_46.l1;
            KProperty<Object>[] kPropertyArr = MFPreviewObserveComponent.T;
            mFPreviewObserveComponent.LLILZLL(false);
        }
        C2MoveAnimHelper c2MoveAnimHelper = C2MoveAnimHelper.LIZ;
        FragmentActivity activity = ((MFPreviewObserveComponent) aLambdaS571S0200000_46.l1).getActivity();
        c2MoveAnimHelper.getClass();
        InterfaceC1665400tKZ interfaceC1665400tKZLJIILIIL = C2MoveAnimHelper.LJIILIIL(activity);
        Aweme currentItem = null;
        if (interfaceC1665400tKZLJIILIIL != null) {
            currentItem = interfaceC1665400tKZLJIILIIL.getCurrentItem();
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || (strCurrentShowTab = topTabAbility.currentShowTab(true)) == null) {
            strCurrentShowTab = "";
        }
        C2MoveAnimHelper.LJIL(currentItem, "click_small_window_refresh", strCurrentShowTab, ((Ref.BooleanRef) aLambdaS571S0200000_46.l0).element);
        if (!C2PreviewTabIconStyleExp.LIZ()) {
            MFPreviewObserveComponent mFPreviewObserveComponent2 = (MFPreviewObserveComponent) aLambdaS571S0200000_46.l1;
            KProperty<Object>[] kPropertyArr2 = MFPreviewObserveComponent.T;
            mFPreviewObserveComponent2.LLILZLL(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        String strCurrentShowTab;
        if (C2PreviewTabIconStyleExp.LIZ()) {
            MFPreviewObserveComponent mFPreviewObserveComponent = (MFPreviewObserveComponent) aLambdaS571S0200000_46.l1;
            KProperty<Object>[] kPropertyArr = MFPreviewObserveComponent.T;
            mFPreviewObserveComponent.LLILZLL(false);
        }
        C2MoveAnimHelper c2MoveAnimHelper = C2MoveAnimHelper.LIZ;
        FragmentActivity activity = ((MFPreviewObserveComponent) aLambdaS571S0200000_46.l1).getActivity();
        c2MoveAnimHelper.getClass();
        InterfaceC1665400tKZ interfaceC1665400tKZLJIILIIL = C2MoveAnimHelper.LJIILIIL(activity);
        Aweme currentItem = null;
        if (interfaceC1665400tKZLJIILIIL != null) {
            currentItem = interfaceC1665400tKZLJIILIIL.getCurrentItem();
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || (strCurrentShowTab = topTabAbility.currentShowTab(true)) == null) {
            strCurrentShowTab = "";
        }
        C2MoveAnimHelper.LJIL(currentItem, "click_view_refresh", strCurrentShowTab, ((Ref.BooleanRef) aLambdaS571S0200000_46.l0).element);
        if (!C2PreviewTabIconStyleExp.LIZ()) {
            MFPreviewObserveComponent mFPreviewObserveComponent2 = (MFPreviewObserveComponent) aLambdaS571S0200000_46.l1;
            KProperty<Object>[] kPropertyArr2 = MFPreviewObserveComponent.T;
            mFPreviewObserveComponent2.LLILZLL(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        C1516505pw.LIZIZ(false);
        EventBusWrapper.post(new C1BLU(false));
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, (FragmentActivity) aLambdaS571S0200000_46.l0, C1BM8.LIZ, null, null, 0, false, new DuxToastTopLocation(0, C1BMF.LIZ), false, 188, null);
        Keva keva = C2207481BLb.LIZ;
        Keva keva2 = C1BM6.LIZ;
        C2207481BLb.LJ("click_hide", C1BM6.LIZLLL((C2LongClickFrameLayout) aLambdaS571S0200000_46.l1), true);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("to_status", "off");
        C2207391BKs.LIZ(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("enter_method", "homepage_hot_click_hide");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("square_interected_setting_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryPresenter$setViewStatus$1$5$1", "invoke", "()V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        TrackPlayable trackPlayable;
        Track track;
        IPlayable iPlayable = (IPlayable) aLambdaS571S0200000_46.l1;
        if (!(iPlayable instanceof TrackPlayable) || (trackPlayable = (TrackPlayable) iPlayable) == null || (track = trackPlayable.getTrack()) == null) {
            return null;
        }
        String strFetchCoverUrl = ((TrackPlayable) ((IPlayable) aLambdaS571S0200000_46.l1)).fetchCoverUrl(null, null);
        MainTitleTagStyle mainTitleTagStyle = (MainTitleTagStyle) aLambdaS571S0200000_46.l0;
        if (mainTitleTagStyle == null && (mainTitleTagStyle = (MainTitleTagStyle) C2192311AkM.LIZ(track, AFLambdaS344S0000000_46.get$arr$(379))) == null) {
            mainTitleTagStyle = MainTitleTagStyle.HIGH_QUALITY;
        }
        return new C2196351Aqs(strFetchCoverUrl, null, false, mainTitleTagStyle, null, 1532);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        TTVideoEngine tTVideoEngine = new TTVideoEngine((Context) aLambdaS571S0200000_46.l0, 0);
        final C2199101AvJ c2199101AvJ = (C2199101AvJ) aLambdaS571S0200000_46.l1;
        tTVideoEngine.setTag("TTAudioEngineWrapper");
        tTVideoEngine.setIntOption(BalanceExecutionNormalLow.ID, 1);
        tTVideoEngine.setIntOption(402, 1);
        tTVideoEngine.setIntOption(509, 1);
        tTVideoEngine.setIntOption(0, 300);
        tTVideoEngine.setIntOption(27, 1);
        tTVideoEngine.setIntOption(416, 0);
        tTVideoEngine.setIntOption(314, 1);
        tTVideoEngine.setIntOption(28, 6);
        tTVideoEngine.setIntOption(18, 1);
        tTVideoEngine.setIntOption(415, 1);
        tTVideoEngine.setIntOption(4, 2);
        tTVideoEngine.setVideoEngineInfoListener(new VideoEngineInfoListener() { // from class: X.1A8y
            @Override // com.ss.ttvideoengine.VideoEngineInfoListener
            public final void onVideoEngineInfos(VideoEngineInfos videoEngineInfos) {
                c2199101AvJ.a.onVideoEngineInfos(videoEngineInfos);
            }
        });
        tTVideoEngine.setVideoEngineCallback(c2199101AvJ);
        tTVideoEngine.setCacheControlEnabled(true);
        c2199101AvJ.c = true;
        return tTVideoEngine;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        String userAvatar;
        TransferOpenPanel transferOpenPanel = (TransferOpenPanel) aLambdaS571S0200000_46.l1;
        long jLJJLJ = ((TransferOpenResponse) aLambdaS571S0200000_46.l0).LJJLJ();
        transferOpenPanel.LJI().setBackgroundResource(R.drawable.__res_0x7f082889);
        transferOpenPanel.LJIILJJIL(R.string.__res_0x7f11486a, Long.valueOf(jLJJLJ));
        ((TextView) transferOpenPanel.LJJIJIIJI.getValue()).setText(C23435090c.LIZJ(R.string.__res_0x7f114c10));
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) transferOpenPanel.LJIJI.getValue();
        TransferDetailResponse transferDetailResponse = transferOpenPanel.LJJIFFI;
        Long lValueOf = null;
        if (transferDetailResponse != null) {
            userAvatar = transferDetailResponse.getUserAvatar();
        } else {
            userAvatar = null;
        }
        ImFrescoHelper.LIZIZ(simpleDraweeView, userAvatar, "TransferOpenPanel1");
        TextView textView = (TextView) transferOpenPanel.LJIJJ.getValue();
        String strLJIIIZ = transferOpenPanel.LJIIIZ(null);
        if (strLJIIIZ.length() == 0) {
            strLJIIIZ = C23435090c.LIZ(R.string.__res_0x7f1147d3);
        }
        textView.setText(strLJIIIZ);
        RelativeLayout relativeLayoutLJIIJJI = transferOpenPanel.LJIIJJI();
        Function1<String, Function1<View, Unit>> function1 = transferOpenPanel.LJJIII;
        TransferDetailResponse transferDetailResponse2 = transferOpenPanel.LJJIFFI;
        if (transferDetailResponse2 != null) {
            lValueOf = Long.valueOf(transferDetailResponse2.getCreateUid());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayoutLJIIJJI, new ACListenerS16S0200000_2(relativeLayoutLJIIJJI, function1.invoke(String.valueOf(lValueOf)), 594));
        transferOpenPanel.LJIIZILJ().setVisibility(0);
        transferOpenPanel.LJI().setVisibility(0);
        transferOpenPanel.LJIIJJI().setVisibility(0);
        ((ImageView) transferOpenPanel.LJJIJ.getValue()).setVisibility(8);
        transferOpenPanel.LJIIIIZZ().setVisibility(8);
        TransferDetailStatus transferDetailStatus = TransferDetailStatus.STATUS_OVERDUE;
        transferOpenPanel.LJJII = transferDetailStatus.getValue();
        int value = transferDetailStatus.getValue();
        TransferReceiveParams transferReceiveParams = transferOpenPanel.LJIIL().a;
        Intrinsics.checkNotNull(transferReceiveParams);
        C1AXP.LJIIIIZZ(value, transferReceiveParams);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        if (C11JD.LIZ()) {
            boolean zIsCurrentDarkMode = ((MFTopTabComponent) aLambdaS571S0200000_46.l1).isCurrentDarkMode(false);
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshTheme, getDarkModeOptimizeStrategy(), isDarkMode: ");
            sb.append(((C2209671BTm) ((MFTopTabComponent) aLambdaS571S0200000_46.l1).getViewModel()).b.getValue());
            sb.append(", currentDarkMode: ");
            sb.append(zIsCurrentDarkMode);
            c1btg.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
            if (!Intrinsics.areEqual(((C2209671BTm) ((MFTopTabComponent) aLambdaS571S0200000_46.l1).getViewModel()).b.getValue(), Boolean.valueOf(zIsCurrentDarkMode)) || Intrinsics.areEqual((Boolean) aLambdaS571S0200000_46.l0, Boolean.TRUE)) {
                ((C2209671BTm) ((MFTopTabComponent) aLambdaS571S0200000_46.l1).getViewModel()).b.setValue(Boolean.valueOf(zIsCurrentDarkMode));
            }
            ((MFTopTabComponent) aLambdaS571S0200000_46.l1).LLILZIL(zIsCurrentDarkMode);
        } else {
            ((C2209671BTm) ((MFTopTabComponent) aLambdaS571S0200000_46.l1).getViewModel()).b.setValue(Boolean.valueOf(((MFTopTabComponent) aLambdaS571S0200000_46.l1).isCurrentDarkMode(false)));
            C1BTG c1btg2 = C1BTG.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("refreshTheme, currentDarkMode: ");
            sb2.append(((C2209671BTm) ((MFTopTabComponent) aLambdaS571S0200000_46.l1).getViewModel()).b.getValue());
            c1btg2.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb2));
        }
        C1BVV c1bvv = ((MFTopTabComponent) aLambdaS571S0200000_46.l1).g;
        if (c1bvv != null) {
            c1bvv.LIZIZ.setAlpha(1.0f);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        RecyclerView recyclerView;
        int iIntValue;
        int iFindLastVisibleItemPosition;
        int iFindLastVisibleItemPosition2;
        LinearLayoutManager linearLayoutManager;
        LinearLayoutManager linearLayoutManager2;
        List<C2Model> list = ((C1701930uHU) C1B5B.LIZ(((MLVideoPublishActionComponent) aLambdaS571S0200000_46.l1).LJIIIIZZ())).LIZJ;
        C2Feed c2FeedLIZLLL = ((MLVideoPublishActionComponent) aLambdaS571S0200000_46.l1).LIZLLL();
        if (c2FeedLIZLLL != null) {
            recyclerView = c2FeedLIZLLL.getRecyclerView();
        } else {
            recyclerView = null;
        }
        int i = 0;
        if (((MLVideoPublishActionComponent) aLambdaS571S0200000_46.l1).c && recyclerView != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                int[] iArrFindFirstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions(null);
                Intrinsics.checkNotNullExpressionValue(iArrFindFirstVisibleItemPositions, "findFirstVisibleItemPositions(...)");
                Integer numMaxOrNull = ArraysKt___ArraysKt.maxOrNull(iArrFindFirstVisibleItemPositions);
                if (numMaxOrNull != null) {
                    iFindLastVisibleItemPosition = numMaxOrNull.intValue();
                } else {
                    iFindLastVisibleItemPosition = 0;
                }
                int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(null);
                Intrinsics.checkNotNullExpressionValue(iArrFindLastVisibleItemPositions, "findLastVisibleItemPositions(...)");
                Integer numMaxOrNull2 = ArraysKt___ArraysKt.maxOrNull(iArrFindLastVisibleItemPositions);
                if (numMaxOrNull2 != null) {
                    iFindLastVisibleItemPosition2 = numMaxOrNull2.intValue();
                } else {
                    iFindLastVisibleItemPosition2 = 0;
                }
            } else if (layoutManager instanceof GridLayoutManager) {
                LinearLayoutManager linearLayoutManager3 = (LinearLayoutManager) layoutManager;
                iFindLastVisibleItemPosition = linearLayoutManager3.findFirstVisibleItemPosition();
                iFindLastVisibleItemPosition2 = linearLayoutManager3.findLastVisibleItemPosition();
            } else {
                boolean z = layoutManager instanceof LinearLayoutManager;
                if (z && (linearLayoutManager2 = (LinearLayoutManager) layoutManager) != null) {
                    iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
                } else {
                    iFindLastVisibleItemPosition = 0;
                }
                if (z && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    iFindLastVisibleItemPosition2 = linearLayoutManager.findLastVisibleItemPosition();
                } else {
                    iFindLastVisibleItemPosition2 = 0;
                }
            }
            Pair pair = new Pair(Integer.valueOf(iFindLastVisibleItemPosition), Integer.valueOf(iFindLastVisibleItemPosition2));
            iIntValue = (((Number) pair.getFirst()).intValue() + ((Number) pair.getSecond()).intValue()) / 2;
        } else {
            Iterator<C2Model> it = list.iterator();
            iIntValue = 0;
            while (true) {
                if (it.hasNext()) {
                    if (it.next() instanceof MLChannelStaticCardModel) {
                        break;
                    }
                    iIntValue++;
                } else {
                    iIntValue = -1;
                    break;
                }
            }
        }
        C21331418Td.LIZIZ("publish insert index: " + iIntValue);
        ((MLVideoPublishActionComponent) aLambdaS571S0200000_46.l1).LJIIIIZZ().Ej0(new C1B5T(InsertType.PUBLISH_INSERT, CollectionsKt__CollectionsJVMKt.listOf(new MLChannelStaticCardModel((Aweme) aLambdaS571S0200000_46.l0, i, 14)), iIntValue), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS571S0200000_46 aLambdaS571S0200000_46) {
        final RecyclerView recyclerView;
        final int iIntValue;
        int iFindLastVisibleItemPosition;
        int iFindLastVisibleItemPosition2;
        LinearLayoutManager linearLayoutManager;
        LinearLayoutManager linearLayoutManager2;
        C1B63 c1b63 = ((PublishInsertComponent) aLambdaS571S0200000_46.l1).LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null) {
            recyclerView = c1b63.getRecyclerView();
        } else {
            recyclerView = null;
        }
        PublishInsertComponent publishInsertComponent = (PublishInsertComponent) aLambdaS571S0200000_46.l1;
        boolean z = true;
        if (publishInsertComponent.c && recyclerView != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                int[] iArrFindFirstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions(null);
                Intrinsics.checkNotNullExpressionValue(iArrFindFirstVisibleItemPositions, "findFirstVisibleItemPositions(...)");
                Integer numMaxOrNull = ArraysKt___ArraysKt.maxOrNull(iArrFindFirstVisibleItemPositions);
                if (numMaxOrNull != null) {
                    iFindLastVisibleItemPosition = numMaxOrNull.intValue();
                } else {
                    iFindLastVisibleItemPosition = 0;
                }
                int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(null);
                Intrinsics.checkNotNullExpressionValue(iArrFindLastVisibleItemPositions, "findLastVisibleItemPositions(...)");
                Integer numMaxOrNull2 = ArraysKt___ArraysKt.maxOrNull(iArrFindLastVisibleItemPositions);
                if (numMaxOrNull2 != null) {
                    iFindLastVisibleItemPosition2 = numMaxOrNull2.intValue();
                } else {
                    iFindLastVisibleItemPosition2 = 0;
                }
            } else if (layoutManager instanceof GridLayoutManager) {
                LinearLayoutManager linearLayoutManager3 = (LinearLayoutManager) layoutManager;
                iFindLastVisibleItemPosition = linearLayoutManager3.findFirstVisibleItemPosition();
                iFindLastVisibleItemPosition2 = linearLayoutManager3.findLastVisibleItemPosition();
            } else {
                boolean z2 = layoutManager instanceof LinearLayoutManager;
                if (z2 && (linearLayoutManager2 = (LinearLayoutManager) layoutManager) != null) {
                    iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
                } else {
                    iFindLastVisibleItemPosition = 0;
                }
                if (z2 && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    iFindLastVisibleItemPosition2 = linearLayoutManager.findLastVisibleItemPosition();
                } else {
                    iFindLastVisibleItemPosition2 = 0;
                }
            }
            Pair pair = new Pair(Integer.valueOf(iFindLastVisibleItemPosition), Integer.valueOf(iFindLastVisibleItemPosition2));
            iIntValue = (((Number) pair.getFirst()).intValue() + ((Number) pair.getSecond()).intValue()) / 2;
        } else {
            iIntValue = 0;
            for (Aweme aweme : publishInsertComponent.LJIILIIL().getDataContext()) {
                if (!C1688430tvi.LJ(aweme) && !C1688430tvi.LIZ(aweme) && !C1688430tvi.LIZLLL(aweme)) {
                    iIntValue++;
                }
            }
            return Unit.INSTANCE;
        }
        if (iIntValue >= 0 && iIntValue < ((PublishInsertComponent) aLambdaS571S0200000_46.l1).LJIILIIL().getDataContext().size()) {
            ((PublishInsertComponent) aLambdaS571S0200000_46.l1).LJIILIIL().getDataContext().add(iIntValue, (Aweme) aLambdaS571S0200000_46.l0);
            C1B63 c1b632 = ((PublishInsertComponent) aLambdaS571S0200000_46.l1).LJIILIIL().getViewContext().LIZ;
            if (c1b632 != null) {
                c1b632.LJ();
            }
            if (recyclerView != null) {
                final PublishInsertComponent publishInsertComponent2 = (PublishInsertComponent) aLambdaS571S0200000_46.l1;
                C1B9F c1b9f = new C1B9F(recyclerView);
                c1b9f.setAddDuration(MLVideoDynamicInsertConfig.LIZ().LIZ());
                c1b9f.setRemoveDuration(MLVideoDynamicInsertConfig.LIZ().LIZ());
                recyclerView.setItemAnimator(c1b9f);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("publish real insert index: ");
                sb.append(iIntValue);
                C21331418Td.LIZIZ(StringBuilderCache.release(sb));
                if (iIntValue == 0) {
                    TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.1059
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            recyclerView.scrollToPosition(0);
                        }
                    }, 50L);
                } else if (iIntValue > 2) {
                    publishInsertComponent2.getClass();
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iIntValue);
                    if (viewHolderFindViewHolderForAdapterPosition != null) {
                        int top = (viewHolderFindViewHolderForAdapterPosition.itemView.getTop() + (viewHolderFindViewHolderForAdapterPosition.itemView.getHeight() / 2)) - (recyclerView.getHeight() / 2);
                        if (top > 0) {
                            recyclerView.smoothScrollBy(0, top);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("need scroll:");
                        if (top <= 0) {
                            z = false;
                        }
                        sb2.append(z);
                        sb2.append(",to index::");
                        sb2.append(iIntValue);
                        sb2.append(",offset:");
                        sb2.append(top);
                        C21331418Td.LIZIZ(StringBuilderCache.release(sb2));
                    } else {
                        TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.1B5Z
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                PublishInsertComponent publishInsertComponent3 = publishInsertComponent2;
                                RecyclerView recyclerView2 = recyclerView;
                                int i = iIntValue;
                                publishInsertComponent3.getClass();
                                RecyclerView.LayoutManager layoutManager2 = recyclerView2.getLayoutManager();
                                if (layoutManager2 != null) {
                                    final Context context = recyclerView2.getContext();
                                    LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.1B5f
                                        @Override // androidx.recyclerview.widget.LinearSmoothScroller
                                        public final int calculateDtToFit(int i2, int i3, int i4, int i5, int i6) {
                                            return (i4 + ((i5 - i4) / 2)) - (i2 + ((i3 - i2) / 2));
                                        }
                                    };
                                    linearSmoothScroller.setTargetPosition(i);
                                    layoutManager2.startSmoothScroll(linearSmoothScroller);
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("need scroll to index when not visible,to index::");
                                sb3.append(iIntValue);
                                C21331418Td.LIZIZ(StringBuilderCache.release(sb3));
                            }
                        }, 100L);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(CutVideoRootScene cutVideoRootScene, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = cutVideoRootScene;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS571S0200000_46(Function2 function2, Function2<? super Boolean, ? super C2196101AqT, Unit> function22, CompletionBlock<InterfaceC2196611ArI> completionBlock) {
        super(0);
        this.$t = completionBlock;
        this.l1 = function2;
        this.l0 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(MFTopTabComponent mFTopTabComponent, Boolean bool, int i) {
        super(0);
        this.$t = i;
        this.l1 = mFTopTabComponent;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(SkeletonFullSpanCard skeletonFullSpanCard, C2Feed c2Feed, int i) {
        super(0);
        this.$t = i;
        this.l1 = skeletonFullSpanCard;
        this.l0 = c2Feed;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(SupportOldArcComponent supportOldArcComponent, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = supportOldArcComponent;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS571S0200000_46(Ref.IntRef intRef, Ref.IntRef intRef2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = intRef;
        this.l0 = intRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(BaseOpenPanel baseOpenPanel, RedPacketOpenResponse redPacketOpenResponse, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseOpenPanel;
        this.l0 = redPacketOpenResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS571S0200000_46(C1B52 c1b52, C1B5U c1b5u, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1b52;
        this.l0 = c1b5u;
    }
}
