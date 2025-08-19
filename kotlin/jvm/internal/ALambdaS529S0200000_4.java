package kotlin.jvm.internal;

import X.AnonymousClass1618;
import X.C03B7;
import X.C094Z;
import X.C098F;
import X.C098R;
import X.C09CE;
import X.C09CR;
import X.C09H7;
import X.C09H8;
import X.C09HI;
import X.C09HQ;
import X.C09L0;
import X.C09L4;
import X.C0W3D;
import X.C0XNL;
import X.C1025120cfr;
import X.C1067570dmK;
import X.C1077180e1p;
import X.C10CN;
import X.C1300520jq3;
import X.C1366190lXy;
import X.C1679640thX;
import X.C1689230tx0;
import X.C1692800u2l;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1695730u7U;
import X.C1717290ugG;
import X.C1751630vZe;
import X.C1971007h3;
import X.C1981707im;
import X.C1DOR;
import X.C2079007yT;
import X.C21348218Zp;
import X.C2139408Jp;
import X.C21620319cc;
import X.C2173708Wu;
import X.C2173908Ww;
import X.C2195508cA;
import X.C2210608eb;
import X.C2292108rk;
import X.C2311308uq;
import X.C2313908vG;
import X.C2337208z1;
import X.C2340401Gcd;
import X.C2340411Gce;
import X.C23529093s;
import X.C2378909Ds;
import X.C2383509Fm;
import X.C2388309Hi;
import X.C2391109Ik;
import X.C2392609Iz;
import X.C2396909Kq;
import X.C2397409Kv;
import X.C2397509Kw;
import X.C294120BXz;
import X.C294330BYu;
import X.C841060WsH;
import X.C842650Wuq;
import X.InterfaceC1056080dTn;
import X.InterfaceC1507250pDU;
import X.InterfaceC1512505pI;
import X.InterfaceC1659530tB6;
import X.InterfaceC1971107h4;
import X.InterfaceC2383809Fp;
import X.InterfaceC2396409Kl;
import X.ViewOnClickListenerC1231404l3;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS6S0300000_4;
import Y.AComparatorS56S0000000_2;
import Y.AConsumerS92S0100000_4;
import Y.ADListenerS698S0100000_4;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewGroupKt;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.tabkit.mixframe.MixFrameViewModel;
import com.bytedance.android.shopping.store.tabkit.mixframe.presenter.ECTabKitMixFrameStatusPresenter;
import com.bytedance.android.xr.business.newlivecore.XrOutputOperator;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.view.DrawableCenterTextView;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.GesturePresenter;
import com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.view.VideoGestureLayout;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.goodsshelves.topbar.view.LiveLocalLifeTopBarFunctionView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.huawei.hms.kit.awareness.donate.message.Message;
import com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.album.als.search.AlbumSearchEntranceComponent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.TouchDelegateFrameLayout;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.enterprise.downloadlist.CertificateTaskViewModel;
import com.ss.android.ugc.aweme.enterprise.downloadlist.DownloadingListAdapter;
import com.ss.android.ugc.aweme.enterprise.downloadlist.model.CertificateTaskStruct;
import com.ss.android.ugc.aweme.exp.LVTheaterLargeFontAdaptationExp;
import com.ss.android.ugc.aweme.exp.LVTheaterLargeFontTitleAdaptationExp;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LLMRecommendFontAdaptExp;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cocreate.modules.FeedCocreatorsNewStyleBasePresenter;
import com.ss.android.ugc.aweme.feed.cocreate.modules.FeedCocreatorsNewStyleThreePresenter;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanJXPrivilegePresenterNew;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanPrivilegePresenterNew;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.newarch.guide.LayerMaskGuideToHomepageComponent;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.MaskBackgroundPresenter;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidEntranceBtnPresenter;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidLVideoRootPresenter;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.VideoPayInfoPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.digg.DoubleClickResult;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.ab.FeedComponentContentPrepareDelayAB;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.CommonSearchLongBarView;
import com.ss.android.ugc.aweme.feed.plato.core.FeedComponentsRoot;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedRecommendFeedbackCardPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.QuestionnaireCardPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.following.qa.ask.QuestionAskDialog;
import com.ss.android.ugc.aweme.fund.redpacket.spring.widget.AudioRecordLayout;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSearchHotspotCommentViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt$asFlow$1$2$1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.UploadReadSendStatusUI;
import com.ss.android.ugc.aweme.im.sdk.widget.CircleProgressView;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OEpisodePanelPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar.LandscapeBottomBarModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.physical.LandscapeBrightnessIconPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.right.LandscapeVolumeIconPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapePanelPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.EntTheaterBlockStruct;
import com.ss.android.ugc.aweme.lvideo.ab.TheaterLynxCardSyncOpt;
import com.ss.android.ugc.aweme.lvideo.ab.TheaterRecommendLayoutStyleExperiment;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LVCardSpanType;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter.TheaterDynamicPageListLoadPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter.TheaterDynamicPageListLoadPresenter$listAdapter$2$1;
import com.ss.android.ugc.aweme.lvideo.theater.model.LynxInfo;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.RecommendAnnieXCardBlockV2;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.RecommendHunterCardBlockV2;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.TopPlaceHolderBlock;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history.HistoryBlockV2;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.RecommendVideoPresenterV2;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.RecommendVideoVHV2;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.BaseLVRecommendModule;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.bottom.BottomVideoInfoPanelModule;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.bottom_control.BottomPlayerControlModule;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.center.CenterPlayerModule;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.top_control.TopPlayerControlModule;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntFeedItemType;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntTheaterResp;
import com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterPageListLoadPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterPageListLoadPresenter$listAdapter$2$1;
import com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM;
import com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.submodule.InfoPanelModuleKt;
import com.ss.android.ugc.aweme.mobile.v3.ui.EditGenderAndAgeAfterLoginFragment;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.modules.physical.OPhysicalArea;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.payment.repurchase.RePurchaseVM;
import com.ss.android.ugc.aweme.payment.repurchase.model.ContentPayCouponApplyResponse;
import com.ss.android.ugc.aweme.poi.model.PoiAwemeTagRateCardStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateGradeStruct;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.components.filter.FilterBoard;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.social.at.ui.CommentAtSearchLoadingView;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.viewholder.TeenRecommendAuthorHolder;
import com.ss.android.ugc.aweme.teen.search.general.ui.widget.TeenSearchAuthorItemView;
import com.ss.android.ugc.aweme.tools.infini.livephoto.utils.InfiniEditLiveUtilsKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.exview.ImImageView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS279S0300000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class ALambdaS529S0200000_4 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(C2079007yT c2079007yT, C03B7 c03b7, int i) {
        super(0);
        this.$t = i;
        this.l1 = c2079007yT;
        this.l0 = c03b7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(C2292108rk c2292108rk, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = c2292108rk;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(C098F c098f, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = c098f;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(C098R c098r, User user, int i) {
        super(0);
        this.$t = i;
        this.l1 = c098r;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(C294120BXz c294120BXz, ILinkPlayerInfoBridge iLinkPlayerInfoBridge, int i) {
        super(0);
        this.$t = i;
        this.l1 = c294120BXz;
        this.l0 = iLinkPlayerInfoBridge;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(C294330BYu c294330BYu, ILinkPlayerInfoBridge iLinkPlayerInfoBridge, int i) {
        super(0);
        this.$t = i;
        this.l1 = c294330BYu;
        this.l0 = iLinkPlayerInfoBridge;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(C841060WsH c841060WsH, QuestionAskDialog questionAskDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = c841060WsH;
        this.l1 = questionAskDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(C842650Wuq c842650Wuq, GesturePresenter gesturePresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = c842650Wuq;
        this.l1 = gesturePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(C1067570dmK c1067570dmK, Comment comment, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1067570dmK;
        this.l0 = comment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(C1717290ugG c1717290ugG, UploadReadSendStatusUI uploadReadSendStatusUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1717290ugG;
        this.l1 = uploadReadSendStatusUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(C1DOR c1dor, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1dor;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(Context context, LiveLocalLifeTopBarFunctionView liveLocalLifeTopBarFunctionView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = liveLocalLifeTopBarFunctionView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(Context context, NormalAdButton normalAdButton, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = normalAdButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(Context context, com.ss.android.ugc.aweme.live.goodsshelves.topbar.view.LiveLocalLifeTopBarFunctionView liveLocalLifeTopBarFunctionView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = liveLocalLifeTopBarFunctionView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(Context context, FilterBoard filterBoard, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = filterBoard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(Context context, CommentAtSearchLoadingView commentAtSearchLoadingView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = commentAtSearchLoadingView;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS529S0200000_4(android.view.View r3, android.view.View r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            int r5 = 8 - r5
            if (r5 == 0) goto L10
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 0
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 0
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS529S0200000_4.<init>(android.view.View, android.view.View, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(View view, VideoItemParams videoItemParams, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = videoItemParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS529S0200000_4(View view, View view2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = view;
        this.l0 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(ImageView imageView, ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        super(0);
        this.$t = i;
        this.l0 = imageView;
        this.l1 = marginLayoutParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(ConstraintLayout constraintLayout, FeedSearchBaseBarPresenter feedSearchBaseBarPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = constraintLayout;
        this.l1 = feedSearchBaseBarPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(Fragment fragment, TheaterDynamicPageListLoadPresenter theaterDynamicPageListLoadPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragment;
        this.l1 = theaterDynamicPageListLoadPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(Fragment fragment, TheaterPageListLoadPresenter theaterPageListLoadPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragment;
        this.l1 = theaterPageListLoadPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(FragmentActivity fragmentActivity, AlbumSearchEntranceComponent albumSearchEntranceComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = albumSearchEntranceComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS529S0200000_4(FragmentActivity fragmentActivity, FragmentActivity fragmentActivity2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l0 = fragmentActivity;
        this.l1 = fragmentActivity2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS529S0200000_4(LiveData liveData, LiveData<T> liveData2, Observer<T> observer) {
        super(0);
        this.$t = observer;
        this.l1 = liveData;
        this.l0 = liveData2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(LottieAnimationView lottieAnimationView, InterfaceC1971107h4 interfaceC1971107h4, int i) {
        super(0);
        this.$t = i;
        this.l0 = lottieAnimationView;
        this.l1 = interfaceC1971107h4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(ECTabKitMixFrameStatusPresenter eCTabKitMixFrameStatusPresenter, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCTabKitMixFrameStatusPresenter;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(XrOutputOperator xrOutputOperator, LifecycleObserver lifecycleObserver, int i) {
        super(0);
        this.$t = i;
        this.l1 = xrOutputOperator;
        this.l0 = lifecycleObserver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS529S0200000_4(NextLiveData nextLiveData, NextLiveData<C1300520jq3> nextLiveData2, Observer<C1300520jq3> observer) {
        super(0);
        this.$t = observer;
        this.l1 = nextLiveData;
        this.l0 = nextLiveData2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS529S0200000_4(MomentSyncPresenter momentSyncPresenter, MomentSyncPresenter momentSyncPresenter2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = momentSyncPresenter;
        this.l0 = momentSyncPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(TouchDelegateFrameLayout touchDelegateFrameLayout, MotionEvent motionEvent, int i) {
        super(0);
        this.$t = i;
        this.l1 = touchDelegateFrameLayout;
        this.l0 = motionEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(DownloadingListAdapter downloadingListAdapter, CertificateTaskStruct certificateTaskStruct, int i) {
        super(0);
        this.$t = i;
        this.l1 = downloadingListAdapter;
        this.l0 = certificateTaskStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(CertificateTaskStruct certificateTaskStruct, CertificateTaskViewModel certificateTaskViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = certificateTaskStruct;
        this.l1 = certificateTaskViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(FeedCocreatorsNewStyleThreePresenter feedCocreatorsNewStyleThreePresenter, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedCocreatorsNewStyleThreePresenter;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(DanJXPrivilegePresenterNew danJXPrivilegePresenterNew, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = danJXPrivilegePresenterNew;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(DanPrivilegePresenterNew danPrivilegePresenterNew, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = danPrivilegePresenterNew;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(LayerMaskGuideToHomepageComponent layerMaskGuideToHomepageComponent, InterfaceC1659530tB6 interfaceC1659530tB6, int i) {
        super(0);
        this.$t = i;
        this.l1 = layerMaskGuideToHomepageComponent;
        this.l0 = interfaceC1659530tB6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(MaskBackgroundPresenter maskBackgroundPresenter, VideoItemParams videoItemParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = maskBackgroundPresenter;
        this.l0 = videoItemParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(Aweme aweme, FeedCocreatorsNewStyleThreePresenter feedCocreatorsNewStyleThreePresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = feedCocreatorsNewStyleThreePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(VideoItemParams videoItemParams, C2378909Ds c2378909Ds, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoItemParams;
        this.l1 = c2378909Ds;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(VideoItemParams videoItemParams, PaidEntranceBtnPresenter paidEntranceBtnPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoItemParams;
        this.l1 = paidEntranceBtnPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(VideoItemParams videoItemParams, VideoPayInfoPresenter videoPayInfoPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoItemParams;
        this.l1 = videoPayInfoPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(CommonSearchLongBarView commonSearchLongBarView, C2139408Jp c2139408Jp, int i) {
        super(0);
        this.$t = i;
        this.l1 = commonSearchLongBarView;
        this.l0 = c2139408Jp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS529S0200000_4(FeedRecommendFeedbackCardPresenter feedRecommendFeedbackCardPresenter, FeedRecommendFeedbackCardPresenter feedRecommendFeedbackCardPresenter2, List<String> list) {
        super(0);
        this.$t = list;
        this.l1 = feedRecommendFeedbackCardPresenter;
        this.l0 = feedRecommendFeedbackCardPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(FeedSearchBaseBarPresenter feedSearchBaseBarPresenter, AsyncQuery asyncQuery, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedSearchBaseBarPresenter;
        this.l0 = asyncQuery;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(QuestionnaireCardPresenter questionnaireCardPresenter, C1679640thX c1679640thX, int i) {
        super(0);
        this.$t = i;
        this.l1 = questionnaireCardPresenter;
        this.l0 = c1679640thX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(SearchBarModel searchBarModel, ImageView imageView, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchBarModel;
        this.l1 = imageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(AudioRecordLayout audioRecordLayout, C1751630vZe c1751630vZe, int i) {
        super(0);
        this.$t = i;
        this.l1 = audioRecordLayout;
        this.l0 = c1751630vZe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(HotSearchHotspotCommentViewHolder hotSearchHotspotCommentViewHolder, Comment comment, int i) {
        super(0);
        this.$t = i;
        this.l1 = hotSearchHotspotCommentViewHolder;
        this.l0 = comment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(OEpisodePanelPresenter oEpisodePanelPresenter, EpisodeInfoStructNew episodeInfoStructNew, int i) {
        super(0);
        this.$t = i;
        this.l1 = oEpisodePanelPresenter;
        this.l0 = episodeInfoStructNew;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(LandscapeBrightnessIconPresenter landscapeBrightnessIconPresenter, QModel qModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = landscapeBrightnessIconPresenter;
        this.l0 = qModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(LandscapeVolumeIconPresenter landscapeVolumeIconPresenter, QModel qModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = landscapeVolumeIconPresenter;
        this.l0 = qModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(LandscapePanelPresenter landscapePanelPresenter, LandscapeFeedItem landscapeFeedItem, int i) {
        super(0);
        this.$t = i;
        this.l1 = landscapePanelPresenter;
        this.l0 = landscapeFeedItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(RecommendVideoVH recommendVideoVH, AlbumInfoStruct albumInfoStruct, int i) {
        super(0);
        this.$t = i;
        this.l1 = recommendVideoVH;
        this.l0 = albumInfoStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(EditGenderAndAgeAfterLoginFragment editGenderAndAgeAfterLoginFragment, Ref.BooleanRef booleanRef, int i) {
        super(0);
        this.$t = i;
        this.l1 = editGenderAndAgeAfterLoginFragment;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(RePurchaseVM rePurchaseVM, ContentPayCouponApplyResponse contentPayCouponApplyResponse, int i) {
        super(0);
        this.$t = i;
        this.l1 = rePurchaseVM;
        this.l0 = contentPayCouponApplyResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS529S0200000_4(SharePackage sharePackage, SharePackage sharePackage2, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l1 = sharePackage;
        this.l0 = sharePackage2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(TeenRecommendAuthorHolder teenRecommendAuthorHolder, User user, int i) {
        super(0);
        this.$t = i;
        this.l1 = teenRecommendAuthorHolder;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(TeenSearchAuthorItemView teenSearchAuthorItemView, User user, int i) {
        super(0);
        this.$t = i;
        this.l1 = teenSearchAuthorItemView;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(Exception exc, Message message, int i) {
        super(0);
        this.$t = i;
        this.l0 = exc;
        this.l1 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS529S0200000_4(Pair pair, Pair<Boolean, String> pair2, IDraftSaveCallback iDraftSaveCallback) {
        super(0);
        this.$t = iDraftSaveCallback;
        this.l1 = pair;
        this.l0 = pair2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS529S0200000_4(kotlin.jvm.functions.Function0 r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4, kotlin.jvm.functions.Function0<java.lang.Boolean> r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 2: goto Lf;
                case 3: goto Lf;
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
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS529S0200000_4.<init>(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS529S0200000_4(kotlin.jvm.functions.Function1 r3, kotlin.jvm.functions.Function1<? super android.view.View, kotlin.Unit> r4, android.view.View r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 0: goto Lf;
                case 1: goto Lf;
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
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS529S0200000_4.<init>(kotlin.jvm.functions.Function1, android.view.View, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS529S0200000_4(Function1 function1, Function1<? super Effect, Unit> function12, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = function1;
        this.l0 = function12;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS529S0200000_4(kotlin.jvm.functions.Function1 r3, kotlin.jvm.functions.Function1<? super com.ss.android.ugc.aweme.draft.model.AwemeDraft, kotlin.Unit> r4, kotlin.jvm.internal.Ref.ObjectRef<com.ss.android.ugc.aweme.draft.model.AwemeDraft> r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 97: goto Lf;
                case 102: goto Lf;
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
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS529S0200000_4.<init>(kotlin.jvm.functions.Function1, kotlin.jvm.internal.Ref$ObjectRef, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(Ref.BooleanRef booleanRef, EditGenderAndAgeAfterLoginFragment editGenderAndAgeAfterLoginFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = booleanRef;
        this.l1 = editGenderAndAgeAfterLoginFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(Ref.IntRef intRef, Ref.IntRef intRef2, int i) {
        super(0);
        this.$t = i;
        this.l1 = intRef;
        this.l0 = intRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS529S0200000_4(Ref.ObjectRef objectRef, Ref.ObjectRef<BluetoothProfile> objectRef2, BluetoothAdapter bluetoothAdapter) {
        super(0);
        this.$t = bluetoothAdapter;
        this.l1 = objectRef;
        this.l0 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS529S0200000_4(Ref.ObjectRef objectRef, Ref.ObjectRef<C2337208z1> objectRef2, LandscapeBottomBarModule landscapeBottomBarModule) {
        super(0);
        this.$t = landscapeBottomBarModule;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((Function1) aLambdaS529S0200000_4.l1).invoke((View) aLambdaS529S0200000_4.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((Function1) aLambdaS529S0200000_4.l1).invoke((View) aLambdaS529S0200000_4.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((TeenSearchAuthorItemView) aLambdaS529S0200000_4.l1).H1((User) aLambdaS529S0200000_4.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((Function1) aLambdaS529S0200000_4.l1).invoke(((Ref.ObjectRef) aLambdaS529S0200000_4.l0).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        InfiniEditLiveUtilsKt.LIZLLL((Function0) aLambdaS529S0200000_4.l0, (Function1) aLambdaS529S0200000_4.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((Function1) aLambdaS529S0200000_4.l0).invoke((View) aLambdaS529S0200000_4.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((Function1) aLambdaS529S0200000_4.l0).invoke(((Ref.ObjectRef) aLambdaS529S0200000_4.l1).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((NextLiveData) aLambdaS529S0200000_4.l1).removeObserver((Observer) aLambdaS529S0200000_4.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((Function1) aLambdaS529S0200000_4.l0).invoke((View) aLambdaS529S0200000_4.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((Function1) aLambdaS529S0200000_4.l0).invoke((View) aLambdaS529S0200000_4.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((ImageView) aLambdaS529S0200000_4.l0, (ViewGroup.MarginLayoutParams) aLambdaS529S0200000_4.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((FeedCocreatorsNewStyleBasePresenter) aLambdaS529S0200000_4.l1).LJJJJZ((List) aLambdaS529S0200000_4.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((DanJXPrivilegePresenterNew) aLambdaS529S0200000_4.l1).U((Aweme) aLambdaS529S0200000_4.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((DanPrivilegePresenterNew) aLambdaS529S0200000_4.l1).U((Aweme) aLambdaS529S0200000_4.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((CommonSearchLongBarView) aLambdaS529S0200000_4.l1).LJIIL((C2139408Jp) aLambdaS529S0200000_4.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((CommonSearchLongBarView) aLambdaS529S0200000_4.l1).LJIIL((C2139408Jp) aLambdaS529S0200000_4.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((CommonSearchLongBarView) aLambdaS529S0200000_4.l1).LJIIL((C2139408Jp) aLambdaS529S0200000_4.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((CommonSearchLongBarView) aLambdaS529S0200000_4.l1).LJIIL((C2139408Jp) aLambdaS529S0200000_4.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((C294330BYu) aLambdaS529S0200000_4.l1).c.invoke((ILinkPlayerInfoBridge) aLambdaS529S0200000_4.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((AudioRecordLayout) aLambdaS529S0200000_4.l1).LIZIZ.LIZLLL((C1751630vZe) aLambdaS529S0200000_4.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((C294120BXz) aLambdaS529S0200000_4.l1).c.invoke((ILinkPlayerInfoBridge) aLambdaS529S0200000_4.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((Function1) aLambdaS529S0200000_4.l0).invoke((View) aLambdaS529S0200000_4.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((LandscapeActivityVM) aLambdaS529S0200000_4.l1).dl1((LandscapeFeedItem) aLambdaS529S0200000_4.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((LandscapeActivityVM) aLambdaS529S0200000_4.l1).el1((LandscapeFeedItem) aLambdaS529S0200000_4.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((Function1) aLambdaS529S0200000_4.l0).invoke((View) aLambdaS529S0200000_4.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((Function1) aLambdaS529S0200000_4.l1).invoke(((Ref.ObjectRef) aLambdaS529S0200000_4.l0).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((TeenRecommendAuthorHolder) aLambdaS529S0200000_4.l1).l2((User) aLambdaS529S0200000_4.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS529S0200000_4.l0;
        CreativeStyleToastFactory.LIZJ(fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f1186e3));
        ((Function0) aLambdaS529S0200000_4.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        final View view = (View) aLambdaS529S0200000_4.l1;
        final Function0 function0 = (Function0) aLambdaS529S0200000_4.l0;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.07kz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (view.isAttachedToWindow()) {
                    function0.invoke();
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        return Boolean.valueOf(super/*android.widget.FrameLayout*/.dispatchTouchEvent((MotionEvent) aLambdaS529S0200000_4.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        return Boolean.valueOf(super/*android.widget.FrameLayout*/.onInterceptTouchEvent((MotionEvent) aLambdaS529S0200000_4.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        FeedCocreatorsNewStyleThreePresenter feedCocreatorsNewStyleThreePresenter = (FeedCocreatorsNewStyleThreePresenter) aLambdaS529S0200000_4.l1;
        feedCocreatorsNewStyleThreePresenter.LJJJJZ(feedCocreatorsNewStyleThreePresenter.LJJJJLI((Aweme) aLambdaS529S0200000_4.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        FeedCocreatorsNewStyleThreePresenter feedCocreatorsNewStyleThreePresenter = (FeedCocreatorsNewStyleThreePresenter) aLambdaS529S0200000_4.l1;
        feedCocreatorsNewStyleThreePresenter.LJJJJZ(feedCocreatorsNewStyleThreePresenter.LJJJJLI((Aweme) aLambdaS529S0200000_4.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        FeedCocreatorsNewStyleThreePresenter feedCocreatorsNewStyleThreePresenter = (FeedCocreatorsNewStyleThreePresenter) aLambdaS529S0200000_4.l1;
        feedCocreatorsNewStyleThreePresenter.LJJJJZ(feedCocreatorsNewStyleThreePresenter.LJJJJLI((Aweme) aLambdaS529S0200000_4.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        FeedCocreatorsNewStyleThreePresenter feedCocreatorsNewStyleThreePresenter = (FeedCocreatorsNewStyleThreePresenter) aLambdaS529S0200000_4.l1;
        feedCocreatorsNewStyleThreePresenter.LJJJJZ(feedCocreatorsNewStyleThreePresenter.LJJJJLI((Aweme) aLambdaS529S0200000_4.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((LottieAnimationView) aLambdaS529S0200000_4.l0).playAnimation();
        C1971007h3.LIZ((InterfaceC1971107h4) aLambdaS529S0200000_4.l1, DoubleClickResult.Success);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        CommonSearchLongBarView commonSearchLongBarView = (CommonSearchLongBarView) aLambdaS529S0200000_4.l1;
        commonSearchLongBarView.e = null;
        commonSearchLongBarView.LJIIJJI((C2139408Jp) aLambdaS529S0200000_4.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        CommonSearchLongBarView commonSearchLongBarView = (CommonSearchLongBarView) aLambdaS529S0200000_4.l1;
        commonSearchLongBarView.e = null;
        commonSearchLongBarView.LJIIJJI((C2139408Jp) aLambdaS529S0200000_4.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        CommonSearchLongBarView commonSearchLongBarView = (CommonSearchLongBarView) aLambdaS529S0200000_4.l1;
        commonSearchLongBarView.e = null;
        commonSearchLongBarView.LJIIJJI((C2139408Jp) aLambdaS529S0200000_4.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.096S] */
    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        final FeedComponentsRoot feedComponentsRoot = (FeedComponentsRoot) aLambdaS529S0200000_4.l1;
        final InterfaceC1659530tB6 interfaceC1659530tB6 = (InterfaceC1659530tB6) aLambdaS529S0200000_4.l0;
        final ?? r2 = new Runnable() { // from class: X.096S
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IFeedViewHolder currentViewHolderP;
                FeedComponentsRoot feedComponentsRoot2 = feedComponentsRoot;
                if (!feedComponentsRoot2.o) {
                    if (feedComponentsRoot2.n.getValue() == null || (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) == null || currentViewHolderP.getFeedPlayerView() == null) {
                        FeedComponentsRoot feedComponentsRoot3 = feedComponentsRoot;
                        feedComponentsRoot3.o = true;
                        feedComponentsRoot3.onContentPrepared();
                    }
                }
            }
        };
        return new Runnable(r2) { // from class: X.096T
            public CallbackRunnable _d_p;
            public final Runnable a;

            @Override // java.lang.Runnable
            public final void run() {
                ThreadUtils.LIZJ(((Number) FeedComponentContentPrepareDelayAB.LIZ.getValue()).longValue(), this.a);
            }

            {
                Intrinsics.checkNotNullParameter(r2, "originRunnable");
                this.a = r2;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((C841060WsH) aLambdaS529S0200000_4.l0).LIZ();
        ((QuestionAskDialog) aLambdaS529S0200000_4.l1).dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) aLambdaS529S0200000_4.l1, R.layout.__res_0x7f0d1305, (ViewGroup) aLambdaS529S0200000_4.l0, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((AudioRecordLayout) aLambdaS529S0200000_4.l1).LJII().setVisibility(0);
        ((Function0) aLambdaS529S0200000_4.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((HotSearchHotspotCommentViewHolder) aLambdaS529S0200000_4.l1).o2((Comment) aLambdaS529S0200000_4.l0);
        ((HotSearchHotspotCommentViewHolder) aLambdaS529S0200000_4.l1).m2("tap_comment", null);
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((C1067570dmK) aLambdaS529S0200000_4.l1).h2((Comment) aLambdaS529S0200000_4.l0);
        ((C1067570dmK) aLambdaS529S0200000_4.l1).i2("tap_comment", null);
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().getImmediate(), null, new ExtensionsKt$asFlow$1$2$1((LiveData) aLambdaS529S0200000_4.l1, (Observer) aLambdaS529S0200000_4.l0, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((LandscapePanelPresenter) aLambdaS529S0200000_4.l1).V().dl1((LandscapeFeedItem) aLambdaS529S0200000_4.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ((LandscapePanelPresenter) aLambdaS529S0200000_4.l1).V().el1((LandscapeFeedItem) aLambdaS529S0200000_4.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        RecommendVideoVH recommendVideoVH = (RecommendVideoVH) aLambdaS529S0200000_4.l1;
        AlbumInfoStruct albumInfoStruct = (AlbumInfoStruct) aLambdaS529S0200000_4.l0;
        Aweme aweme = recommendVideoVH.k;
        Intrinsics.checkNotNull(aweme);
        InfoPanelModuleKt.LIZLLL(recommendVideoVH, false, albumInfoStruct, aweme, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        RecommendVideoVH recommendVideoVH = (RecommendVideoVH) aLambdaS529S0200000_4.l1;
        AlbumInfoStruct albumInfoStruct = (AlbumInfoStruct) aLambdaS529S0200000_4.l0;
        Aweme aweme = recommendVideoVH.k;
        Intrinsics.checkNotNull(aweme);
        InfoPanelModuleKt.LIZLLL(recommendVideoVH, false, albumInfoStruct, aweme, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        return (MixFrameViewModel) ((ECTabKitMixFrameStatusPresenter) aLambdaS529S0200000_4.l1).getQContext().vmOfFragment(MixFrameViewModel.class, (Fragment) aLambdaS529S0200000_4.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) aLambdaS529S0200000_4.l1, R.layout.__res_0x7f0d0ba8, (ViewGroup) aLambdaS529S0200000_4.l0, false);
    }

    public static final Object invoke$94(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        return ((Map) aLambdaS529S0200000_4.l1).put("logPb", GsonUtil.fromJson(GsonUtil.toJson((LogPbBean) aLambdaS529S0200000_4.l0), Map.class));
    }

    public static final Object invoke$95(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        return ((Map) aLambdaS529S0200000_4.l1).put("logPb", GsonUtil.fromJson(GsonUtil.toJson((LogPbBean) aLambdaS529S0200000_4.l0), Map.class));
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        int i;
        Context context = (Context) aLambdaS529S0200000_4.l0;
        CommentAtSearchLoadingView commentAtSearchLoadingView = (CommentAtSearchLoadingView) aLambdaS529S0200000_4.l1;
        if (commentAtSearchLoadingView.a) {
            i = R.layout.__res_0x7f0d04c2;
        } else {
            i = R.layout.__res_0x7f0d04c1;
        }
        return View.inflate(context, i, commentAtSearchLoadingView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        XrOutputOperator xrOutputOperator = (XrOutputOperator) aLambdaS529S0200000_4.l1;
        LifecycleObserver lifecycleObserver = (LifecycleObserver) aLambdaS529S0200000_4.l0;
        xrOutputOperator.getClass();
        ProcessLifecycleOwner.Companion.get().getLifecycle().removeObserver(lifecycleObserver);
        XrRtcLogger.LIZ.LJI("XrOutputOperator", "getBluetoothHeadset removeResumeObserver");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        if (((Boolean) ((Pair) aLambdaS529S0200000_4.l1).getFirst()).booleanValue()) {
            IDraftSaveCallback iDraftSaveCallback = (IDraftSaveCallback) aLambdaS529S0200000_4.l0;
            if (iDraftSaveCallback != null) {
                iDraftSaveCallback.onDraftSaveSuccess();
            }
        } else {
            IDraftSaveCallback iDraftSaveCallback2 = (IDraftSaveCallback) aLambdaS529S0200000_4.l0;
            if (iDraftSaveCallback2 != null) {
                iDraftSaveCallback2.onDraftSaveFailed((String) ((Pair) aLambdaS529S0200000_4.l1).getSecond());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendMessage failure:");
        sb.append((Exception) aLambdaS529S0200000_4.l0);
        sb.append('/');
        sb.append(GsonUtil.toJson((Message) aLambdaS529S0200000_4.l1));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        BluetoothProfile bluetoothProfile = (BluetoothProfile) ((Ref.ObjectRef) aLambdaS529S0200000_4.l1).element;
        if (bluetoothProfile != null) {
            ((BluetoothAdapter) aLambdaS529S0200000_4.l0).closeProfileProxy(1, bluetoothProfile);
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBluetoothHeadset closeProfileProxy ");
        sb.append(((Ref.ObjectRef) aLambdaS529S0200000_4.l1).element);
        xrRtcLogger.LJI("XrOutputOperator", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        Object objCreateFailure;
        try {
            objCreateFailure = (VideoGestureLayout) ((GesturePresenter) aLambdaS529S0200000_4.l1).getQuery().find(R.id.tkw).view();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.cou6.vi.ges.GesturePresenter$buildGestureListener$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (View) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        InterfaceC1507250pDU interfaceC1507250pDULJJJJI = HostServiceUtilsKt.LJJJJI();
        Context context = (Context) aLambdaS529S0200000_4.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://chatting/message?uid=");
        sb.append(((LiveLocalLifeTopBarFunctionView) aLambdaS529S0200000_4.l1).f);
        interfaceC1507250pDULJJJJI.openSchema(context, StringBuilderCache.release(sb));
        ((LiveLocalLifeTopBarFunctionView) aLambdaS529S0200000_4.l1).getClass();
        C2340411Gce.LIZ("live_life_consultation_click", null, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        C21348218Zp c21348218Zp = new C21348218Zp((Context) aLambdaS529S0200000_4.l0);
        ((NormalAdButton) aLambdaS529S0200000_4.l1).setStatusImageLoader(c21348218Zp);
        ImageView imageViewLIZ = c21348218Zp.LIZ(ImageView.ScaleType.CENTER_CROP);
        imageViewLIZ.setId(R.id.ysq);
        SceneContextHookUtil.setViewInvokePoint(imageViewLIZ, "com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton$statusIcon$2.invoke()");
        imageViewLIZ.setVisibility(8);
        return imageViewLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        DialogFragment dialogFragment;
        Dialog dialog;
        Fragment fragmentFindFragmentByTag = ((FragmentActivity) aLambdaS529S0200000_4.l0).getSupportFragmentManager().findFragmentByTag("AlbumAuthorityFragment");
        if ((fragmentFindFragmentByTag instanceof DialogFragment) && (dialogFragment = (DialogFragment) fragmentFindFragmentByTag) != null && (dialog = dialogFragment.getDialog()) != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialog, new ADListenerS698S0100000_4((AlbumSearchEntranceComponent) aLambdaS529S0200000_4.l1, 1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        FragmentActivity fragmentActivityActivity = ((MomentSyncPresenter) aLambdaS529S0200000_4.l1).getQContext().activity();
        if (!fragmentActivityActivity.isFinishing() && !fragmentActivityActivity.isDestroyed()) {
            ((Function0) aLambdaS529S0200000_4.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ViewExtensionsKt.LJIIIIZZ((View) aLambdaS529S0200000_4.l1);
        ViewExtensionsKt.makeGone((View) aLambdaS529S0200000_4.l0);
        DuxToast.showText(((View) aLambdaS529S0200000_4.l1).getContext(), ((View) aLambdaS529S0200000_4.l1).getContext().getString(R.string.__res_0x7f11232c), 17, 0, 0, -1, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        boolean z;
        if (((Boolean) ((Function0) aLambdaS529S0200000_4.l1).invoke()).booleanValue() && ((Boolean) ((Function0) aLambdaS529S0200000_4.l0).invoke()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        FeedItemFragmentVM feedVM;
        QLiveData<Boolean> qLiveData;
        ((View) aLambdaS529S0200000_4.l0).setVisibility(8);
        IFeedViewHolder currentViewHolderP = ((VideoItemParams) aLambdaS529S0200000_4.l1).mFeedContext.getCurrentViewHolderP();
        if (currentViewHolderP != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData = feedVM.t6) != null) {
            qLiveData.postValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        FeedItemFragmentVM feedVM;
        QLiveData<Boolean> qLiveData;
        ((View) aLambdaS529S0200000_4.l0).setVisibility(8);
        IFeedViewHolder currentViewHolderP = ((VideoItemParams) aLambdaS529S0200000_4.l1).mFeedContext.getCurrentViewHolderP();
        if (currentViewHolderP != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData = feedVM.t6) != null) {
            qLiveData.postValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        boolean z;
        if (((Boolean) ((Function0) aLambdaS529S0200000_4.l1).invoke()).booleanValue() && !((Boolean) ((Function0) aLambdaS529S0200000_4.l0).invoke()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        boolean z;
        if (((Boolean) ((Function0) aLambdaS529S0200000_4.l0).invoke()).booleanValue() && !((Boolean) ((Function0) aLambdaS529S0200000_4.l1).invoke()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        int i;
        SmartImageView smartImageView = (SmartImageView) ((MaskBackgroundPresenter) aLambdaS529S0200000_4.l1).getQuery().LJJIJL();
        if (smartImageView != null) {
            VideoItemParams videoItemParams = (VideoItemParams) aLambdaS529S0200000_4.l0;
            MaskBackgroundPresenter maskBackgroundPresenter = (MaskBackgroundPresenter) aLambdaS529S0200000_4.l1;
            if (C1692800u2l.LIZJ(videoItemParams.getAweme())) {
                i = 0;
            } else {
                i = 8;
            }
            smartImageView.setVisibility(i);
            maskBackgroundPresenter.LJJJIL(smartImageView, videoItemParams, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        Aweme aweme;
        VideoItemParams videoItemParams = (VideoItemParams) aLambdaS529S0200000_4.l0;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        if (C1695730u7U.LJJJJ(aweme).length() > 0) {
            ((C2378909Ds) aLambdaS529S0200000_4.l1).getQuery().LJJIJLIJ(0);
        } else {
            ((C2378909Ds) aLambdaS529S0200000_4.l1).getQuery().LJIIL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        boolean z;
        if (((Boolean) ((Function0) aLambdaS529S0200000_4.l0).invoke()).booleanValue() && ((Boolean) ((Function0) aLambdaS529S0200000_4.l1).invoke()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        String strLJIIIZ;
        SearchBarModel searchBarModel = ((FeedSearchBaseBarPresenter) aLambdaS529S0200000_4.l1).C;
        if (searchBarModel != null) {
            strLJIIIZ = searchBarModel.LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) strLJIIIZ);
        lightenImageRequestBuilderLoad.intoImageView((ImageView) ((AsyncQuery) aLambdaS529S0200000_4.l0).LJIIJ(R.id.yyj).LJJIJL());
        lightenImageRequestBuilderLoad.display();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ConstraintLayout constraintLayout = (ConstraintLayout) aLambdaS529S0200000_4.l0;
        if (constraintLayout != null) {
            constraintLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((FeedSearchBaseBarPresenter) aLambdaS529S0200000_4.l1).getQContext().context(), R.color.__res_0x7f060035));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        Context context = (Context) aLambdaS529S0200000_4.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://chatting/message?uid=");
        sb.append(((com.ss.android.ugc.aweme.live.goodsshelves.topbar.view.LiveLocalLifeTopBarFunctionView) aLambdaS529S0200000_4.l1).f);
        SmartRouter.buildRoute(context, StringBuilderCache.release(sb)).open();
        ((com.ss.android.ugc.aweme.live.goodsshelves.topbar.view.LiveLocalLifeTopBarFunctionView) aLambdaS529S0200000_4.l1).getClass();
        C2340401Gcd.LIZ("live_life_consultation_click", null, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        String str;
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        MutableLiveData<C2311308uq> mutableLiveData = ((OEpisodePanelPresenter) aLambdaS529S0200000_4.l1).LLJZ().E;
        C2311308uq c2311308uq = new C2311308uq();
        EpisodeInfoStructNew episodeInfoStructNew = (EpisodeInfoStructNew) aLambdaS529S0200000_4.l0;
        OEpisodePanelPresenter oEpisodePanelPresenter = (OEpisodePanelPresenter) aLambdaS529S0200000_4.l1;
        String str2 = null;
        if (episodeInfoStructNew != null) {
            str = episodeInfoStructNew.episodeId;
        } else {
            str = null;
        }
        c2311308uq.LIZIZ = str;
        LandscapeFeedItem landscapeFeedItem = oEpisodePanelPresenter.A;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
            str2 = albumInfoStruct.albumId;
        }
        c2311308uq.LIZ = str2;
        mutableLiveData.setValue(c2311308uq);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel] */
    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        int i;
        NextLiveData<C1366190lXy> nextLiveData;
        C1366190lXy value;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS529S0200000_4.l0;
        if (objectRef.element == 0) {
            objectRef.element = C09CR.LIZ(((LandscapeBottomBarModule) aLambdaS529S0200000_4.l1).getUiManager(), C2337208z1.class);
        }
        C2337208z1 c2337208z1 = (C2337208z1) ((Ref.ObjectRef) aLambdaS529S0200000_4.l0).element;
        if (c2337208z1 != null && (nextLiveData = c2337208z1.d) != null && (value = nextLiveData.getValue()) != null) {
            i = value.LIZ;
        } else {
            i = -1;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        if (Intrinsics.areEqual(((C2292108rk) aLambdaS529S0200000_4.l1).LLJLLL().a.getValue(), Boolean.TRUE)) {
            ((View) aLambdaS529S0200000_4.l0).announceForAccessibility("关注成功");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("first(1):");
        sb.append((View) aLambdaS529S0200000_4.l0);
        sb.append("  second(-1):");
        sb.append((View) aLambdaS529S0200000_4.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        int i;
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS529S0200000_4.l1;
        float fLIZ = C2313908vG.LIZ();
        if (fLIZ >= 1.3f) {
            i = 4;
        } else if (fLIZ >= 1.15f) {
            i = 5;
        } else {
            i = 6;
        }
        intRef.element = i;
        ((Ref.IntRef) aLambdaS529S0200000_4.l0).element = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        if (!((Ref.BooleanRef) aLambdaS529S0200000_4.l0).element) {
            ((EditGenderAndAgeAfterLoginFragment) aLambdaS529S0200000_4.l1).HV("bio_sub_panel_click", MapsKt__MapsKt.hashMapOf(TuplesKt.to("bio_type", "gender_age"), TuplesKt.to("click_type", "cancel")));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4((C1DOR) aLambdaS529S0200000_4.l1, 132));
        final View view = (View) aLambdaS529S0200000_4.l0;
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.07i8
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setClickable(true);
            }
        });
        return valueAnimatorOfFloat;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4((C1DOR) aLambdaS529S0200000_4.l1, 133));
        final View view = (View) aLambdaS529S0200000_4.l0;
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.07i9
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setClickable(true);
            }
        });
        return valueAnimatorOfFloat;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        C094Z.LJI(((RePurchaseVM) aLambdaS529S0200000_4.l1).c, Integer.valueOf(((ContentPayCouponApplyResponse) aLambdaS529S0200000_4.l0).a));
        C094Z.LJFF(((RePurchaseVM) aLambdaS529S0200000_4.l1).d, ((ContentPayCouponApplyResponse) aLambdaS529S0200000_4.l0).b);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        int i;
        View view = new View((Context) aLambdaS529S0200000_4.l0);
        Context context = (Context) aLambdaS529S0200000_4.l0;
        FilterBoard filterBoard = (FilterBoard) aLambdaS529S0200000_4.l1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, 20));
        if (filterBoard.getTheme() != 1 && !filterBoard.LIZIZ()) {
            i = R.color.BGPrimary;
        } else {
            i = R.color.__res_0x7f0617a8;
        }
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
        return view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        String str;
        ((CertificateTaskStruct) aLambdaS529S0200000_4.l0).setStatus(4);
        ((CertificateTaskViewModel) aLambdaS529S0200000_4.l1).e.postValue("");
        CertificateTaskStruct certificateTaskInfo = (CertificateTaskStruct) aLambdaS529S0200000_4.l0;
        int i = ((CertificateTaskViewModel) aLambdaS529S0200000_4.l1).j;
        Intrinsics.checkNotNullParameter(certificateTaskInfo, "certificateTaskInfo");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("id", certificateTaskInfo.getDownloadId());
        eventMapBuilderNewBuilder.appendParam("name", certificateTaskInfo.getFileName());
        eventMapBuilderNewBuilder.appendParam("url", certificateTaskInfo.getFileUrl());
        if (i == 1) {
            str = "transaction";
        } else {
            str = "verify";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enterprise_certificate_download_start", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.downloadlist.MobCertificateTask", "com.ss.android.ugc.aweme.enterprise.downloadlist.MobCertificateTask", "mobCertificateDownloadStart", "(Lcom/ss/android/ugc/aweme/enterprise/downloadlist/model/CertificateTaskStruct;I)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        CertificateTaskViewModel certificateTaskViewModel = ((DownloadingListAdapter) aLambdaS529S0200000_4.l1).a;
        CertificateTaskStruct certificateTaskInfo = (CertificateTaskStruct) aLambdaS529S0200000_4.l0;
        certificateTaskViewModel.getClass();
        Intrinsics.checkNotNullParameter(certificateTaskInfo, "certificateTaskInfo");
        certificateTaskViewModel.Yk1(certificateTaskInfo);
        certificateTaskViewModel.dl1();
        certificateTaskViewModel.getCompositeDisposable().add(certificateTaskViewModel.al1().deleteCertificateTaskInfo(certificateTaskInfo.getDownloadId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS477S0200000_4(certificateTaskViewModel, certificateTaskInfo, 20), 14), new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(259), 14)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        CertificateTaskViewModel certificateTaskViewModel = ((DownloadingListAdapter) aLambdaS529S0200000_4.l1).a;
        CertificateTaskStruct certificateTaskInfo = (CertificateTaskStruct) aLambdaS529S0200000_4.l0;
        certificateTaskViewModel.getClass();
        Intrinsics.checkNotNullParameter(certificateTaskInfo, "certificateTaskInfo");
        certificateTaskViewModel.Yk1(certificateTaskInfo);
        certificateTaskViewModel.dl1();
        certificateTaskViewModel.getCompositeDisposable().add(certificateTaskViewModel.al1().deleteCertificateTaskInfo(certificateTaskInfo.getDownloadId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(260), 14), new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(261), 14)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        View view;
        View viewLIZJ;
        Fragment fragment = ((LayerMaskGuideToHomepageComponent) aLambdaS529S0200000_4.l1).getFragment();
        String previousPage = null;
        if (fragment == null || (view = fragment.getView()) == null || (viewLIZJ = C1077180e1p.LIZJ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_x_res_0x7f0aa514))) == null) {
            return null;
        }
        InterfaceC1659530tB6 interfaceC1659530tB6 = (InterfaceC1659530tB6) aLambdaS529S0200000_4.l0;
        LayerMaskGuideToHomepageComponent layerMaskGuideToHomepageComponent = (LayerMaskGuideToHomepageComponent) aLambdaS529S0200000_4.l1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZJ, new ACListenerS16S0200000_2(layerMaskGuideToHomepageComponent, viewLIZJ, 518));
        if (C1981707im.LIZ) {
            FeedParam paramP = interfaceC1659530tB6.getParamP();
            if (paramP != null) {
                previousPage = paramP.getPreviousPage();
            }
            Intrinsics.areEqual(previousPage, "homepage_follow");
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id._0po_res_0x7f0aaddc)).setText("没有更多内容了");
        DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.ckk);
        duxButton.setText("回到上一页");
        Intrinsics.checkNotNull(duxButton);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS6S0300000_4(duxButton, layerMaskGuideToHomepageComponent, interfaceC1659530tB6, 31));
        return viewLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        Aweme aweme;
        int i;
        VideoItemParams videoItemParams = (VideoItemParams) aLambdaS529S0200000_4.l0;
        Aweme aweme2 = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        if (!C1692800u2l.LIZJ(aweme)) {
            ((PaidEntranceBtnPresenter) aLambdaS529S0200000_4.l1).getQuery().LJJIJLIJ(0);
        } else {
            ((PaidEntranceBtnPresenter) aLambdaS529S0200000_4.l1).getQuery().LJIIL();
        }
        VideoItemParams videoItemParams2 = (VideoItemParams) aLambdaS529S0200000_4.l0;
        if (videoItemParams2 != null) {
            aweme2 = videoItemParams2.getAweme();
        }
        if (C1693090u3E.LJIIJ(aweme2)) {
            i = R.string.__res_0x7f111b75;
        } else {
            i = R.string.__res_0x7f111b74;
        }
        ((PaidEntranceBtnPresenter) aLambdaS529S0200000_4.l1).getQuery().LJIIJ(R.id.tq0).LJJII(i);
        ((PaidEntranceBtnPresenter) aLambdaS529S0200000_4.l1).getQuery().LJFF(new ViewOnClickListenerC1231404l3(500L, new ALambdaS835S0100000_4((PaidEntranceBtnPresenter) aLambdaS529S0200000_4.l1, 223)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        Serializable serializable;
        HashMap map;
        Bundle extras;
        SharePackage sharePackage = (SharePackage) aLambdaS529S0200000_4.l1;
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            serializable = extras.getSerializable(MiPushMessage.KEY_EXTRA);
        } else {
            serializable = null;
        }
        if (!(serializable instanceof HashMap) || (map = (HashMap) serializable) == null) {
            return null;
        }
        Map map2 = (Map) aLambdaS529S0200000_4.l0;
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            if ((key instanceof String) && key != null) {
                map2.put(key, entry.getValue().toString());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (((SearchBarModel) aLambdaS529S0200000_4.l0).LJJIIJZLJL()) {
            int iLJFF = ((SearchBarModel) aLambdaS529S0200000_4.l0).LJFF();
            int iLJI = ((SearchBarModel) aLambdaS529S0200000_4.l0).LJI();
            if (iLJFF != -1) {
                ImageView imageView = (ImageView) aLambdaS529S0200000_4.l1;
                if ((imageView instanceof ImageView) && imageView != null && (layoutParams2 = imageView.getLayoutParams()) != null) {
                    layoutParams2.height = iLJFF;
                }
            }
            if (iLJI != -1) {
                ImageView imageView2 = (ImageView) aLambdaS529S0200000_4.l1;
                if ((imageView2 instanceof ImageView) && imageView2 != null && (layoutParams = imageView2.getLayoutParams()) != null) {
                    layoutParams.width = iLJI;
                }
            }
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsKt.arrayListOf(((SearchBarModel) aLambdaS529S0200000_4.l0).LJ())));
        lightenImageRequestBuilderLoad.intoImageView((ImageView) aLambdaS529S0200000_4.l1);
        lightenImageRequestBuilderLoad.display();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        InterfaceC1056080dTn interfaceC1056080dTnInvoke;
        Function0<? extends InterfaceC1056080dTn> function0 = ((C2079007yT) aLambdaS529S0200000_4.l1).LJIILJJIL;
        if (function0 != null && (interfaceC1056080dTnInvoke = function0.invoke()) != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(interfaceC1056080dTnInvoke);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            for (Map.Entry<String, Object> entry : btmSDK.createReportParams("c03161.d129676", pageFinderVia).entrySet()) {
                ((C03B7) aLambdaS529S0200000_4.l0).LIZJ(entry.getValue(), entry.getKey(), false, "default");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        double d = ((C1717290ugG) aLambdaS529S0200000_4.l0).LIZJ.LIZ;
        ImImageView imImageView = ((UploadReadSendStatusUI) aLambdaS529S0200000_4.l1).i;
        CircleProgressView circleProgressView = null;
        if (imImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            imImageView = null;
        }
        imImageView.setVisibility(8);
        CircleProgressView circleProgressView2 = ((UploadReadSendStatusUI) aLambdaS529S0200000_4.l1).j;
        if (circleProgressView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendingProgressView");
            circleProgressView2 = null;
        }
        circleProgressView2.setVisibility(0);
        CircleProgressView circleProgressView3 = ((UploadReadSendStatusUI) aLambdaS529S0200000_4.l1).j;
        if (circleProgressView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendingProgressView");
        } else {
            circleProgressView = circleProgressView3;
        }
        circleProgressView.setProgress(Math.min((d * 0.9d) + 0.05d, 0.95d));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        QArchLiveData<OPhysicalArea> qArchLiveData;
        C23529093s c23529093s = (C23529093s) ((LandscapeBrightnessIconPresenter) aLambdaS529S0200000_4.l1).v.getValue();
        if (c23529093s != null && (qArchLiveData = c23529093s.s) != null) {
            qArchLiveData.setValue(OPhysicalArea.BRIGHTNESS);
        }
        ((LandscapeBrightnessIconPresenter) aLambdaS529S0200000_4.l1).LLLFFI().c = true;
        QModel qModel = (QModel) aLambdaS529S0200000_4.l0;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            C09CE.LJIJJLI(aweme, ((LandscapeBrightnessIconPresenter) aLambdaS529S0200000_4.l1).LLJZ().g1, false, ((LandscapeBrightnessIconPresenter) aLambdaS529S0200000_4.l1).LLJZ().ul1(aweme.getAid()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        QArchLiveData<OPhysicalArea> qArchLiveData;
        C23529093s c23529093s = (C23529093s) ((LandscapeVolumeIconPresenter) aLambdaS529S0200000_4.l1).u.getValue();
        if (c23529093s != null && (qArchLiveData = c23529093s.s) != null) {
            qArchLiveData.setValue(OPhysicalArea.VOLUME);
        }
        ((LandscapeVolumeIconPresenter) aLambdaS529S0200000_4.l1).LLLFFI().c = true;
        QModel qModel = (QModel) aLambdaS529S0200000_4.l0;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            C09CE.LJIJJLI(aweme, ((LandscapeVolumeIconPresenter) aLambdaS529S0200000_4.l1).LLJZ().g1, true, ((LandscapeVolumeIconPresenter) aLambdaS529S0200000_4.l1).LLJZ().ul1(aweme.getAid()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        EditGenderAndAgeAfterLoginFragment editGenderAndAgeAfterLoginFragment = (EditGenderAndAgeAfterLoginFragment) aLambdaS529S0200000_4.l1;
        Integer num = editGenderAndAgeAfterLoginFragment.f11354m;
        if (num != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) editGenderAndAgeAfterLoginFragment._$_findCachedViewById(R.id.j2s), num.intValue());
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
            editGenderAndAgeAfterLoginFragment.JV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        }
        if (!((Ref.BooleanRef) aLambdaS529S0200000_4.l0).element) {
            ((EditGenderAndAgeAfterLoginFragment) aLambdaS529S0200000_4.l1).HV("bio_sub_panel_click", MapsKt__MapsKt.hashMapOf(TuplesKt.to("bio_type", "gender_age"), TuplesKt.to("click_type", "cancel")));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        String uid;
        if (CoCreatorUtils.LJ((Aweme) aLambdaS529S0200000_4.l0)) {
            List<CoCreatorStruct> listLJJJJLI = ((FeedCocreatorsNewStyleThreePresenter) aLambdaS529S0200000_4.l1).LJJJJLI((Aweme) aLambdaS529S0200000_4.l0);
            FeedCocreatorsNewStyleThreePresenter feedCocreatorsNewStyleThreePresenter = (FeedCocreatorsNewStyleThreePresenter) aLambdaS529S0200000_4.l1;
            Aweme aweme = (Aweme) aLambdaS529S0200000_4.l0;
            int i = 0;
            for (CoCreatorStruct coCreator : listLJJJJLI) {
                if (i < 3) {
                    String eventType = feedCocreatorsNewStyleThreePresenter.LJJIZ().getEventType();
                    String strLJJLIIIIJ = feedCocreatorsNewStyleThreePresenter.LJJLIIIIJ(coCreator);
                    Intrinsics.checkNotNullParameter(coCreator, "coCreator");
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (strLJJLIIIIJ != null) {
                        linkedHashMap.put("is_onlive", strLJJLIIIIJ);
                    }
                    String str = "";
                    if (eventType == null) {
                        eventType = "";
                    }
                    linkedHashMap.put("enter_from", eventType);
                    User author = aweme.getAuthor();
                    if (author == null || (uid = author.getUid()) == null) {
                        uid = "";
                    }
                    linkedHashMap.put("user_id", uid);
                    String str2 = coCreator.uid;
                    if (str2 == null) {
                        str2 = "";
                    }
                    linkedHashMap.put("anchor_id", str2);
                    String aid = aweme.getAid();
                    if (aid != null) {
                        str = aid;
                    }
                    linkedHashMap.put("group_id", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_publish_entran_show", linkedHashMap, "com.ss.android.ugc.aweme.feed.cocreate.util.CoCreatorHelper", "com.ss.android.ugc.aweme.feed.cocreate.util.CoCreatorHelper", "mobLivesdkCoCreateShow", "(Ljava/lang/String;Lcom/ss/ugc/aweme/CoCreatorStruct;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", ProfileManager.VERSION);
                    i++;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        SmartCircleImageView smartCircleImageView = (SmartCircleImageView) ((C098R) aLambdaS529S0200000_4.l1).getQuery().LJIIJ(R.id.gg5).LJJIJL();
        if (smartCircleImageView != null) {
            C098R c098r = (C098R) aLambdaS529S0200000_4.l1;
            User user = (User) aLambdaS529S0200000_4.l0;
            int i = smartCircleImageView.getLayoutParams().height;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartCircleImageView, new ACListenerS16S0200000_2(smartCircleImageView, c098r, 519));
            UrlModel urlModelLIZ = C0W3D.LIZ(user);
            if (urlModelLIZ != null) {
                List<String> urlList = urlModelLIZ.getUrlList();
                if (urlList == null) {
                    urlList = urlModelLIZ.getDownUrlList();
                }
                CircleOptions.Builder builder = new CircleOptions.Builder();
                builder.LIZIZ = 1.0f;
                builder.cornersRadius(i / 2);
                builder.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F161823");
                CircleOptions circleOptionsBuild = builder.build();
                if (urlList != null && (!urlList.isEmpty())) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlList));
                    lightenImageRequestBuilderLoad.into(smartCircleImageView);
                    lightenImageRequestBuilderLoad.circle(circleOptionsBuild);
                    lightenImageRequestBuilderLoad.display();
                } else {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load((Object) urlModelLIZ.getUri());
                    lightenImageRequestBuilderLoad2.into(smartCircleImageView);
                    lightenImageRequestBuilderLoad2.circle(circleOptionsBuild);
                    lightenImageRequestBuilderLoad2.display();
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$40(kotlin.jvm.internal.ALambdaS529S0200000_4 r9) {
        /*
            java.lang.Object r0 = r9.l1
            X.098F r0 = (X.C098F) r0
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r1 = r0.getQuery()
            r0 = 2131373567(0x7f0a2dff, float:1.8367229E38)
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r1.LJIIJ(r0)
            android.view.View r8 = r0.LJJIJL()
            com.bytedance.lighten.loader.SmartCircleImageView r8 = (com.bytedance.lighten.loader.SmartCircleImageView) r8
            if (r8 == 0) goto Ld1
            java.lang.Object r7 = r9.l0
            com.ss.android.ugc.aweme.feed.model.Aweme r7 = (com.ss.android.ugc.aweme.feed.model.Aweme) r7
            java.lang.Object r9 = r9.l1
            X.098F r9 = (X.C098F) r9
            android.view.ViewGroup$LayoutParams r6 = r8.getLayoutParams()
            int r3 = r6.width
            int r2 = r6.height
            com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService r0 = com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService.LIZ()
            r4 = 0
            if (r0 == 0) goto Lec
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r5 = r0.getFontMode()
            if (r5 == 0) goto Led
            float r0 = r5.getFontScale()
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
        L3c:
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r0 = com.ss.ugc.aweme.large_font_mode_api.enums.FontMode.LargeFont130
            float r0 = r0.getFontScale()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Ld9
            if (r5 == 0) goto Ld6
            float r0 = r5.getFontScale()
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
        L52:
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r0 = com.ss.ugc.aweme.large_font_mode_api.enums.FontMode.LargeFont130V2
            float r0 = r0.getFontScale()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Ld9
            if (r5 == 0) goto Ld4
            float r0 = r5.getFontScale()
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
        L68:
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r0 = com.ss.ugc.aweme.large_font_mode_api.enums.FontMode.LargeFont115
            float r0 = r0.getFontScale()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L8a
            if (r5 == 0) goto L7e
            float r0 = r5.getFontScale()
            java.lang.Float r4 = java.lang.Float.valueOf(r0)
        L7e:
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r0 = com.ss.ugc.aweme.large_font_mode_api.enums.FontMode.LargeFont115V2
            float r0 = r0.getFontScale()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L9c
        L8a:
            double r0 = (double) r3
            r4 = 4607857958744122982(0x3ff2666666666666, double:1.15)
            double r0 = r0 * r4
            int r3 = (int) r0
            double r1 = (double) r2
            double r1 = r1 * r4
            int r0 = (int) r1
            r6.width = r3
            r6.height = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r8, r6)
        L9c:
            com.ss.android.ugc.aweme.base.model.UrlModel r2 = X.C1695730u7U.LJIILIIL(r7)
            com.bytedance.lighten.core.CircleOptions$Builder r1 = new com.bytedance.lighten.core.CircleOptions$Builder
            r1.<init>()
            r0 = 4
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r0 = com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.LIZIZ(r0)
            float r0 = (float) r0
            r1.cornersRadius(r0)
            com.bytedance.lighten.core.CircleOptions r1 = r1.build()
            X.08hE r0 = X.C2227308hI.LIZ(r2)
            com.bytedance.lighten.core.LightenImageRequestBuilder r0 = com.bytedance.lighten.core.Lighten.load(r0)
            r0.into(r8)
            r0.circle(r1)
            r0.display()
            Y.ACListenerS18S0200000_4 r1 = new Y.ACListenerS18S0200000_4
            r0 = 144(0x90, float:2.02E-43)
            r1.<init>(r8, r9, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r8, r1)
        Ld1:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Ld4:
            r1 = r4
            goto L68
        Ld6:
            r1 = r4
            goto L52
        Ld9:
            double r0 = (double) r3
            r4 = 4608533498688228557(0x3ff4cccccccccccd, double:1.3)
            double r0 = r0 * r4
            int r3 = (int) r0
            double r1 = (double) r2
            double r1 = r1 * r4
            int r0 = (int) r1
            r6.width = r3
            r6.height = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r8, r6)
            goto L9c
        Lec:
            r5 = r4
        Led:
            r1 = r4
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS529S0200000_4.invoke$40(kotlin.jvm.internal.ALambdaS529S0200000_4):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$43(kotlin.jvm.internal.ALambdaS529S0200000_4 r5) {
        /*
            java.lang.Object r1 = r5.l1
            com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidLVideoRootPresenter r1 = (com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidLVideoRootPresenter) r1
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r1.g
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            r1.v = r0
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidLVideoRootPresenter r0 = (com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidLVideoRootPresenter) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.v
            boolean r0 = X.C1693090u3E.LJII(r0)
            r4 = 0
            if (r0 == 0) goto L47
            java.util.HashMap<java.lang.String, java.lang.Boolean> r1 = X.C09EB.LIZ
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidLVideoRootPresenter r0 = (com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidLVideoRootPresenter) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.v
            if (r0 == 0) goto L45
            java.lang.String r0 = r0.getAid()
        L27:
            java.lang.Object r1 = r1.get(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L47
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidLVideoRootPresenter r0 = (com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidLVideoRootPresenter) r0
            r0.LJJJJIZL()
        L3a:
            java.lang.Object r1 = r5.l1
            com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidLVideoRootPresenter r1 = (com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidLVideoRootPresenter) r1
            r0 = 1
            r1.LJJJJI(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L45:
            r0 = r4
            goto L27
        L47:
            java.lang.Object r3 = r5.l1
            com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidLVideoRootPresenter r3 = (com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidLVideoRootPresenter) r3
            com.ss.android.ugc.aweme.feed.formatlvideo.paid.viewmodel.PaidLVideoVideoModel r0 = r3.x
            if (r0 == 0) goto L58
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Boolean> r1 = r0.f
            if (r1 == 0) goto L58
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
        L58:
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r3.v
            r0 = 0
            if (r1 == 0) goto L60
            r1.setShouldStopAweme(r0)
        L60:
            r3.LJJJJJL(r0)
            java.util.HashMap<java.lang.String, java.lang.Boolean> r2 = X.C09EB.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.v
            if (r0 == 0) goto L8c
            java.lang.String r1 = r0.getAid()
        L6d:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2.put(r1, r0)
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidLVideoRootPresenter r0 = (com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidLVideoRootPresenter) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.v
            if (r1 == 0) goto L3a
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r0
            if (r0 == 0) goto L84
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.getAweme()
        L84:
            boolean r0 = X.C1692800u2l.LIZJ(r4)
            r1.setShouldStopAweme(r0)
            goto L3a
        L8c:
            r1 = r4
            goto L6d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS529S0200000_4.invoke$43(kotlin.jvm.internal.ALambdaS529S0200000_4):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        Fragment fragment = (Fragment) aLambdaS529S0200000_4.l0;
        TheaterDynamicPageListLoadPresenter$listAdapter$2$1 theaterDynamicPageListLoadPresenter$listAdapter$2$1 = new TheaterDynamicPageListLoadPresenter$listAdapter$2$1((TheaterDynamicPageListLoadPresenter) aLambdaS529S0200000_4.l1);
        Pair[] pairArr = new Pair[2];
        String str = ((C09HI) ((TheaterDynamicPageListLoadPresenter) aLambdaS529S0200000_4.l1).b.getValue()).g;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("enter_from", str);
        String str3 = ((C09HI) ((TheaterDynamicPageListLoadPresenter) aLambdaS529S0200000_4.l1).b.getValue()).h;
        if (str3 != null) {
            str2 = str3;
        }
        pairArr[1] = TuplesKt.to("previous_page", str2);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        Fragment fragment2 = (Fragment) aLambdaS529S0200000_4.l0;
        final C2397509Kw c2397509Kw = new C2397509Kw(fragment, new C2391109Ik(fragment2, theaterDynamicPageListLoadPresenter$listAdapter$2$1, fragment2, (TheaterDynamicPageListLoadPresenter) aLambdaS529S0200000_4.l1, mapHashMapOf));
        final TheaterDynamicPageListLoadPresenter theaterDynamicPageListLoadPresenter = (TheaterDynamicPageListLoadPresenter) aLambdaS529S0200000_4.l1;
        if (LVTheaterLargeFontAdaptationExp.LIZ()) {
            c2397509Kw.u = true;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(theaterDynamicPageListLoadPresenter.getQContext().context(), R.color.TextPrimary);
        c2397509Kw.b = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        c2397509Kw.c = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        c2397509Kw.z = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        c2397509Kw.o = new InterfaceC1512505pI() { // from class: com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter.TheaterDynamicPageListLoadPresenter$listAdapter$2$2$2
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                theaterDynamicPageListLoadPresenter.LLJJL().hl1(new ALambdaS835S0100000_4(theaterDynamicPageListLoadPresenter, 526));
            }
        };
        AFLambdaS300S0000000_4 range = AFLambdaS300S0000000_4.get$arr$(728);
        C09L4 c09l4 = new C09L4() { // from class: com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter.TheaterDynamicPageListLoadPresenter$listAdapter$2$2$4
            @Override // X.C09L4
            public final void LLJZ() {
                theaterDynamicPageListLoadPresenter.LLJJL().hl1(new ALambdaS835S0100000_4(theaterDynamicPageListLoadPresenter, 527));
            }
        };
        Intrinsics.checkNotNullParameter(range, "range");
        c2397509Kw.C.LIZ(range, c09l4);
        c2397509Kw.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.09Kr
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                super.onChanged();
                C2397509Kw c2397509Kw2 = c2397509Kw;
                c2397509Kw2.C.LIZLLL(c2397509Kw2.getItemCount());
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                C2397509Kw c2397509Kw2 = c2397509Kw;
                c2397509Kw2.C.LIZLLL(c2397509Kw2.getItemCount());
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                C2397509Kw c2397509Kw2 = c2397509Kw;
                c2397509Kw2.C.LIZLLL(c2397509Kw2.getItemCount());
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                C2397509Kw c2397509Kw2 = c2397509Kw;
                c2397509Kw2.C.LIZLLL(c2397509Kw2.getItemCount());
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                C2397509Kw c2397509Kw2 = c2397509Kw;
                c2397509Kw2.C.LIZLLL(c2397509Kw2.getItemCount());
            }
        });
        return c2397509Kw;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        Fragment fragment = (Fragment) aLambdaS529S0200000_4.l0;
        final TheaterPageListLoadPresenter$listAdapter$2$1 theaterPageListLoadPresenter$listAdapter$2$1 = new TheaterPageListLoadPresenter$listAdapter$2$1((TheaterPageListLoadPresenter) aLambdaS529S0200000_4.l1);
        Pair[] pairArr = new Pair[2];
        String str = ((C09HI) ((TheaterPageListLoadPresenter) aLambdaS529S0200000_4.l1).d.getValue()).g;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("enter_from", str);
        String str3 = ((C09HI) ((TheaterPageListLoadPresenter) aLambdaS529S0200000_4.l1).d.getValue()).h;
        if (str3 != null) {
            str2 = str3;
        }
        pairArr[1] = TuplesKt.to("previous_page", str2);
        final HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        final Fragment fragment2 = (Fragment) aLambdaS529S0200000_4.l0;
        final TheaterPageListLoadPresenter theaterPageListLoadPresenter = (TheaterPageListLoadPresenter) aLambdaS529S0200000_4.l1;
        C2397409Kv c2397409Kv = new C2397409Kv(fragment, new InterfaceC2396409Kl(fragment2, theaterPageListLoadPresenter$listAdapter$2$1, fragment2, theaterPageListLoadPresenter, mapHashMapOf) { // from class: X.09Iq
            public final List<InterfaceC2392009It> LIZ;

            @Override // X.InterfaceC2396409Kl
            public final Class<?> LIZJ(int i) {
                Integer numValueOf = Integer.valueOf(i);
                int iIntValue = numValueOf.intValue();
                if ((iIntValue >= 0 && iIntValue < this.LIZ.size()) || 0 != 0) {
                    return this.LIZ.get(numValueOf.intValue()).getClass();
                }
                return null;
            }

            @Override // X.InterfaceC2396409Kl
            public final int LIZLLL(InterfaceC2383809Fp lVideBean) {
                Intrinsics.checkNotNullParameter(lVideBean, "lVideBean");
                int i = 0;
                for (Object obj : this.LIZ) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (((InterfaceC2392009It) obj).LIZIZ(lVideBean)) {
                        return i;
                    }
                    i = i2;
                }
                return -1;
            }

            @Override // X.InterfaceC2396409Kl
            public final C09L0 LIZ(int i, ViewGroup parent) {
                C09L0 c09l0CreateViewHolder;
                Intrinsics.checkNotNullParameter(parent, "parent");
                Integer numValueOf = Integer.valueOf(i);
                int iIntValue = numValueOf.intValue();
                if (iIntValue >= 0 && iIntValue < this.LIZ.size()) {
                    numValueOf.intValue();
                    InterfaceC2392009It interfaceC2392009It = this.LIZ.get(i);
                    if (interfaceC2392009It != null && (c09l0CreateViewHolder = interfaceC2392009It.createViewHolder(parent)) != null) {
                        return c09l0CreateViewHolder;
                    }
                }
                return new C09L0(new View(parent.getContext()));
            }

            @Override // X.InterfaceC2396409Kl
            public final int LJ(int i, int i2) {
                Integer numValueOf = Integer.valueOf(i);
                int iIntValue = numValueOf.intValue();
                if (iIntValue >= 0 && iIntValue < this.LIZ.size()) {
                    int i3 = C2392109Iu.LIZ[this.LIZ.get(numValueOf.intValue()).LIZ().ordinal()];
                    if (i3 != 1) {
                        if (i3 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        return i2;
                    }
                    return 1;
                }
                return i2;
            }

            @Override // X.InterfaceC2396409Kl
            public final void LIZIZ(C09L0 holder, InterfaceC2383809Fp data, int i, List<Object> payloads) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(payloads, "payloads");
                if (payloads.isEmpty()) {
                    Integer numValueOf = Integer.valueOf(LIZLLL(data));
                    int iIntValue = numValueOf.intValue();
                    if (iIntValue >= 0 && iIntValue < this.LIZ.size()) {
                        InterfaceC2392009It interfaceC2392009It = this.LIZ.get(numValueOf.intValue());
                        if (interfaceC2392009It != null) {
                            interfaceC2392009It.LIZLLL(holder, data, i);
                            return;
                        }
                        return;
                    }
                    return;
                }
                Integer numValueOf2 = Integer.valueOf(LIZLLL(data));
                int iIntValue2 = numValueOf2.intValue();
                if (iIntValue2 < 0 || iIntValue2 >= this.LIZ.size()) {
                    return;
                }
                InterfaceC2392009It interfaceC2392009It2 = this.LIZ.get(numValueOf2.intValue());
                if (interfaceC2392009It2 == null) {
                    return;
                }
                interfaceC2392009It2.LJ(holder, data, i, payloads);
            }

            {
                ILiveOuterService iLiveOuterServiceLLLLLLIL;
                Intrinsics.checkNotNullParameter(fragment2, "fragment");
                Intrinsics.checkNotNullParameter(theaterPageListLoadPresenter$listAdapter$2$1, "onFocused");
                Intrinsics.checkNotNullParameter(fragment2, "rvLifecycleOwner");
                Intrinsics.checkNotNullParameter(mapHashMapOf, "extra");
                List<InterfaceC2392009It> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new TopPlaceHolderBlock.Factory(fragment2), new InterfaceC2392009It(fragment2) { // from class: com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.BannerBlockV2$Factory
                    public final Fragment LIZ;

                    @Override // X.InterfaceC2392009It
                    public final LVCardSpanType LIZ() {
                        return LVCardSpanType.FULL_SPAN;
                    }

                    {
                        Intrinsics.checkNotNullParameter(fragment2, "fragment");
                        this.LIZ = fragment2;
                    }

                    @Override // X.InterfaceC2392009It
                    public final boolean LIZIZ(InterfaceC2383809Fp blockBean) {
                        Intrinsics.checkNotNullParameter(blockBean, "blockBean");
                        return C2388309Hi.LIZ(blockBean);
                    }

                    @Override // X.InterfaceC2392009It
                    public final C09L0 createViewHolder(ViewGroup parent) throws Throwable {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
                        Fragment fragment3 = this.LIZ;
                        C1689230tx0 c1689230tx0 = (C1689230tx0) new C2392609Iz(new ALambdaS279S0300000_4(fragment3, new ALambdaS835S0100000_4(fragment3, 570), (Function0) null, 27)).LIZ();
                        if (IPadUIService.LIZ.getInstance().LIZ()) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2375, parent, false);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2374, parent, false);
                        }
                        Fragment fragment4 = this.LIZ;
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new LVTBannerViewHolderV2(fragment4, c1689230tx0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    }

                    @Override // X.InterfaceC2392009It
                    public final C09L0 LIZJ(ViewGroup parent, C10CN c10cn, C09H8 c09h8) {
                        C10CN c10cn2 = C10CN.LIZ;
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        return null;
                    }

                    @Override // X.InterfaceC2392009It
                    public final void LIZLLL(C09L0 holder, InterfaceC2383809Fp data, int i) {
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        Intrinsics.checkNotNullParameter(data, "data");
                        if (!(holder instanceof LVTBannerViewHolderV2)) {
                            return;
                        }
                        ((LVTBannerViewHolderV2) holder).h2(data, i);
                    }

                    @Override // X.InterfaceC2392009It
                    public final void LJ(C09L0 c09l0, InterfaceC2383809Fp interfaceC2383809Fp, int i, List<Object> list) {
                        C09HQ.LIZ(c09l0, interfaceC2383809Fp, list);
                    }
                }, new InterfaceC2392009It(fragment2, fragment2) { // from class: X.09Im
                    public static final /* synthetic */ KProperty<Object>[] LJ;
                    public final Fragment LIZ;
                    public final LifecycleOwner LIZIZ;
                    public final C2392609Iz LIZJ;
                    public final C2392609Iz LIZLLL;

                    @Override // X.InterfaceC2392009It
                    public final LVCardSpanType LIZ() {
                        return LVCardSpanType.FULL_SPAN;
                    }

                    static {
                        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C2391309Im.class, "dataVM", "getDataVM()Lcom/ss/android/ugc/aweme/lvideo/theater/newui/viewmodel/TheaterDataVM;", 0);
                        Reflection.property1(propertyReference1Impl);
                        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C2391309Im.class, "dynamicDataVM", "getDynamicDataVM()Lcom/ss/android/ugc/aweme/lvideo/theater/newui/viewmodel/TheaterDynamicDataVM;", 0);
                        Reflection.property1(propertyReference1Impl2);
                        LJ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
                    }

                    @Override // X.InterfaceC2392009It
                    public final boolean LIZIZ(InterfaceC2383809Fp blockBean) {
                        Intrinsics.checkNotNullParameter(blockBean, "blockBean");
                        return C2388309Hi.LIZJ(blockBean);
                    }

                    @Override // X.InterfaceC2392009It
                    public final C09L0 createViewHolder(ViewGroup parent) {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        return new C2391409In(this.LIZ, parent, this.LIZIZ);
                    }

                    {
                        Intrinsics.checkNotNullParameter(fragment2, "fragment");
                        Intrinsics.checkNotNullParameter(fragment2, "rvLifecycleOwner");
                        this.LIZ = fragment2;
                        this.LIZIZ = fragment2;
                        this.LIZJ = new C2392609Iz(new ALambdaS279S0300000_4(fragment2, new ALambdaS835S0100000_4(fragment2, 570), (Function0) null, 20));
                        this.LIZLLL = new C2392609Iz(new ALambdaS279S0300000_4(fragment2, new ALambdaS835S0100000_4(fragment2, 570), (Function0) null, 21));
                    }

                    @Override // X.InterfaceC2392009It
                    public final C09L0 LIZJ(ViewGroup parent, C10CN c10cn, C09H8 c09h8) {
                        C10CN c10cn2 = C10CN.LIZ;
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        return null;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v6, types: [X.09Io] */
                    @Override // X.InterfaceC2392009It
                    public final void LIZLLL(C09L0 holder, InterfaceC2383809Fp data, int i) {
                        LogPbBean logPB;
                        EntTheaterResp entTheaterResp;
                        List<EntItemStruct> itemList;
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        Intrinsics.checkNotNullParameter(data, "data");
                        if ((holder instanceof C2391409In) && (data instanceof EntTheaterBlockStruct)) {
                            ArrayList arrayList = new ArrayList();
                            LogPbBean logPbBeanGl1 = null;
                            EntTheaterBlockStruct entTheaterBlockStruct = (EntTheaterBlockStruct) data;
                            if (entTheaterBlockStruct != null && (itemList = entTheaterBlockStruct.getItemList()) != null) {
                                arrayList.addAll(itemList);
                            }
                            C2392609Iz c2392609Iz = this.LIZJ;
                            KProperty<Object>[] kPropertyArr = LJ;
                            TheaterDataVM theaterDataVM = (TheaterDataVM) c2392609Iz.LIZIZ(kPropertyArr[0]);
                            if (theaterDataVM != null && (entTheaterResp = theaterDataVM.k) != null) {
                                logPB = entTheaterResp.getLogPB();
                            } else {
                                logPB = null;
                            }
                            String json = GsonUtil.toJson(logPB);
                            if (C1020003s3.LIZIZ(json)) {
                                TheaterDynamicDataVM theaterDynamicDataVM = (TheaterDynamicDataVM) this.LIZLLL.LIZIZ(kPropertyArr[1]);
                                if (theaterDynamicDataVM != null) {
                                    logPbBeanGl1 = theaterDynamicDataVM.gl1();
                                }
                                json = GsonUtil.toJson(logPbBeanGl1);
                            }
                            C2391409In c2391409In = (C2391409In) holder;
                            if (c2391409In != null) {
                                C2390509Ie c2390509Ie = c2391409In.g;
                                c2390509Ie.getClass();
                                c2390509Ie.c = arrayList;
                                c2391409In.g.b = json;
                                Context context = c2391409In.e.getContext();
                                if (context != null) {
                                    int itemDecorationCount = c2391409In.h.getItemDecorationCount();
                                    for (int i2 = 0; i2 < itemDecorationCount; i2++) {
                                        c2391409In.h.removeItemDecorationAt(i2);
                                    }
                                    c2391409In.h.addItemDecoration(new RecyclerView.ItemDecoration(context, c2391409In.g.getItemCount()) { // from class: X.09Io
                                        public final Context a;
                                        public final int b;

                                        {
                                            Intrinsics.checkNotNullParameter(context, "context");
                                            this.a = context;
                                            this.b = i;
                                        }

                                        /* JADX WARN: Removed duplicated region for block: B:18:0x006f  */
                                        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                            To view partially-correct add '--show-bad-code' argument
                                        */
                                        public final void getItemOffsets(android.graphics.Rect r7, android.view.View r8, androidx.recyclerview.widget.RecyclerView r9, androidx.recyclerview.widget.RecyclerView.State r10) {
                                            /*
                                                r6 = this;
                                                java.lang.String r0 = "outRect"
                                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                                                java.lang.String r0 = "view"
                                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                                                java.lang.String r0 = "parent"
                                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                                                java.lang.String r0 = "state"
                                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                                                com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate r0 = com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate.INSTANCE
                                                boolean r0 = r0.isPad()
                                                if (r0 == 0) goto L2a
                                                com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
                                                r0.getClass()
                                                r0 = 1098907648(0x41800000, float:16.0)
                                                int r0 = X.C1865690yXc.LIZ(r0)
                                                r7.right = r0
                                                return
                                            L2a:
                                                int r0 = r9.getChildAdapterPosition(r8)
                                                int r1 = r0 + 1
                                                int r0 = r6.b
                                                if (r1 >= r0) goto L5b
                                                com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
                                                r0.getClass()
                                                android.content.Context r0 = r6.a
                                                int r0 = X.C553640Lgl.LIZIZ(r0)
                                                float r0 = (float) r0
                                                int r3 = X.C1865690yXc.LIZIZ(r0)
                                                int r1 = r6.b
                                                r5 = 16
                                                r2 = 5
                                                if (r1 > r2) goto L5c
                                                int r0 = r1 * 72
                                                int r3 = r3 - r0
                                                int r3 = r3 - r5
                                                int r0 = r1 + (-1)
                                                int r3 = r3 / r0
                                                if (r3 <= 0) goto L6f
                                                float r0 = (float) r3
                                            L55:
                                                int r0 = X.C1865690yXc.LIZ(r0)
                                                r7.right = r0
                                            L5b:
                                                return
                                            L5c:
                                                double r3 = (double) r3
                                                r0 = 4645674121865199616(0x4078c00000000000, double:396.0)
                                                double r3 = r3 - r0
                                                double r0 = (double) r5
                                                double r3 = r3 - r0
                                                double r0 = (double) r2
                                                double r3 = r3 / r0
                                                r1 = 0
                                                int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                                                if (r0 <= 0) goto L6f
                                                float r0 = (float) r3
                                                goto L55
                                            L6f:
                                                r0 = 0
                                                goto L55
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: X.C2391509Io.getItemOffsets(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
                                        }
                                    });
                                    IPadUIService.Companion companion = IPadUIService.LIZ;
                                    if (companion.getInstance().LIZ() || companion.getInstance().LJIILIIL()) {
                                        companion.getInstance().LJIILLIIL(c2391409In.h, new RecyclerView.ItemDecoration(context, c2391409In.g.getItemCount()) { // from class: X.09Io
                                            public final Context a;
                                            public final int b;

                                            {
                                                Intrinsics.checkNotNullParameter(context, "context");
                                                this.a = context;
                                                this.b = i;
                                            }

                                            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                                            public final void getItemOffsets(Rect v, View v2, RecyclerView v3, RecyclerView.State v4) {
                                                /*
                                                    this = this;
                                                    java.lang.String r0 = "outRect"
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                                                    java.lang.String r0 = "view"
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                                                    java.lang.String r0 = "parent"
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                                                    java.lang.String r0 = "state"
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                                                    com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate r0 = com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate.INSTANCE
                                                    boolean r0 = r0.isPad()
                                                    if (r0 == 0) goto L2a
                                                    com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
                                                    r0.getClass()
                                                    r0 = 1098907648(0x41800000, float:16.0)
                                                    int r0 = X.C1865690yXc.LIZ(r0)
                                                    r7.right = r0
                                                    return
                                                L2a:
                                                    int r0 = r9.getChildAdapterPosition(r8)
                                                    int r1 = r0 + 1
                                                    int r0 = r6.b
                                                    if (r1 >= r0) goto L5b
                                                    com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
                                                    r0.getClass()
                                                    android.content.Context r0 = r6.a
                                                    int r0 = X.C553640Lgl.LIZIZ(r0)
                                                    float r0 = (float) r0
                                                    int r3 = X.C1865690yXc.LIZIZ(r0)
                                                    int r1 = r6.b
                                                    r5 = 16
                                                    r2 = 5
                                                    if (r1 > r2) goto L5c
                                                    int r0 = r1 * 72
                                                    int r3 = r3 - r0
                                                    int r3 = r3 - r5
                                                    int r0 = r1 + (-1)
                                                    int r3 = r3 / r0
                                                    if (r3 <= 0) goto L6f
                                                    float r0 = (float) r3
                                                L55:
                                                    int r0 = X.C1865690yXc.LIZ(r0)
                                                    r7.right = r0
                                                L5b:
                                                    return
                                                L5c:
                                                    double r3 = (double) r3
                                                    r0 = 4645674121865199616(0x4078c00000000000, double:396.0)
                                                    double r3 = r3 - r0
                                                    double r0 = (double) r5
                                                    double r3 = r3 - r0
                                                    double r0 = (double) r2
                                                    double r3 = r3 / r0
                                                    r1 = 0
                                                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                                                    if (r0 <= 0) goto L6f
                                                    float r0 = (float) r3
                                                    goto L55
                                                L6f:
                                                    r0 = 0
                                                    goto L55
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: X.C2391509Io.getItemOffsets(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
                                            }
                                        });
                                    }
                                }
                                c2391409In.g.notifyDataSetChanged();
                            }
                        }
                    }

                    @Override // X.InterfaceC2392009It
                    public final void LJ(C09L0 c09l0, InterfaceC2383809Fp interfaceC2383809Fp, int i, List<Object> list) {
                        C09HQ.LIZ(c09l0, interfaceC2383809Fp, list);
                    }
                }, new InterfaceC2392009It(fragment2, fragment2) { // from class: X.09Hv
                    public final Fragment LIZ;
                    public final LifecycleOwner LIZIZ;

                    @Override // X.InterfaceC2392009It
                    public final LVCardSpanType LIZ() {
                        return LVCardSpanType.FULL_SPAN;
                    }

                    @Override // X.InterfaceC2392009It
                    public final C09L0 createViewHolder(ViewGroup parent) {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        return new HistoryBlockV2(this.LIZ, parent, this.LIZIZ);
                    }

                    @Override // X.InterfaceC2392009It
                    public final boolean LIZIZ(InterfaceC2383809Fp blockBean) {
                        Intrinsics.checkNotNullParameter(blockBean, "blockBean");
                        if (C2388309Hi.LIZIZ(blockBean) && AccountProxyService.get().userService().isLogin()) {
                            return true;
                        }
                        return false;
                    }

                    {
                        Intrinsics.checkNotNullParameter(fragment2, "fragment");
                        Intrinsics.checkNotNullParameter(fragment2, "rvLifecycleOwner");
                        this.LIZ = fragment2;
                        this.LIZIZ = fragment2;
                    }

                    @Override // X.InterfaceC2392009It
                    public final C09L0 LIZJ(ViewGroup parent, C10CN c10cn, C09H8 c09h8) {
                        C10CN c10cn2 = C10CN.LIZ;
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        return null;
                    }

                    @Override // X.InterfaceC2392009It
                    public final void LIZLLL(C09L0 holder, InterfaceC2383809Fp data, int i) {
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        Intrinsics.checkNotNullParameter(data, "data");
                        if ((data instanceof EntTheaterBlockStruct) && (holder instanceof HistoryBlockV2)) {
                            HistoryBlockV2 historyBlockV2 = (HistoryBlockV2) holder;
                            EntTheaterBlockStruct data2 = (EntTheaterBlockStruct) data;
                            historyBlockV2.getClass();
                            Intrinsics.checkNotNullParameter(data2, "data");
                            IPadUIService.Companion companion = IPadUIService.LIZ;
                            if (companion.getInstance().LIZ()) {
                                companion.getInstance().LJIIZILJ(historyBlockV2.j, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(historyBlockV2.itemView, R.id.history_title));
                            }
                            String blockTitle = data2.getBlockTitle();
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(historyBlockV2.itemView, R.id.history_title);
                            if (StringExtKt.isNotNullOrEmpty(blockTitle)) {
                                if (textView != null) {
                                    textView.setText(blockTitle);
                                }
                            } else if (textView != null) {
                                AhaUtil.Companion.getClass();
                                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115630);
                                if (strLJFF == null) {
                                    strLJFF = "";
                                }
                                textView.setText(strLJFF);
                            }
                            if (((Boolean) LVTheaterLargeFontTitleAdaptationExp.LIZ.getValue()).booleanValue() && textView != null) {
                                textView.setTextSize(0, TypedValue.applyDimension(1, 17 * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            }
                            historyBlockV2.h.LLLLIL(data2);
                        }
                    }

                    @Override // X.InterfaceC2392009It
                    public final void LJ(C09L0 c09l0, InterfaceC2383809Fp interfaceC2383809Fp, int i, List<Object> list) {
                        C09HQ.LIZ(c09l0, interfaceC2383809Fp, list);
                    }
                }, new InterfaceC2392009It() { // from class: X.09LE
                    @Override // X.InterfaceC2392009It
                    public final LVCardSpanType LIZ() {
                        return LVCardSpanType.FULL_SPAN;
                    }

                    @Override // X.InterfaceC2392009It
                    public final boolean LIZIZ(InterfaceC2383809Fp blockBean) {
                        Intrinsics.checkNotNullParameter(blockBean, "blockBean");
                        return blockBean instanceof C2387509Ha;
                    }

                    @Override // X.InterfaceC2392009It
                    public final C09L0 createViewHolder(ViewGroup parent) {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        return new C09I8(parent);
                    }

                    @Override // X.InterfaceC2392009It
                    public final C09L0 LIZJ(ViewGroup parent, C10CN c10cn, C09H8 c09h8) {
                        C10CN c10cn2 = C10CN.LIZ;
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        return null;
                    }

                    @Override // X.InterfaceC2392009It
                    public final void LIZLLL(C09L0 holder, InterfaceC2383809Fp data, int i) {
                        Context context;
                        int i2;
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        Intrinsics.checkNotNullParameter(data, "data");
                        if (!(data instanceof C2387509Ha)) {
                            return;
                        }
                        if (IPadUIService.LIZ.getInstance().LIZ()) {
                            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                            View view = holder.itemView;
                            if (view != null) {
                                context = view.getContext();
                            } else {
                                context = null;
                            }
                            BreakPointConfig breakPointConfig = new BreakPointConfig(context);
                            duxWindowAdaptManager.getClass();
                            BreakPointClass breakPointClassLJIILIIL = DuxWindowAdaptManager.LJIILIIL(breakPointConfig);
                            if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJFF) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJI) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJII)) {
                                i2 = C09LG.LJ.LIZIZ;
                            } else {
                                i2 = C09LG.LIZLLL.LIZIZ;
                            }
                            View view2 = holder.itemView;
                            if (view2 != null) {
                                view2.setPadding(i2, view2.getPaddingTop(), view2.getPaddingRight(), view2.getPaddingBottom());
                            }
                        }
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.vmz);
                        if (textView != null) {
                            String strLJFF = ((C2387509Ha) data).a;
                            if (strLJFF == null) {
                                AhaUtil.Companion.getClass();
                                strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115632);
                                if (strLJFF == null) {
                                    strLJFF = "";
                                }
                            }
                            if (StringExtKt.isNotNullOrEmpty(strLJFF)) {
                                textView.setText(strLJFF);
                            }
                            if (((Boolean) LVTheaterLargeFontTitleAdaptationExp.LIZ.getValue()).booleanValue()) {
                                textView.setTextSize(0, TypedValue.applyDimension(1, 17 * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            }
                        }
                    }

                    @Override // X.InterfaceC2392009It
                    public final void LJ(C09L0 c09l0, InterfaceC2383809Fp interfaceC2383809Fp, int i, List<Object> list) {
                        C09HQ.LIZ(c09l0, interfaceC2383809Fp, list);
                    }
                }, new InterfaceC2392009It(fragment2, theaterPageListLoadPresenter$listAdapter$2$1, theaterPageListLoadPresenter) { // from class: X.09HL
                    public static final /* synthetic */ KProperty<Object>[] LJFF;
                    public final Fragment LIZ;
                    public final Function1<String, Unit> LIZIZ;
                    public final C09GZ LIZJ;
                    public final C2392609Iz LIZLLL;
                    public final C2392609Iz LJ;

                    @Override // X.InterfaceC2392009It
                    public final LVCardSpanType LIZ() {
                        return LVCardSpanType.SINGLE_SPAN;
                    }

                    static {
                        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C09HL.class, "theaterDataVM", "getTheaterDataVM()Lcom/ss/android/ugc/aweme/lvideo/theater/newui/viewmodel/TheaterDataVM;", 0);
                        Reflection.property1(propertyReference1Impl);
                        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C09HL.class, "theaterDynamicDataVM", "getTheaterDynamicDataVM()Lcom/ss/android/ugc/aweme/lvideo/theater/newui/viewmodel/TheaterDynamicDataVM;", 0);
                        Reflection.property1(propertyReference1Impl2);
                        LJFF = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
                    }

                    @Override // X.InterfaceC2392009It
                    public final boolean LIZIZ(InterfaceC2383809Fp blockBean) {
                        Intrinsics.checkNotNullParameter(blockBean, "blockBean");
                        if (blockBean instanceof C2383509Fm) {
                            EntFeedItemType entFeedItemType = ((C2383509Fm) blockBean).a;
                            if (entFeedItemType == EntFeedItemType.LONG_VIDEO || entFeedItemType == EntFeedItemType.SERIES || entFeedItemType == EntFeedItemType.APPOINT) {
                                TheaterRecommendLayoutStyleExperiment.LIZ.getClass();
                                if (!TheaterRecommendLayoutStyleExperiment.LIZIZ()) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC2392009It
                    public final C09L0 createViewHolder(ViewGroup parent) throws Throwable {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d238c, parent, false);
                        Fragment fragment3 = this.LIZ;
                        Context context = parent.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        RecommendVideoPresenterV2 recommendVideoPresenterV2 = new RecommendVideoPresenterV2(this.LIZ);
                        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                        float f = 16;
                        marginLayoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tk4);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.smu);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tkj);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4ct_res_0x7f0ac51a);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                        return new RecommendVideoVHV2(fragment3, new C1683170tnE(context, 0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, recommendVideoPresenterV2, marginLayoutParams, CollectionsKt__CollectionsKt.listOf((Object[]) new BaseLVRecommendModule[]{new TopPlayerControlModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById), new CenterPlayerModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2), new BottomPlayerControlModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3), new BottomVideoInfoPanelModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4)}), CollectionsKt__CollectionsJVMKt.listOf(new C2383309Fk()), DPlayerScene.LVT_RECOMMEND, 2), this.LIZIZ, this.LIZJ);
                    }

                    @Override // X.InterfaceC2392009It
                    public final C09L0 LIZJ(ViewGroup parent, C10CN c10cn, C09H8 c09h8) {
                        C10CN c10cn2 = C10CN.LIZ;
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        return null;
                    }

                    {
                        Intrinsics.checkNotNullParameter(fragment2, "fragment");
                        Intrinsics.checkNotNullParameter(theaterPageListLoadPresenter$listAdapter$2$1, "onFocused");
                        this.LIZ = fragment2;
                        this.LIZIZ = theaterPageListLoadPresenter$listAdapter$2$1;
                        this.LIZJ = theaterPageListLoadPresenter;
                        this.LIZLLL = new C2392609Iz(new ALambdaS279S0300000_4(fragment2, new ALambdaS835S0100000_4(fragment2, 570), (Function0) null, 24));
                        this.LJ = new C2392609Iz(new ALambdaS279S0300000_4(fragment2, new ALambdaS835S0100000_4(fragment2, 570), (Function0) null, 25));
                    }

                    @Override // X.InterfaceC2392009It
                    public final void LIZLLL(C09L0 holder, InterfaceC2383809Fp data, int i) {
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        Intrinsics.checkNotNullParameter(data, "data");
                        if ((data instanceof C2383509Fm) && (holder instanceof RecommendVideoVHV2)) {
                            C2383509Fm c2383509Fm = (C2383509Fm) data;
                            C2392609Iz c2392609Iz = this.LIZLLL;
                            KProperty<Object>[] kPropertyArr = LJFF;
                            int iZk1 = 0;
                            C09HY c09hy = (C09HY) c2392609Iz.LIZIZ(kPropertyArr[0]);
                            if (c09hy != null || (c09hy = (C09HY) this.LJ.LIZIZ(kPropertyArr[1])) != null) {
                                iZk1 = c09hy.Zk1();
                            }
                            c2383509Fm.g = i - iZk1;
                            ((RecommendVideoVHV2) holder).h2(c2383509Fm, GsonUtil.toJson(c2383509Fm.d));
                        }
                    }

                    @Override // X.InterfaceC2392009It
                    public final void LJ(C09L0 c09l0, InterfaceC2383809Fp interfaceC2383809Fp, int i, List<Object> list) {
                        C09HQ.LIZ(c09l0, interfaceC2383809Fp, list);
                    }
                }, new InterfaceC2392009It(fragment2, theaterPageListLoadPresenter$listAdapter$2$1) { // from class: com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.RecommendSmallCardBlockV2$Factory
                    public static final /* synthetic */ KProperty<Object>[] LIZLLL;
                    public final Fragment LIZ;
                    public final Function1<String, Unit> LIZIZ;
                    public final C2392609Iz LIZJ;

                    @Override // X.InterfaceC2392009It
                    public final LVCardSpanType LIZ() {
                        return LVCardSpanType.SINGLE_SPAN;
                    }

                    static {
                        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecommendSmallCardBlockV2$Factory.class, "theaterDataVM", "getTheaterDataVM()Lcom/ss/android/ugc/aweme/lvideo/theater/newui/viewmodel/TheaterDataVM;", 0);
                        Reflection.property1(propertyReference1Impl);
                        LIZLLL = new KProperty[]{propertyReference1Impl};
                    }

                    @Override // X.InterfaceC2392009It
                    public final C09L0 createViewHolder(ViewGroup parent) {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        return new C09H7(this.LIZ, parent, this.LIZIZ);
                    }

                    @Override // X.InterfaceC2392009It
                    public final boolean LIZIZ(InterfaceC2383809Fp blockBean) {
                        Intrinsics.checkNotNullParameter(blockBean, "blockBean");
                        if (!(blockBean instanceof C2383509Fm) || ((C2383509Fm) blockBean).a != EntFeedItemType.LONG_VIDEO) {
                            return false;
                        }
                        TheaterRecommendLayoutStyleExperiment.LIZ.getClass();
                        if (!TheaterRecommendLayoutStyleExperiment.LIZIZ()) {
                            return false;
                        }
                        return true;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        Intrinsics.checkNotNullParameter(fragment2, "fragment");
                        Intrinsics.checkNotNullParameter(theaterPageListLoadPresenter$listAdapter$2$1, "onFocused");
                        this.LIZ = fragment2;
                        this.LIZIZ = theaterPageListLoadPresenter$listAdapter$2$1;
                        this.LIZJ = new C2392609Iz(new ALambdaS279S0300000_4(fragment2, new ALambdaS835S0100000_4(fragment2, 570), (Function0) null, 23));
                    }

                    @Override // X.InterfaceC2392009It
                    public final C09L0 LIZJ(ViewGroup parent, C10CN c10cn, C09H8 c09h8) {
                        C10CN c10cn2 = C10CN.LIZ;
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        return null;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:181:0x033a  */
                    /* JADX WARN: Type inference failed for: r0v54, types: [T, kotlin.Unit] */
                    /* JADX WARN: Type inference failed for: r0v56, types: [T, kotlin.Unit] */
                    @Override // X.InterfaceC2392009It
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZLLL(X.C09L0 r17, X.InterfaceC2383809Fp r18, int r19) {
                        /*
                            Method dump skipped, instructions count: 914
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.RecommendSmallCardBlockV2$Factory.LIZLLL(X.09L0, X.09Fp, int):void");
                    }

                    @Override // X.InterfaceC2392009It
                    public final void LJ(C09L0 c09l0, InterfaceC2383809Fp interfaceC2383809Fp, int i, List<Object> list) {
                        C09HQ.LIZ(c09l0, interfaceC2383809Fp, list);
                    }
                }, new InterfaceC2392009It(fragment2) { // from class: X.1FqT
                    public final Fragment LIZ;
                    public final HunterCachePool LIZIZ;

                    @Override // X.InterfaceC2392009It
                    public final LVCardSpanType LIZ() {
                        return LVCardSpanType.FULL_SPAN;
                    }

                    @Override // X.InterfaceC2392009It
                    public final C09L0 createViewHolder(ViewGroup parent) {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        return new RecommendHunterCardBlockV2(this.LIZIZ, this.LIZ, parent);
                    }

                    {
                        Intrinsics.checkNotNullParameter(fragment2, "fragment");
                        this.LIZ = fragment2;
                        this.LIZIZ = new HunterCachePool(0, 3, 0);
                    }

                    @Override // X.InterfaceC2392009It
                    public final boolean LIZIZ(InterfaceC2383809Fp blockBean) {
                        LynxInfo lynxInfo;
                        Intrinsics.checkNotNullParameter(blockBean, "blockBean");
                        if (!(blockBean instanceof C2323521FqV) || (lynxInfo = ((C2323521FqV) blockBean).a) == null || !StringExtKt.isNotNullOrEmpty(lynxInfo.getRawData()) || !StringExtKt.isNotNullOrEmpty(lynxInfo.getLynxSchema())) {
                            return false;
                        }
                        return true;
                    }

                    @Override // X.InterfaceC2392009It
                    public final C09L0 LIZJ(ViewGroup parent, C10CN c10cn, C09H8 c09h8) {
                        C10CN c10cn2 = C10CN.LIZ;
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        return null;
                    }

                    @Override // X.InterfaceC2392009It
                    public final void LIZLLL(C09L0 holder, InterfaceC2383809Fp data, int i) {
                        String lynxSchema;
                        String rawData;
                        int iIntValue;
                        String str4;
                        C09HI c09hi;
                        String str5;
                        C09HI c09hi2;
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        Intrinsics.checkNotNullParameter(data, "data");
                        if ((holder instanceof RecommendHunterCardBlockV2) && (data instanceof C2323521FqV)) {
                            RecommendHunterCardBlockV2 recommendHunterCardBlockV2 = (RecommendHunterCardBlockV2) holder;
                            C2323521FqV data2 = (C2323521FqV) data;
                            recommendHunterCardBlockV2.getClass();
                            Intrinsics.checkNotNullParameter(data2, "data");
                            recommendHunterCardBlockV2.i = data2;
                            recommendHunterCardBlockV2.j = i;
                            LynxInfo lynxInfo = data2.a;
                            if (lynxInfo != null && (lynxSchema = lynxInfo.getLynxSchema()) != null && (rawData = lynxInfo.getRawData()) != null) {
                                Integer height = lynxInfo.getHeight();
                                if (height == null || (iIntValue = height.intValue()) <= 0) {
                                    iIntValue = 282;
                                }
                                Uri uri = Uri.parse(lynxSchema);
                                C552300Leb.LIZLLL(recommendHunterCardBlockV2.h, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                HunterContainerView hunterContainerView = recommendHunterCardBlockV2.h;
                                if (hunterContainerView != null) {
                                    Intrinsics.checkNotNull(uri);
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        String str6 = "";
                                        if (!recommendHunterCardBlockV2.f.isAdded() || (c09hi2 = (C09HI) recommendHunterCardBlockV2.g.LIZIZ(RecommendHunterCardBlockV2.k[0])) == null || (str4 = c09hi2.g) == null) {
                                            str4 = "";
                                        }
                                        jSONObject.put("enter_from", str4);
                                        if (recommendHunterCardBlockV2.f.isAdded() && (c09hi = (C09HI) recommendHunterCardBlockV2.g.LIZIZ(RecommendHunterCardBlockV2.k[0])) != null && (str5 = c09hi.h) != null) {
                                            str6 = str5;
                                        }
                                        jSONObject.put("previous_page", str6);
                                        Result.m1866constructorimpl(jSONObject.put("rank", recommendHunterCardBlockV2.j));
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.th.new5.fac.blo.rec107", "clid", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                    C2322951Fpa c2322951Fpa = data2.b;
                                    if (c2322951Fpa == null) {
                                        c2322951Fpa = new C2322951Fpa();
                                        data2.b = c2322951Fpa;
                                    }
                                    HunterDynamicData hunterDynamicData = new HunterDynamicData(rawData, jSONObject, c2322951Fpa, null, null, null, null, null, 1016);
                                    HunterCachePool hunterCachePool = recommendHunterCardBlockV2.e;
                                    C1678790tgA c1678790tgA = new C1678790tgA(uri);
                                    c1678790tgA.LIZ = true;
                                    if (!((Boolean) TheaterLynxCardSyncOpt.LIZ.getValue()).booleanValue()) {
                                        c1678790tgA = null;
                                    }
                                    hunterContainerView.LIZ(uri, hunterDynamicData, new HunterConfig(null, null, c1678790tgA, hunterCachePool, false, null, null, 115), recommendHunterCardBlockV2);
                                }
                            }
                        }
                    }

                    @Override // X.InterfaceC2392009It
                    public final void LJ(C09L0 c09l0, InterfaceC2383809Fp interfaceC2383809Fp, int i, List<Object> list) {
                        C09HQ.LIZ(c09l0, interfaceC2383809Fp, list);
                    }
                }, new RecommendAnnieXCardBlockV2.Factory(fragment2), new C2391909Is());
                if (LiveOuterService.LLLLLLIL().isLiveAvailable() && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null) {
                    iLiveOuterServiceLLLLLLIL.LJZL();
                    C941340aUj c941340aUj = C941340aUj.LIZ;
                    HashMap<String, String> map = new HashMap<>();
                    map.put("module", "living_zone");
                    map.put("group_id", "");
                    map.putAll(mapHashMapOf);
                    listMutableListOf.add(0, c941340aUj.liveHolderFactory(fragment2, map));
                }
                this.LIZ = listMutableListOf;
            }
        });
        final TheaterPageListLoadPresenter theaterPageListLoadPresenter2 = (TheaterPageListLoadPresenter) aLambdaS529S0200000_4.l1;
        if (LVTheaterLargeFontAdaptationExp.LIZ()) {
            c2397409Kv.u = true;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(theaterPageListLoadPresenter2.getQContext().context(), R.color.TextPrimary);
        c2397409Kv.b = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        c2397409Kv.c = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        c2397409Kv.o = new InterfaceC1512505pI() { // from class: com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterPageListLoadPresenter$listAdapter$2$2$2
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                theaterPageListLoadPresenter2.LLJJL().gl1(new ALambdaS835S0100000_4(theaterPageListLoadPresenter2, 553));
            }
        };
        AFLambdaS300S0000000_4 range = AFLambdaS300S0000000_4.get$arr$(735);
        C09L4 c09l4 = new C09L4() { // from class: com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterPageListLoadPresenter$listAdapter$2$2$4
            @Override // X.C09L4
            public final void LLJZ() {
                theaterPageListLoadPresenter2.LLJJL().gl1(new ALambdaS835S0100000_4(theaterPageListLoadPresenter2, 554));
            }
        };
        Intrinsics.checkNotNullParameter(range, "range");
        c2397409Kv.B.LIZ(range, c09l4);
        c2397409Kv.registerAdapterDataObserver(new C2396909Kq(c2397409Kv));
        return c2397409Kv;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        QLiveData<Float> qLiveData;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        QLiveData<Float> qLiveData2;
        QLiveData<Float> qLiveData3;
        QLiveData<Float> qLiveData4;
        if (C1693080u3D.LIZLLL(((VideoItemParams) aLambdaS529S0200000_4.l0).getAweme())) {
            ((VideoPayInfoPresenter) aLambdaS529S0200000_4.l1).getQuery().LJJIJLIJ(0);
            ((VideoPayInfoPresenter) aLambdaS529S0200000_4.l1).getQuery().LJIIJ(R.id._2x1_res_0x7f0abbd2).LJJII(R.string.__res_0x7f111b04);
            if (C1693090u3E.LJIIJ(((VideoItemParams) aLambdaS529S0200000_4.l0).getAweme())) {
                if (C1695730u7U.LJJJJ(((VideoItemParams) aLambdaS529S0200000_4.l0).getAweme()).length() > 0) {
                    ((VideoPayInfoPresenter) aLambdaS529S0200000_4.l1).getQuery().LJIIJ(R.id._2x0_res_0x7f0abbd1).LJIIL();
                } else {
                    AsyncQuery asyncQueryLJIIJ = ((VideoPayInfoPresenter) aLambdaS529S0200000_4.l1).getQuery().LJIIJ(R.id._2x0_res_0x7f0abbd1);
                    asyncQueryLJIIJ.LJJIJLIJ(0);
                    asyncQueryLJIIJ.LJJII(R.string.__res_0x7f111b05);
                }
                VideoPayInfoPresenter videoPayInfoPresenter = (VideoPayInfoPresenter) aLambdaS529S0200000_4.l1;
                FeedItemFragmentVM feedItemFragmentVM = videoPayInfoPresenter.u;
                if (feedItemFragmentVM != null && (qLiveData4 = feedItemFragmentVM.u2) != null) {
                    qLiveData4.removeObserver(videoPayInfoPresenter.v);
                }
            } else {
                FeedItemFragmentVM feedItemFragmentVM2 = ((VideoPayInfoPresenter) aLambdaS529S0200000_4.l1).u;
                if (feedItemFragmentVM2 != null && (qLiveData3 = feedItemFragmentVM2.u2) != null) {
                    C1025120cfr feedItemFragment = ((VideoItemParams) aLambdaS529S0200000_4.l0).feedItemFragment;
                    Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                    qLiveData3.observe(feedItemFragment, ((VideoPayInfoPresenter) aLambdaS529S0200000_4.l1).v);
                }
            }
        } else {
            Aweme aweme = ((VideoItemParams) aLambdaS529S0200000_4.l0).getAweme();
            if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && albumInfoStruct.label == 4) {
                ((VideoPayInfoPresenter) aLambdaS529S0200000_4.l1).getQuery().LJJIJLIJ(0);
                ((VideoPayInfoPresenter) aLambdaS529S0200000_4.l1).getQuery().LJIIJ(R.id._2x1_res_0x7f0abbd2).LJJII(R.string.__res_0x7f111b03);
                ((VideoPayInfoPresenter) aLambdaS529S0200000_4.l1).getQuery().LJIIJ(R.id._2x0_res_0x7f0abbd1).LJIIL();
                VideoPayInfoPresenter videoPayInfoPresenter2 = (VideoPayInfoPresenter) aLambdaS529S0200000_4.l1;
                FeedItemFragmentVM feedItemFragmentVM3 = videoPayInfoPresenter2.u;
                if (feedItemFragmentVM3 != null && (qLiveData2 = feedItemFragmentVM3.u2) != null) {
                    qLiveData2.removeObserver(videoPayInfoPresenter2.v);
                }
            } else {
                VideoPayInfoPresenter videoPayInfoPresenter3 = (VideoPayInfoPresenter) aLambdaS529S0200000_4.l1;
                FeedItemFragmentVM feedItemFragmentVM4 = videoPayInfoPresenter3.u;
                if (feedItemFragmentVM4 != null && (qLiveData = feedItemFragmentVM4.u2) != null) {
                    qLiveData.removeObserver(videoPayInfoPresenter3.v);
                }
                ((VideoPayInfoPresenter) aLambdaS529S0200000_4.l1).getQuery().LJIIL();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ViewGroup viewGroup;
        int childCount;
        int size;
        DrawableCenterTextView drawableCenterTextView;
        DrawableCenterTextView drawableCenterTextView2;
        FeedRecommendFeedbackCardPresenter feedRecommendFeedbackCardPresenter = (FeedRecommendFeedbackCardPresenter) aLambdaS529S0200000_4.l1;
        List list = (List) aLambdaS529S0200000_4.l0;
        View view = feedRecommendFeedbackCardPresenter.getView();
        if ((view instanceof LinearLayout) && (viewGroup = (ViewGroup) view) != null) {
            int i = 0;
            if (viewGroup.getChildCount() < list.size() + 1) {
                int size2 = (list.size() + 1) - viewGroup.getChildCount();
                for (int i2 = 0; i2 < size2; i2++) {
                    Context context = viewGroup.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Set<DrawableCenterTextView> set = FeedRecommendFeedbackCardPresenter.I;
                    if (!set.isEmpty()) {
                        Iterator<DrawableCenterTextView> it = set.iterator();
                        drawableCenterTextView2 = it.next();
                        it.remove();
                    } else {
                        drawableCenterTextView2 = new DrawableCenterTextView(context);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        float f = 8;
                        layoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(drawableCenterTextView2, layoutParams);
                        drawableCenterTextView2.setShadowLayer(1.9f, 0.0f, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF"));
                        drawableCenterTextView2.setCompoundDrawablePadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        drawableCenterTextView2.setGravity(17);
                        drawableCenterTextView2.setTextSize(1, 15.0f);
                        if (LLMRecommendFontAdaptExp.LIZ()) {
                            C21620319cc c21620319cc = C21620319cc.LIZIZ;
                            if (c21620319cc.LIZ()) {
                                int i3 = C2173708Wu.LIZ[c21620319cc.LIZIZ().ordinal()];
                                if (i3 != 1) {
                                    if (i3 != 2 && i3 != 3) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    drawableCenterTextView2.setTextSize(1, 17.0f);
                                }
                            }
                        }
                        drawableCenterTextView2.setTextColor(ExtKt.LIZ(R.color.ConstTextInverse));
                        drawableCenterTextView2.setBackgroundResource(R.drawable.__res_0x7f081333);
                    }
                    viewGroup.addView(drawableCenterTextView2);
                }
            } else if (viewGroup.getChildCount() > list.size() + 1 && (size = list.size() + 1) <= (childCount = viewGroup.getChildCount() - 1)) {
                while (true) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof DrawableCenterTextView) {
                            FeedRecommendFeedbackCardPresenter.I.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                        }
                    }
                    if (childCount == size) {
                        break;
                    }
                    childCount--;
                }
            }
            for (View view2 : ViewGroupKt.getChildren(viewGroup)) {
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                View view3 = view2;
                if ((view3 instanceof DrawableCenterTextView) && (drawableCenterTextView = (DrawableCenterTextView) view3) != null) {
                    int i5 = i - 1;
                    drawableCenterTextView.setTag(R.id.eo__res_0x7f0a22c9, Integer.valueOf(i5));
                    drawableCenterTextView.setText((CharSequence) list.get(i5));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(drawableCenterTextView, new ACListenerS18S0200000_4(drawableCenterTextView, feedRecommendFeedbackCardPresenter, 158));
                }
                i = i4;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        ViewGroup viewGroup;
        int childCount;
        int size;
        DrawableCenterTextView drawableCenterTextView;
        DrawableCenterTextView drawableCenterTextView2;
        QuestionnaireCardPresenter questionnaireCardPresenter = (QuestionnaireCardPresenter) aLambdaS529S0200000_4.l1;
        List<C2210608eb> list = ((C1679640thX) aLambdaS529S0200000_4.l0).LJII;
        View view = questionnaireCardPresenter.getView();
        if ((view instanceof LinearLayout) && (viewGroup = (ViewGroup) view) != null) {
            int i = 0;
            if (viewGroup.getChildCount() < list.size() + 1) {
                int size2 = (list.size() + 1) - viewGroup.getChildCount();
                for (int i2 = 0; i2 < size2; i2++) {
                    Context context = viewGroup.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Set<DrawableCenterTextView> set = QuestionnaireCardPresenter.M;
                    if (!set.isEmpty()) {
                        Iterator<DrawableCenterTextView> it = set.iterator();
                        drawableCenterTextView2 = it.next();
                        it.remove();
                    } else {
                        drawableCenterTextView2 = new DrawableCenterTextView(context);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        float f = 8;
                        layoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(drawableCenterTextView2, layoutParams);
                        drawableCenterTextView2.setShadowLayer(1.9f, 0.0f, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF"));
                        drawableCenterTextView2.setCompoundDrawablePadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        drawableCenterTextView2.setGravity(17);
                        drawableCenterTextView2.setTextSize(1, 15.0f);
                        if (LLMRecommendFontAdaptExp.LIZ()) {
                            C21620319cc c21620319cc = C21620319cc.LIZIZ;
                            if (c21620319cc.LIZ()) {
                                int i3 = C2173908Ww.LIZ[c21620319cc.LIZIZ().ordinal()];
                                if (i3 != 1) {
                                    if (i3 != 2 && i3 != 3) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    drawableCenterTextView2.setTextSize(1, 17.0f);
                                }
                            }
                        }
                        drawableCenterTextView2.setTextColor(ExtKt.LIZ(R.color.ConstTextInverse));
                        drawableCenterTextView2.setBackgroundResource(R.drawable.__res_0x7f081333);
                    }
                    viewGroup.addView(drawableCenterTextView2);
                }
            } else if (viewGroup.getChildCount() > list.size() + 1 && (size = list.size() + 1) <= (childCount = viewGroup.getChildCount() - 1)) {
                while (true) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof DrawableCenterTextView) {
                            QuestionnaireCardPresenter.M.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                        }
                    }
                    if (childCount == size) {
                        break;
                    }
                    childCount--;
                }
            }
            for (View view2 : ViewGroupKt.getChildren(viewGroup)) {
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                View view3 = view2;
                if ((view3 instanceof DrawableCenterTextView) && (drawableCenterTextView = (DrawableCenterTextView) view3) != null) {
                    C2210608eb c2210608eb = (C2210608eb) CollectionsKt___CollectionsKt.getOrNull(list, i - 1);
                    if (c2210608eb != null) {
                        drawableCenterTextView.setTag(R.id.eo__res_0x7f0a22c9, c2210608eb);
                        drawableCenterTextView.setText(c2210608eb.LIZIZ);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(drawableCenterTextView, new ACListenerS18S0200000_4(drawableCenterTextView, questionnaireCardPresenter, 164));
                }
                i = i4;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS529S0200000_4 aLambdaS529S0200000_4) {
        LinearLayout linearLayout = ((C2195508cA) aLambdaS529S0200000_4.l1).v;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        AsyncQuery asyncQueryLJIIJ = ((C2195508cA) aLambdaS529S0200000_4.l1).getQuery().LJIIJ(R.id.fwb);
        C2195508cA c2195508cA = (C2195508cA) aLambdaS529S0200000_4.l1;
        PoiAwemeTagRateCardStruct poiAwemeTagRateCardStruct = (PoiAwemeTagRateCardStruct) aLambdaS529S0200000_4.l0;
        asyncQueryLJIIJ.LJJIJLIJ(0);
        asyncQueryLJIIJ.LJFF(c2195508cA.B);
        asyncQueryLJIIJ.LJJIII(poiAwemeTagRateCardStruct.getDesc());
        AsyncQuery asyncQueryLJIIJ2 = ((C2195508cA) aLambdaS529S0200000_4.l1).getQuery().LJIIJ(R.id.dxc);
        if (((C2195508cA) aLambdaS529S0200000_4.l1).z) {
            asyncQueryLJIIJ2.LJJIJLIJ(0);
        } else {
            asyncQueryLJIIJ2.LJJIJLIJ(8);
        }
        AsyncQuery asyncQueryLJIIJ3 = ((C2195508cA) aLambdaS529S0200000_4.l1).getQuery().LJIIJ(R.id.dxb);
        if (((C2195508cA) aLambdaS529S0200000_4.l1).z) {
            asyncQueryLJIIJ3.LJJIJLIJ(8);
        } else {
            asyncQueryLJIIJ3.LJJIJLIJ(0);
        }
        ((C2195508cA) aLambdaS529S0200000_4.l1).getQuery().LJIIJ(R.id.iw__res_0x7f0a3d27).LJFF(new ACListenerS42S0100000_4((C2195508cA) aLambdaS529S0200000_4.l1, 286));
        AsyncQuery asyncQueryLJIIJ4 = ((C2195508cA) aLambdaS529S0200000_4.l1).getQuery().LJIIJ(R.id.twz);
        C2195508cA c2195508cA2 = (C2195508cA) aLambdaS529S0200000_4.l1;
        if (c2195508cA2.z) {
            asyncQueryLJIIJ4.LJJIJLIJ(8);
        } else {
            asyncQueryLJIIJ4.LJJIJLIJ(0);
            asyncQueryLJIIJ4.LJFF(c2195508cA2.B);
        }
        AsyncQuery asyncQueryLJIIJ5 = ((C2195508cA) aLambdaS529S0200000_4.l1).getQuery().LJIIJ(R.id.j3i);
        C2195508cA c2195508cA3 = (C2195508cA) aLambdaS529S0200000_4.l1;
        if (c2195508cA3.z) {
            asyncQueryLJIIJ5.LJJIJLIJ(8);
        } else {
            asyncQueryLJIIJ5.LJJIJLIJ(0);
            asyncQueryLJIIJ5.LJFF(c2195508cA3.B);
        }
        AsyncQuery asyncQueryLJIIJ6 = ((C2195508cA) aLambdaS529S0200000_4.l1).getQuery().LJIIJ(R.id.twr);
        if (((C2195508cA) aLambdaS529S0200000_4.l1).z) {
            asyncQueryLJIIJ6.LJJIJLIJ(0);
        } else {
            asyncQueryLJIIJ6.LJJIJLIJ(8);
        }
        if (((C2195508cA) aLambdaS529S0200000_4.l1).z) {
            C2195508cA c2195508cA4 = (C2195508cA) aLambdaS529S0200000_4.l1;
            ViewGroup viewGroup = c2195508cA4.u;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, c2195508cA4.B);
            }
            List<PoiTagRateGradeStruct> rateGrade = ((PoiAwemeTagRateCardStruct) aLambdaS529S0200000_4.l0).getRateGrade();
            if (rateGrade == null) {
                rateGrade = CollectionsKt__CollectionsKt.emptyList();
            }
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(rateGrade, new AComparatorS56S0000000_2(7));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSortedWith) {
                if (((PoiTagRateGradeStruct) obj).type != 5) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                int i2 = i + 1;
                final PoiTagRateGradeStruct poiTagRateGradeStruct = (PoiTagRateGradeStruct) it.next();
                final C2195508cA c2195508cA5 = (C2195508cA) aLambdaS529S0200000_4.l1;
                if (i != 0) {
                    LinearLayout linearLayout2 = c2195508cA5.v;
                    if (linearLayout2 != null) {
                        View view = new View(c2195508cA5.getQContext().context());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(DimensUtilKt.getDp(Float.valueOf(8.0f)), 0));
                        linearLayout2.addView(view);
                    }
                } else {
                    c2195508cA5.getClass();
                }
                DmtTextView dmtTextView = new DmtTextView(c2195508cA5.getQContext().context());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, new LinearLayout.LayoutParams(-2, -2));
                dmtTextView.setTextSize(1, 12.0f);
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.ConstTextInverse));
                dmtTextView.setText(poiTagRateGradeStruct.text);
                dmtTextView.setGravity(17);
                LinearLayout linearLayout3 = c2195508cA5.v;
                if (linearLayout3 != null) {
                    LinearLayout linearLayout4 = new LinearLayout(c2195508cA5.getQContext().context());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout4, new LinearLayout.LayoutParams(DimensUtilKt.getDp(Float.valueOf(52.0f)), -2));
                    linearLayout4.setMinimumHeight(DimensUtilKt.getDp(Float.valueOf(24.0f)));
                    linearLayout4.setGravity(17);
                    linearLayout4.addView(dmtTextView);
                    linearLayout4.setBackground(ContextCompat.getDrawable(linearLayout4.getContext(), R.drawable.__res_0x7f081325));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout4, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.feed.quick.uimodule.poi.FeedBottomPoiCommentPresenter$addCommentView$2$1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, FeedBottomPoiCommentPresenter$addCommentView$2$1.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(FeedBottomPoiCommentPresenter$addCommentView$2$1 feedBottomPoiCommentPresenter$addCommentView$2$1, View view2) {
                            String simpleName;
                            c2195508cA5.LJJLIIIJLJLI("click_comment_bar", new ALambdaS888S0100000_4(poiTagRateGradeStruct, 228));
                            c2195508cA5.LJJLIIIJLLLLLLLZ("click_to_comment_entrance", new ALambdaS888S0100000_4(poiTagRateGradeStruct, 229));
                            Context context = c2195508cA5.getQContext().context();
                            Aweme awemeLJJIJLIJ = c2195508cA5.LJJIJLIJ();
                            Integer numValueOf = Integer.valueOf(poiTagRateGradeStruct.type);
                            String eventType = c2195508cA5.LJJIZ().getEventType();
                            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                            C2195508cA c2195508cA6 = c2195508cA5;
                            AnonymousClass1618.LIZJ(context, awemeLJJIJLIJ, numValueOf, eventType, c2195508cA6.x, true, c2195508cA6.y);
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(feedBottomPoiCommentPresenter$addCommentView$2$1.toString());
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.uim.p.FeedBottomPoiCommentPresenter$addCommentView$2$1", "com_ss_android_ugc_aweme_feed_quick_uimodule_poi_FeedBottomPoiCommentPresenter$addCommentView$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    linearLayout3.addView(linearLayout4);
                }
                i = i2;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS529S0200000_4(Map map, Map<String, Object> map2, LogPbBean logPbBean) {
        super(0);
        this.$t = logPbBean;
        this.l1 = map;
        this.l0 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(LandscapeActivityVM landscapeActivityVM, LandscapeFeedItem landscapeFeedItem, int i) {
        super(0);
        this.$t = i;
        this.l1 = landscapeActivityVM;
        this.l0 = landscapeFeedItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS529S0200000_4(FeedCocreatorsNewStyleBasePresenter feedCocreatorsNewStyleBasePresenter, FeedCocreatorsNewStyleBasePresenter feedCocreatorsNewStyleBasePresenter2, List<CoCreatorStruct> list) {
        super(0);
        this.$t = list;
        this.l1 = feedCocreatorsNewStyleBasePresenter;
        this.l0 = feedCocreatorsNewStyleBasePresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS529S0200000_4(AudioRecordLayout audioRecordLayout, AudioRecordLayout audioRecordLayout2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = audioRecordLayout;
        this.l0 = audioRecordLayout2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(PaidLVideoRootPresenter paidLVideoRootPresenter, VideoItemParams videoItemParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = paidLVideoRootPresenter;
        this.l0 = videoItemParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(C2195508cA c2195508cA, PoiAwemeTagRateCardStruct poiAwemeTagRateCardStruct, int i) {
        super(0);
        this.$t = i;
        this.l1 = c2195508cA;
        this.l0 = poiAwemeTagRateCardStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l1 = layoutInflater;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS529S0200000_4(FeedComponentsRoot feedComponentsRoot, InterfaceC1659530tB6 interfaceC1659530tB6, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedComponentsRoot;
        this.l0 = interfaceC1659530tB6;
    }
}
