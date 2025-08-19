package kotlin.jvm.internal;

import O.O;
import X.AbstractC933230aHe;
import X.C062L;
import X.C0AG6;
import X.C0B36;
import X.C0HPG;
import X.C0M4N;
import X.C1162904a0;
import X.C1319820kLB;
import X.C1320370kM4;
import X.C1428350nAE;
import X.C1621630sBy;
import X.C2227308hI;
import X.C2359291HGy;
import X.C444680HPb;
import X.C922050Zzc;
import X.C925340a4v;
import X.C925390a50;
import X.C932400aGJ;
import X.C932530aGW;
import X.C933520aI7;
import X.C933550aIA;
import X.C933660aIL;
import X.C933760aIV;
import X.C939790aSE;
import X.C939830aSI;
import X.C939940aST;
import X.C945150aas;
import X.C947180ae9;
import X.C947280aeJ;
import X.C947290aeK;
import X.C947320aeN;
import X.C947720af1;
import X.C948380ag5;
import X.C948400ag7;
import X.C948820agn;
import X.C948840agp;
import X.C948920agx;
import X.C949010ah6;
import X.C949080ahD;
import X.C949110ahG;
import X.C950140aiv;
import X.C950320ajD;
import X.C950330ajE;
import X.C950360ajH;
import X.C950390ajK;
import X.C950980akH;
import X.C951510al8;
import X.C955810as4;
import X.InterfaceC23656098p;
import X.InterfaceC923820a2T;
import X.InterfaceC933700aIP;
import X.InterfaceC947170ae8;
import X.InterfaceC947210aeC;
import X.InterfaceC947220aeD;
import X.InterfaceC947230aeE;
import X.InterfaceC947270aeI;
import X.InterfaceC948580agP;
import X.InterfaceC949960aid;
import Y.AConsumerS109S0100000_22;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.collection.RenamedLruCache;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.data.GroupPhotoJumpDetail;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.base.model.user.CarouselItem;
import com.bytedance.android.live.base.model.user.MyLiveCarouselItem;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext;
import com.bytedance.android.live.broadcast.widget.PreviewMediaAlertWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.impl.processor.BaseFactorProcessor;
import com.bytedance.android.live.liveinteract.animator.AnimationListener$Start;
import com.bytedance.android.live.liveinteract.animator.AnimatorBuilder;
import com.bytedance.android.live.liveinteract.animator.LiveAnimator;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.profile.model.EnterExitStateType;
import com.bytedance.android.live.profile.ui.component.descriptioncomponent.ProfileMyLiveTopRightEntranceComponent;
import com.bytedance.android.live.room.api.view.SimpleIndicatorTextSwitcher2;
import com.bytedance.android.live.room.share.summersinging.GroupPhotoDialogFragment;
import com.bytedance.android.live.room.share.summersinging.GroupPhotoShareLayoutViewHolder;
import com.bytedance.android.live.strategy.api.CombinCharacterInfo;
import com.bytedance.android.live.strategy.api.CombineInfo;
import com.bytedance.android.live.v2.Bridge;
import com.bytedance.android.live.v2.StrategyDataModel;
import com.bytedance.android.livesdk.announce.SimpleAnnouncementInfo;
import com.bytedance.android.livesdk.chatroom.end.LiveEndTitleWidget;
import com.bytedance.android.livesdk.chatroom.model.EndingPageAnchorInfo;
import com.bytedance.android.livesdk.chatroom.model.EndingPageReservation;
import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.feedback.api.IFeedbackApi;
import com.bytedance.android.livesdk.feedback.service.FeedbackHideCode;
import com.bytedance.android.livesdk.feedback.service.LiveRoomPublicScreenFeedbackConfig;
import com.bytedance.android.livesdk.feedback.service.RoomLightFeedbackConfig;
import com.bytedance.android.livesdk.feedback.utils.FeedbackMonitor;
import com.bytedance.android.livesdk.floatview.NewVideoInnerFloatManager;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowView;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdk.message.model.FeedbackCardMessage;
import com.bytedance.android.livesdk.player.StreamControlManager;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.model.LiveBizWindowAbilityEnv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.base.VHWidgetManager;
import com.bytedance.livesdk.preview.widgets.AbsPlayerWidget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.rts.foundation.Promise;
import com.bytedance.salamander.endlive.LogClass;
import com.relax.relaxframework.AppTheme;
import com.relax.relaxframework.LayoutEvent;
import com.relax.relaxframework.NeedsChildrenLayoutInfoEvent;
import com.relax.relaxframework.NeedsChildrenLayoutInfoEventDetail;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.relaxframework.ScrollOrientation;
import com.relax.relaxframework.ScrollViewEventScroll;
import com.relax.relaxframework.TapEvent;
import com.relax.runtime.gen.GlobalState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.TopLiveFilterServiceImp;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.widget.roomback.promotioncard.LivePreviewRoomBackPromotionCardDataSource;
import com.ss.android.ugc.aweme.feed.widget.roomback.promotioncard.LivePreviewRoomBackPromotionCardWidget;
import com.ss.android.ugc.aweme.hotspot.list.HotSpotViewHolder;
import com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotVideoNumPresenter;
import com.ss.android.ugc.aweme.hotspot.ui.indicator.HotSpotVideoNumIndicatorView;
import com.ss.android.ugc.aweme.kiwi.redux.QReducerDelegate;
import com.ss.android.ugc.aweme.live.base.ICheckLiveStateService;
import com.ss.android.ugc.aweme.live.feedpage.LiveFeedHelper;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPerfOpt1;
import com.ss.android.ugc.aweme.ml.video.channel.card.holder.NormalVideoCardHolder;
import com.ss.android.ugc.aweme.ml.video.channel.card.holder.SpecialVideoCardHolder;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CardUIOpt;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.xsearch.livereplay.SearchLiveReplayCore;
import com.ss.android.ugc.aweme.xtab.newtab.middleware.LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1;
import com.ss.android.ugc.aweme.xtab.newtab.preload.viewholder.AbsLiveTabViewHolderPreloadProvider;
import com.ss.android.ugc.aweme.xtab.newtab.strategy.LiveTabRevisitLoadStrategyManager;
import com.ss.android.ugc.aweme.xtab.newtab.util.Status;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshMethod;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshType;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RequestSourceType;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.observers.LambdaObserver;
import io.reactivex.schedulers.Schedulers;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ALambdaS245S0300000_22 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS245S0300000_22(C939830aSI c939830aSI, C939830aSI c939830aSI2, C939790aSE c939790aSE, Ref.ObjectRef<LiveVSLog> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l2 = c939830aSI;
        this.l1 = c939830aSI2;
        this.l0 = c939790aSE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS245S0300000_22(C948380ag5 c948380ag5, C948380ag5 c948380ag52, Function0<Boolean> function0, InterfaceC948580agP interfaceC948580agP) {
        super(1);
        this.$t = interfaceC948580agP;
        this.l2 = c948380ag5;
        this.l1 = c948380ag52;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS245S0300000_22(C948840agp c948840agp, C948840agp<Object> c948840agp2, ScrollOrientation scrollOrientation, C948820agn<Object> c948820agn) {
        super(1);
        this.$t = c948820agn;
        this.l0 = c948840agp;
        this.l2 = c948840agp2;
        this.l1 = scrollOrientation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS245S0300000_22(C1319820kLB c1319820kLB, HotSpotVideoNumPresenter hotSpotVideoNumPresenter, HotSpotVideoNumIndicatorView hotSpotVideoNumIndicatorView, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1319820kLB;
        this.l2 = hotSpotVideoNumPresenter;
        this.l1 = hotSpotVideoNumIndicatorView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS245S0300000_22(FragmentActivity fragmentActivity, HotSearchItem hotSearchItem, C1320370kM4 c1320370kM4, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = hotSearchItem;
        this.l2 = c1320370kM4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS245S0300000_22(FragmentManager fragmentManager, GroupPhotoJumpDetail groupPhotoJumpDetail, DataCenter dataCenter, int i) {
        super(1);
        this.$t = i;
        this.l2 = fragmentManager;
        this.l1 = groupPhotoJumpDetail;
        this.l0 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS245S0300000_22(EnterExitStateType enterExitStateType, EnterExitStateType enterExitStateType2, Function1<? super C955810as4, Unit> function1, Ref.ObjectRef<Disposable> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l2 = enterExitStateType;
        this.l0 = enterExitStateType2;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS245S0300000_22(ProfileMyLiveTopRightEntranceComponent profileMyLiveTopRightEntranceComponent, NewProfileUser newProfileUser, MyLiveCarouselItem myLiveCarouselItem, int i) {
        super(1);
        this.$t = i;
        this.l2 = profileMyLiveTopRightEntranceComponent;
        this.l1 = newProfileUser;
        this.l0 = myLiveCarouselItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS245S0300000_22(CombineInfo combineInfo, CombineInfo combineInfo2, Map<String, Object> map, BaseFactorProcessor baseFactorProcessor) {
        super(1);
        this.$t = baseFactorProcessor;
        this.l1 = combineInfo;
        this.l0 = combineInfo2;
        this.l2 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS245S0300000_22(LiveEndTitleWidget liveEndTitleWidget, SimpleAnnouncementInfo simpleAnnouncementInfo, Boolean bool, int i) {
        super(1);
        this.$t = i;
        this.l2 = liveEndTitleWidget;
        this.l0 = simpleAnnouncementInfo;
        this.l1 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS245S0300000_22(LiveRoomPublicScreenFeedbackConfig liveRoomPublicScreenFeedbackConfig, FeedbackCard.FeedbackStatus feedbackStatus, FeedbackHideCode feedbackHideCode, int i) {
        super(1);
        this.$t = i;
        this.l2 = liveRoomPublicScreenFeedbackConfig;
        this.l1 = feedbackStatus;
        this.l0 = feedbackHideCode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS245S0300000_22(RoomLightFeedbackConfig roomLightFeedbackConfig, FeedbackCard.FeedbackStatus feedbackStatus, FeedbackHideCode feedbackHideCode, int i) {
        super(1);
        this.$t = i;
        this.l2 = roomLightFeedbackConfig;
        this.l1 = feedbackStatus;
        this.l0 = feedbackHideCode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS245S0300000_22(RoomLightFeedbackConfig roomLightFeedbackConfig, FeedbackCardMessage feedbackCardMessage, Long l, int i) {
        super(1);
        this.$t = i;
        this.l2 = roomLightFeedbackConfig;
        this.l0 = feedbackCardMessage;
        this.l1 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS245S0300000_22(NewVideoInnerFloatManager newVideoInnerFloatManager, FrameLayout frameLayout, InnerContextEntity innerContextEntity, int i) {
        super(1);
        this.$t = i;
        this.l2 = newVideoInnerFloatManager;
        this.l0 = frameLayout;
        this.l1 = innerContextEntity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS245S0300000_22(VHWidgetManager vHWidgetManager, Room room, VHWidget vHWidget, int i) {
        super(1);
        this.$t = i;
        this.l2 = vHWidgetManager;
        this.l0 = room;
        this.l1 = vHWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS245S0300000_22(AbsPlayerWidget absPlayerWidget, LiveRequest liveRequest, ILivePlayerClient iLivePlayerClient, int i) {
        super(1);
        this.$t = i;
        this.l2 = absPlayerWidget;
        this.l1 = liveRequest;
        this.l0 = iLivePlayerClient;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS245S0300000_22(ScrollOrientation scrollOrientation, ScrollOrientation scrollOrientation2, C948840agp<Object> c948840agp, C949010ah6 c949010ah6) {
        super(1);
        this.$t = c949010ah6;
        this.l2 = scrollOrientation;
        this.l0 = scrollOrientation2;
        this.l1 = c948840agp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS245S0300000_22(Aweme aweme, Aweme aweme2, Iterator<? extends Aweme> it, TopLiveFilterServiceImp topLiveFilterServiceImp) {
        super(1);
        this.$t = topLiveFilterServiceImp;
        this.l1 = aweme;
        this.l0 = aweme2;
        this.l2 = it;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS245S0300000_22(QReducerDelegate qReducerDelegate, QReducerDelegate<State, TargetAction> qReducerDelegate2, C0M4N c0m4n, State state) {
        super(1);
        this.$t = state;
        this.l2 = qReducerDelegate;
        this.l1 = qReducerDelegate2;
        this.l0 = c0m4n;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS245S0300000_22(LiveFeedHelper liveFeedHelper, C0AG6 c0ag6, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l2 = liveFeedHelper;
        this.l1 = c0ag6;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS245S0300000_22(LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1 liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1, C0M4N c0m4n, C933520aI7 c933520aI7, int i) {
        super(1);
        this.$t = i;
        this.l2 = liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1;
        this.l1 = c0m4n;
        this.l0 = c933520aI7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS245S0300000_22(LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1 liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1, LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1 liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$12, C933520aI7 c933520aI7, Function3<? super RequestSourceType, ? super Boolean, ? super Boolean, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l2 = liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1;
        this.l0 = liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$12;
        this.l1 = c933520aI7;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS245S0300000_22(java.lang.ref.WeakReference r3, java.lang.ref.WeakReference<X.C947290aeK> r4, kotlin.jvm.functions.Function0<java.lang.Boolean> r5, kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function1<? super java.lang.Boolean, java.lang.Boolean>, kotlin.Unit> r6) {
        /*
            r2 = this;
            r2.$t = r6
            int r6 = 25 - r6
            if (r6 == 0) goto L12
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r1.l2 = r5
            r0 = 1
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.l0 = r3
            r1.l2 = r4
            r1.l1 = r5
            r0 = 1
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS245S0300000_22.<init>(java.lang.ref.WeakReference, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS245S0300000_22(Map map, Map<String, String> map2, Ref.LongRef longRef, Map<String, String> map3) {
        super(1);
        this.$t = map3;
        this.l2 = map;
        this.l1 = map2;
        this.l0 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS245S0300000_22(Map map, Map<String, Object> map2, Ref.LongRef longRef, Function3<? super StrategyDataModel, ? super Boolean, ? super Map<String, Object>, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l2 = map;
        this.l1 = map2;
        this.l0 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS245S0300000_22(Function0 function0, Function0<Unit> function02, StartLiveVisibilityContext startLiveVisibilityContext, Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l0 = function0;
        this.l2 = function02;
        this.l1 = startLiveVisibilityContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS245S0300000_22(Function0 function0, Function0<Unit> function02, StreamControlManager streamControlManager, C062L c062l) {
        super(1);
        this.$t = c062l;
        this.l0 = function0;
        this.l2 = function02;
        this.l1 = streamControlManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS245S0300000_22(Function0 function0, Function0<Unit> function02, AbsLiveTabViewHolderPreloadProvider absLiveTabViewHolderPreloadProvider, LambdaObserver<Object> lambdaObserver) {
        super(1);
        this.$t = lambdaObserver;
        this.l0 = function0;
        this.l2 = function02;
        this.l1 = absLiveTabViewHolderPreloadProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS245S0300000_22(Function1 function1, Function1<? super String, Unit> function12, Function0<Unit> function0, GroupPhotoShareLayoutViewHolder groupPhotoShareLayoutViewHolder) {
        super(1);
        this.$t = groupPhotoShareLayoutViewHolder;
        this.l1 = function1;
        this.l0 = function12;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS245S0300000_22(Function1 function1, Function1<? super Function1<? super C949080ahD, C949080ahD>, Unit> function12, Function0<? extends AppTheme> function0, Function1<? super Function1<? super AppTheme, ? extends AppTheme>, Unit> function13) {
        super(1);
        this.$t = function13;
        this.l0 = function1;
        this.l2 = function12;
        this.l1 = function0;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS245S0300000_22(kotlin.jvm.internal.Ref.BooleanRef r3, kotlin.jvm.internal.Ref.BooleanRef r4, com.bytedance.android.live.broadcast.widget.PreviewMediaAlertWidget r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            int r6 = 6 - r6
            if (r6 == 0) goto L12
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r1.l2 = r5
            r0 = 1
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r1.l2 = r5
            r0 = 1
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS245S0300000_22.<init>(kotlin.jvm.internal.Ref$BooleanRef, kotlin.jvm.internal.Ref$BooleanRef, com.bytedance.android.live.broadcast.widget.PreviewMediaAlertWidget, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS245S0300000_22(Ref.IntRef intRef, Ref.IntRef intRef2, Ref.ObjectRef<Function0<Unit>> objectRef, Function1<? super String, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = intRef;
        this.l0 = intRef2;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS245S0300000_22(JSONObject jSONObject, LivePreviewRoomBackPromotionCardWidget livePreviewRoomBackPromotionCardWidget, Long l, int i) {
        super(1);
        this.$t = i;
        this.l0 = jSONObject;
        this.l2 = livePreviewRoomBackPromotionCardWidget;
        this.l1 = l;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) throws Throwable {
        Class<? extends VHWidget> clazz = (Class) obj;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        VHWidgetManager vHWidgetManager = (VHWidgetManager) aLambdaS245S0300000_22.l2;
        VHWidget vHWidgetZV = vHWidgetManager.zV(clazz);
        vHWidgetZV.h = (VHWidget) aLambdaS245S0300000_22.l1;
        vHWidgetManager.BV(vHWidgetZV, null, (Room) aLambdaS245S0300000_22.l0);
        return vHWidgetZV;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        InterfaceC23656098p targetAction = (InterfaceC23656098p) obj;
        Intrinsics.checkNotNullParameter(targetAction, "targetAction");
        return ((QReducerDelegate) aLambdaS245S0300000_22.l2).LIZ.LIZIZ((C0M4N) aLambdaS245S0300000_22.l1, aLambdaS245S0300000_22.l0, targetAction);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        AbstractC933230aHe eachComponent = (AbstractC933230aHe) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.LJIIJJI((LayoutInflater) aLambdaS245S0300000_22.l1, (ViewGroup) aLambdaS245S0300000_22.l2, (Bundle) aLambdaS245S0300000_22.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        FragmentManager fragmentManager;
        C951510al8 c951510al8 = (C951510al8) obj;
        if (c951510al8 != null && ((c951510al8.LIZ != null || !new SSettingKey<Boolean>() { // from class: X.0Or4
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) && (fragmentManager = (FragmentManager) aLambdaS245S0300000_22.l2) != null)) {
            GroupPhotoJumpDetail groupPhotoDetail = (GroupPhotoJumpDetail) aLambdaS245S0300000_22.l1;
            DataCenter dataCenter = (DataCenter) aLambdaS245S0300000_22.l0;
            GroupPhotoDialogFragment.Companion.getClass();
            Intrinsics.checkNotNullParameter(groupPhotoDetail, "groupPhotoDetail");
            new GroupPhotoDialogFragment(groupPhotoDetail, dataCenter, c951510al8).show(fragmentManager, "GroupPhotoDialogFragment");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        String str = (String) obj;
        if (str != null && str.length() > 0) {
            Function1 function1 = (Function1) aLambdaS245S0300000_22.l1;
            if (function1 != null) {
                function1.invoke(str);
            }
        } else {
            ALogger.e("GroupPhotoShareLayoutViewHolder", "save bitmap error, url is null or empty");
            ToastUtil.centerToast(R.string.__res_0x7f11999e);
            Function0 function0 = (Function0) aLambdaS245S0300000_22.l0;
            if (function0 != null) {
                function0.invoke();
            }
        }
        Disposable disposable = ((GroupPhotoShareLayoutViewHolder) aLambdaS245S0300000_22.l2).LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        ((GroupPhotoShareLayoutViewHolder) aLambdaS245S0300000_22.l2).LIZJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        boolean z;
        GlobalState res = (GlobalState) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        ((Function1) aLambdaS245S0300000_22.l0).invoke(new ALambdaS906S0100000_22(res, 328));
        if (((Function0) aLambdaS245S0300000_22.l2).invoke() == AppTheme.Dark) {
            z = true;
        } else {
            z = false;
        }
        if (res.getNightMode() != z) {
            ((Function1) aLambdaS245S0300000_22.l1).invoke(new ALambdaS906S0100000_22(res, 329));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        UserLiveStatus status = (UserLiveStatus) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        if (status.getLiveStatus() == ICheckLiveStateService.DistributionStatus.LIVING_OFF.getValue()) {
            ((LiveFeedHelper) aLambdaS245S0300000_22.l2).LIZLLL((C0AG6) aLambdaS245S0300000_22.l1, (Aweme) aLambdaS245S0300000_22.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function0) aLambdaS245S0300000_22.l0).invoke();
        return Boolean.valueOf(((AbsLiveTabViewHolderPreloadProvider) aLambdaS245S0300000_22.l2).b.remove((LambdaObserver) aLambdaS245S0300000_22.l1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        Throwable th = (Throwable) obj;
        ToastUtil.centerToast("设置失败，请重新提交");
        ((Function0) aLambdaS245S0300000_22.l0).invoke();
        StartLiveVisibilityContext startLiveVisibilityContext = (StartLiveVisibilityContext) aLambdaS245S0300000_22.l2;
        String str = (String) ((Ref.ObjectRef) aLambdaS245S0300000_22.l1).element;
        Intrinsics.checkNotNull(th);
        Integer numValueOf = Integer.valueOf(C1428350nAE.LIZ(th));
        startLiveVisibilityContext.getClass();
        StartLiveVisibilityContext.Hl1(1, numValueOf, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        boolean z;
        C945150aas it = (C945150aas) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS245S0300000_22.l0;
        Ref.BooleanRef booleanRef2 = (Ref.BooleanRef) aLambdaS245S0300000_22.l1;
        PreviewMediaAlertWidget previewMediaAlertWidget = (PreviewMediaAlertWidget) aLambdaS245S0300000_22.l2;
        KProperty<Object>[] kPropertyArr = PreviewMediaAlertWidget.f5688t;
        if (it.LIZJ != null) {
            z = true;
        } else {
            z = false;
        }
        booleanRef.element = z;
        PreviewMediaAlertWidget.Ah(booleanRef2, booleanRef, previewMediaAlertWidget);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        boolean z;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS245S0300000_22.l1;
        Ref.BooleanRef booleanRef2 = (Ref.BooleanRef) aLambdaS245S0300000_22.l0;
        PreviewMediaAlertWidget previewMediaAlertWidget = (PreviewMediaAlertWidget) aLambdaS245S0300000_22.l2;
        KProperty<Object>[] kPropertyArr = PreviewMediaAlertWidget.f5688t;
        if (it.length() >= 5) {
            z = true;
        } else {
            z = false;
        }
        booleanRef.element = z;
        PreviewMediaAlertWidget.Ah(booleanRef, booleanRef2, previewMediaAlertWidget);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        C955810as4 c955810as4 = (C955810as4) obj;
        if (c955810as4 != null && c955810as4.LIZ.ordinal() >= ((EnterExitStateType) aLambdaS245S0300000_22.l2).ordinal()) {
            ((Function1) aLambdaS245S0300000_22.l0).invoke(c955810as4);
            Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS245S0300000_22.l1).element;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        CarouselItem carouselItem;
        int measureMaxWidth;
        int iIntValue = ((Number) obj).intValue();
        ProfileMyLiveTopRightEntranceComponent profileMyLiveTopRightEntranceComponent = (ProfileMyLiveTopRightEntranceComponent) aLambdaS245S0300000_22.l2;
        final SimpleIndicatorTextSwitcher2 simpleIndicatorTextSwitcher2 = profileMyLiveTopRightEntranceComponent.LIZLLL;
        if (!profileMyLiveTopRightEntranceComponent.LJI) {
            profileMyLiveTopRightEntranceComponent.LJI = true;
            if (simpleIndicatorTextSwitcher2 != null && (measureMaxWidth = simpleIndicatorTextSwitcher2.getMeasureMaxWidth()) >= 0) {
                AnimatorBuilder animatorBuilderLIZ = LiveAnimator.LIZ(simpleIndicatorTextSwitcher2);
                animatorBuilderLIZ.LJFF(0.0f, measureMaxWidth);
                animatorBuilderLIZ.onStart(new AnimationListener$Start() { // from class: X.0aru
                    @Override // com.bytedance.android.live.liveinteract.animator.AnimationListener$Start
                    public final void onStart() {
                        SimpleIndicatorTextSwitcher2 simpleIndicatorTextSwitcher22 = simpleIndicatorTextSwitcher2;
                        if (simpleIndicatorTextSwitcher22 != null) {
                            UtilityKotlinExtentionsKt.LJIL(simpleIndicatorTextSwitcher22);
                        }
                    }
                });
                animatorBuilderLIZ.LIZ.LIZIZ = 300L;
                animatorBuilderLIZ.LJ();
            }
        }
        ProfileMyLiveTopRightEntranceComponent profileMyLiveTopRightEntranceComponent2 = (ProfileMyLiveTopRightEntranceComponent) aLambdaS245S0300000_22.l2;
        String idStr = ((NewProfileUser) aLambdaS245S0300000_22.l1).baseProfileInfo.getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
        List<CarouselItem> list = ((MyLiveCarouselItem) aLambdaS245S0300000_22.l0).items;
        if (list != null) {
            carouselItem = (CarouselItem) C950980akH.LJI(iIntValue, list);
        } else {
            carouselItem = null;
        }
        profileMyLiveTopRightEntranceComponent2.LJIIL(idStr, carouselItem);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$13(kotlin.jvm.internal.ALambdaS245S0300000_22 r2, java.lang.Object r3) {
        /*
            X.0aiU r3 = (X.C949870aiU) r3
            java.lang.String r0 = "res"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int r0 = r3.LIZ
            if (r0 == 0) goto L2a
            X.0aiT r0 = r3.LIZIZ
            if (r0 == 0) goto L2a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r0.LIZJ
            if (r0 == 0) goto L2a
            java.lang.Object r1 = r2.l1
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            X.0aiT r0 = r3.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r0.LIZJ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.invoke(r0)
        L27:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2a:
            java.lang.Object r1 = r2.l2
            kotlin.jvm.internal.Ref$IntRef r1 = (kotlin.jvm.internal.Ref.IntRef) r1
            int r0 = r1.element
            int r0 = r0 + (-1)
            r1.element = r0
            java.lang.Object r0 = r2.l0
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            T r0 = r0.element
            if (r0 != 0) goto L46
            java.lang.String r0 = "attempt"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        L42:
            r0.invoke()
            goto L27
        L46:
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS245S0300000_22.invoke$13(kotlin.jvm.internal.ALambdaS245S0300000_22, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) throws IOException {
        String str = (String) obj;
        if (str == null) {
            str = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[strategy-center] local strategy_hash is: ");
        sb.append(str);
        Bridge.LIZJ(StringBuilderCache.release(sb));
        C950360ajH.LJ((Map) aLambdaS245S0300000_22.l2, "strategy_hash", str);
        ((Ref.LongRef) aLambdaS245S0300000_22.l1).element = System.currentTimeMillis();
        Map map = (Map) aLambdaS245S0300000_22.l0;
        String str2 = "https://live-ueo.bytedance.net";
        if (!Intrinsics.areEqual("prod", "boe") && !Intrinsics.areEqual("prod", "ppe")) {
            str2 = "https://webcast.amemv.com";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str2);
        sb2.append("/webcast/strategy/setting/absdk/");
        return new Promise(new ALambdaS959S0100000_22(new C950390ajK(Boolean.TRUE, StringBuilderCache.release(sb2), "GET", null, null, map, 8152), 11));
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        int i;
        LiveEndTitleWidget liveEndTitleWidget = (LiveEndTitleWidget) aLambdaS245S0300000_22.l2;
        if (liveEndTitleWidget.context != null && liveEndTitleWidget.isAlive()) {
            SimpleAnnouncementInfo simpleAnnouncementInfo = (SimpleAnnouncementInfo) aLambdaS245S0300000_22.l0;
            boolean z = !simpleAnnouncementInfo.subscribed;
            simpleAnnouncementInfo.subscribed = z;
            LiveEndTitleWidget liveEndTitleWidget2 = (LiveEndTitleWidget) aLambdaS245S0300000_22.l2;
            liveEndTitleWidget2.getClass();
            if (z) {
                i = R.drawable.__res_0x7f0868a4;
            } else {
                i = R.drawable.__res_0x7f0868a7;
            }
            ImageView imageView = liveEndTitleWidget2.R;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("announcementSubscribeIv");
                imageView = null;
            }
            imageView.setImageDrawable(C1621630sBy.LJIIJJI(i));
            if (((SimpleAnnouncementInfo) aLambdaS245S0300000_22.l0).subscribed) {
                ((LiveEndTitleWidget) aLambdaS245S0300000_22.l2).Ah("livesdk_live_announce_card_click_success");
                ((Boolean) aLambdaS245S0300000_22.l1).booleanValue();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        FeedbackCard it = (FeedbackCard) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
        monitor.LIZ = "LiveRoomPublicScreenFeedbackConfig";
        monitor.LIZJ("remove feedback data and call dismissFeedbackWithAnim");
        monitor.LIZ(Long.valueOf(((LiveRoomPublicScreenFeedbackConfig) aLambdaS245S0300000_22.l2).LIZIZ.LIZ), "roomId");
        monitor.LIZ(((FeedbackCard.FeedbackStatus) aLambdaS245S0300000_22.l1).name(), "status");
        monitor.LIZLLL();
        ((LiveRoomPublicScreenFeedbackConfig) aLambdaS245S0300000_22.l2).LIZ.UJ((FeedbackHideCode) aLambdaS245S0300000_22.l0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove feedback ");
        sb.append(((LiveRoomPublicScreenFeedbackConfig) aLambdaS245S0300000_22.l2).LIZIZ.LIZ);
        ALogger.d("LiveRoomPublicScreenFeedbackConfig", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
        monitor.LIZ = "RoomLightFeedbackConfig";
        monitor.LIZJ("收到问卷消息，请求问卷数据");
        monitor.LIZ(Long.valueOf(((RoomLightFeedbackConfig) aLambdaS245S0300000_22.l2).LIZIZ.LIZ), "roomId");
        monitor.LIZLLL();
        ((RoomLightFeedbackConfig) aLambdaS245S0300000_22.l2).LJ.add(((IFeedbackApi) LiveClient.get().getService(IFeedbackApi.class)).getLiveRoomFeedbackCard(((FeedbackCardMessage) aLambdaS245S0300000_22.l0).a, ((Long) aLambdaS245S0300000_22.l1).longValue()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22((RoomLightFeedbackConfig) aLambdaS245S0300000_22.l2, (Long) aLambdaS245S0300000_22.l1, 48), 92), new AConsumerS109S0100000_22((Function1) AFLambdaS355S0000000_3.get$arr$(465), 92)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS245S0300000_22 r4, java.lang.Object r5) {
        /*
            X.0aiU r5 = (X.C949870aiU) r5
            java.lang.String r0 = "res"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r1 = r4.l0
            kotlin.jvm.internal.Ref$BooleanRef r1 = (kotlin.jvm.internal.Ref.BooleanRef) r1
            r0 = 0
            r1.element = r0
            java.lang.Class<com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData> r1 = com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData.class
            X.0aiT r0 = r5.LIZIZ
            if (r0 == 0) goto L54
            java.lang.String r0 = r0.LIZJ
        L16:
            java.util.Map r3 = X.C950530ajY.LJI(r1, r0)
            java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3
            java.lang.String r2 = "data"
            java.lang.Object r0 = r3.get(r2)
            if (r0 == 0) goto L4a
            java.lang.String r0 = "status_code"
            java.lang.Object r1 = r3.get(r0)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r0 = r1.intValue()
            if (r0 != 0) goto L4a
            java.lang.Object r2 = r3.get(r2)
            java.lang.Object r1 = r4.l2
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Any"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            r1.invoke(r2)
        L47:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4a:
            java.lang.Object r1 = r4.l1
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.String r0 = "fetch fail"
            r1.invoke(r0)
            goto L47
        L54:
            r0 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS245S0300000_22.invoke$2(kotlin.jvm.internal.ALambdaS245S0300000_22, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        FeedItem it = (FeedItem) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
        monitor.LIZ = "RoomLightFeedbackConfig";
        monitor.LIZJ("remove feedback data and call dismissFeedbackWithAnim");
        monitor.LIZ(Long.valueOf(((RoomLightFeedbackConfig) aLambdaS245S0300000_22.l2).LIZIZ.LIZ), "roomId");
        monitor.LIZ(((FeedbackCard.FeedbackStatus) aLambdaS245S0300000_22.l1).name(), "status");
        monitor.LIZLLL();
        ((RoomLightFeedbackConfig) aLambdaS245S0300000_22.l2).LIZ.UJ((FeedbackHideCode) aLambdaS245S0300000_22.l0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove feedback ");
        sb.append(((RoomLightFeedbackConfig) aLambdaS245S0300000_22.l2).LIZIZ.LIZ);
        ALogger.d("RoomLightFeedbackConfig", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        LifecycleOwner owner = (LifecycleOwner) obj;
        Intrinsics.checkNotNullParameter(owner, "owner");
        ((AbsPlayerWidget) aLambdaS245S0300000_22.l2).Bj(owner);
        AbsPlayerWidget absPlayerWidget = (AbsPlayerWidget) aLambdaS245S0300000_22.l2;
        absPlayerWidget.getClass();
        absPlayerWidget.F = AbsPlayerWidget.ej();
        LiveRequest liveRequest = (LiveRequest) aLambdaS245S0300000_22.l1;
        int i = ((AbsPlayerWidget) aLambdaS245S0300000_22.l2).F;
        liveRequest.LJJI = i;
        if (i > 1) {
            ((ILivePlayerClient) aLambdaS245S0300000_22.l0).gyroEnable(false);
            ((ILivePlayerClient) aLambdaS245S0300000_22.l0).setGyroStatusInitial(2);
        }
        if (((AbsPlayerWidget) aLambdaS245S0300000_22.l2).F >= 3) {
            ((ILivePlayerClient) aLambdaS245S0300000_22.l0).disableVrRenderForStrategy();
            ((ILivePlayerClient) aLambdaS245S0300000_22.l0).toggleVr(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        double scrollTop;
        ScrollViewEventScroll e = (ScrollViewEventScroll) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        Function1<? super Integer, Unit> function1 = ((C948840agp) aLambdaS245S0300000_22.l0).LIZ;
        if (((ScrollOrientation) aLambdaS245S0300000_22.l2) == ScrollOrientation.Horizontal) {
            scrollTop = e.getDetail().getScrollLeft();
        } else {
            scrollTop = e.getDetail().getScrollTop();
        }
        InterfaceC949960aid interfaceC949960aid = RelaxFrameworkKt.LIZ;
        int i = C949110ahG.LIZ;
        function1.invoke(Integer.valueOf((int) Math.rint(scrollTop)));
        Function1<? super ScrollViewEventScroll, Unit> function12 = ((C948820agn) aLambdaS245S0300000_22.l1).LJII;
        if (function12 != null) {
            function12.invoke(e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        double height;
        LayoutEvent e = (LayoutEvent) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        Function1<? super Integer, Unit> function1 = ((C948840agp) aLambdaS245S0300000_22.l0).LIZIZ;
        if (((ScrollOrientation) aLambdaS245S0300000_22.l1) == ScrollOrientation.Horizontal) {
            height = e.getDetail().getWidth();
        } else {
            height = e.getDetail().getHeight();
        }
        InterfaceC949960aid interfaceC949960aid = RelaxFrameworkKt.LIZ;
        int i = C949110ahG.LIZ;
        function1.invoke(Integer.valueOf((int) Math.rint(height)));
        ((Function1) aLambdaS245S0300000_22.l2).invoke(new ALambdaS495S0200000_22((ScrollOrientation) aLambdaS245S0300000_22.l1, e, 73));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        ArrayList<Double> height;
        NeedsChildrenLayoutInfoEvent e = (NeedsChildrenLayoutInfoEvent) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        ScrollOrientation scrollOrientation = (ScrollOrientation) aLambdaS245S0300000_22.l2;
        ScrollOrientation scrollOrientation2 = ScrollOrientation.Horizontal;
        NeedsChildrenLayoutInfoEventDetail detail = e.getDetail();
        if (scrollOrientation == scrollOrientation2) {
            height = detail.getWidth();
        } else {
            height = detail.getHeight();
        }
        int i = 0;
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(new Integer[0]);
        C949010ah6 c949010ah6 = (C949010ah6) aLambdaS245S0300000_22.l1;
        while (true) {
            IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
            int iLJ = C948920agx.LJ(height);
            Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
            if (i < iLJ) {
                Double d = height.get(c949010ah6.LIZIZ.invoke(Integer.valueOf(i)).intValue());
                Intrinsics.checkNotNullExpressionValue(d, "sizes[Int32.toInt(onscre…mentIndexByItemIndex(i))]");
                double dDoubleValue = d.doubleValue();
                InterfaceC949960aid interfaceC949960aid = RelaxFrameworkKt.LIZ;
                int i2 = C949110ahG.LIZ;
                C948920agx.LJIIJ(Integer.valueOf((int) Math.rint(dDoubleValue)), arrayListLJIIJJI);
                i++;
            } else {
                ((C948840agp) aLambdaS245S0300000_22.l0).LIZLLL.invoke(arrayListLJIIJJI);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS245S0300000_22 r4, java.lang.Object r5) {
        /*
            X.0aiU r5 = (X.C949870aiU) r5
            java.lang.String r0 = "res"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r1 = r4.l0
            kotlin.jvm.internal.Ref$BooleanRef r1 = (kotlin.jvm.internal.Ref.BooleanRef) r1
            r0 = 0
            r1.element = r0
            java.lang.Class<com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAudienceData> r1 = com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAudienceData.class
            X.0aiT r0 = r5.LIZIZ
            if (r0 == 0) goto L54
            java.lang.String r0 = r0.LIZJ
        L16:
            java.util.Map r3 = X.C950530ajY.LJI(r1, r0)
            java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3
            java.lang.String r2 = "data"
            java.lang.Object r0 = r3.get(r2)
            if (r0 == 0) goto L4a
            java.lang.String r0 = "status_code"
            java.lang.Object r1 = r3.get(r0)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r0 = r1.intValue()
            if (r0 != 0) goto L4a
            java.lang.Object r2 = r3.get(r2)
            java.lang.Object r1 = r4.l2
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Any"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            r1.invoke(r2)
        L47:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4a:
            java.lang.Object r1 = r4.l1
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.String r0 = "fetch fail"
            r1.invoke(r0)
            goto L47
        L54:
            r0 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS245S0300000_22.invoke$3(kotlin.jvm.internal.ALambdaS245S0300000_22, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        AwemeSplashInfo splashInfo;
        UserLiveStatus it = (UserLiveStatus) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ((Aweme) aLambdaS245S0300000_22.l1);
            if (awemeRawAdLIZIZ != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null) {
                splashInfo.hasUpdateLiving = true;
            }
            long jLIZJ = it.LIZJ();
            if (jLIZJ <= 0) {
                ((Iterator) aLambdaS245S0300000_22.l0).remove();
                SplashAdLogger.PICK.d("TopLiveFilterServiceImp", O.C("remove toplive id ", ((Aweme) aLambdaS245S0300000_22.l1).getAid()));
                ((TopLiveFilterServiceImp) aLambdaS245S0300000_22.l2).LIZIZ((Aweme) aLambdaS245S0300000_22.l1, ProfileManager.VERSION);
            } else {
                User author = ((Aweme) aLambdaS245S0300000_22.l1).getAuthor();
                if (author != null) {
                    author.roomId = jLIZJ;
                }
                SplashAdLogger.PICK.d("TopLiveFilterServiceImp", O.C("keep toplive id ", ((Aweme) aLambdaS245S0300000_22.l1).getAid()));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.TopLiveFilterServiceImp$filter$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        String requestId;
        C925340a4v c925340a4v = (C925340a4v) obj;
        long jOptLong = ((JSONObject) aLambdaS245S0300000_22.l0).optLong("valid_ts");
        c925340a4v.LJ = ((JSONObject) aLambdaS245S0300000_22.l0).optInt("enter_inner_channel");
        c925340a4v.LIZLLL = jOptLong;
        Aweme aweme = ((LivePreviewRoomBackPromotionCardWidget) aLambdaS245S0300000_22.l2).p;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        c925340a4v.LJFF = requestId;
        c925340a4v.LJI = ((LivePreviewRoomBackPromotionCardWidget) aLambdaS245S0300000_22.l2).Eh().n;
        Lazy lazy = LivePreviewRoomBackPromotionCardDataSource.LIZ;
        ((RenamedLruCache) LivePreviewRoomBackPromotionCardDataSource.LIZ.getValue()).put(Long.valueOf(((Long) aLambdaS245S0300000_22.l1).longValue()), c925340a4v);
        C922050Zzc unRecyclableData = ((LivePreviewRoomBackPromotionCardWidget) aLambdaS245S0300000_22.l2).getUnRecyclableData();
        if (unRecyclableData == null || !Intrinsics.areEqual(unRecyclableData.LJIIJJI, Boolean.TRUE)) {
            LivePreviewRoomBackPromotionCardWidget livePreviewRoomBackPromotionCardWidget = (LivePreviewRoomBackPromotionCardWidget) aLambdaS245S0300000_22.l2;
            livePreviewRoomBackPromotionCardWidget.getClass();
            C925390a50.LIZIZ(livePreviewRoomBackPromotionCardWidget, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS245S0300000_22 r5, java.lang.Object r6) {
        /*
            X.0aiU r6 = (X.C949870aiU) r6
            java.lang.String r0 = "res"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r1 = r5.l0
            kotlin.jvm.internal.Ref$BooleanRef r1 = (kotlin.jvm.internal.Ref.BooleanRef) r1
            r0 = 0
            r1.element = r0
            java.lang.Class<com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData> r1 = com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData.class
            X.0aiT r0 = r6.LIZIZ
            if (r0 == 0) goto L5b
            java.lang.String r0 = r0.LIZJ
        L16:
            java.util.Map r4 = X.C950530ajY.LJI(r1, r0)
            java.util.LinkedHashMap r4 = (java.util.LinkedHashMap) r4
            java.lang.String r3 = "data"
            java.lang.Object r0 = r4.get(r3)
            java.lang.String r2 = "data invalid"
            if (r0 == 0) goto L53
            java.lang.String r0 = "status_code"
            java.lang.Object r1 = r4.get(r0)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r0 = r1.intValue()
            if (r0 != 0) goto L53
            java.lang.Object r1 = r4.get(r3)
            if (r1 != 0) goto L46
            java.lang.Object r0 = r5.l1
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r0.invoke(r2)
        L46:
            java.lang.Object r0 = r5.l2
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0.invoke(r1)
        L50:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L53:
            java.lang.Object r0 = r5.l1
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r0.invoke(r2)
            goto L50
        L5b:
            r0 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS245S0300000_22.invoke$4(kotlin.jvm.internal.ALambdaS245S0300000_22, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        Map mutableMap;
        Bundle it = (Bundle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Map map = (Map) aLambdaS245S0300000_22.l1;
        if (map != null) {
            mutableMap = MapsKt__MapsKt.toMutableMap(map);
            if (mutableMap != null) {
                mutableMap.put("live.intent.extra.LOG_PB", ((Map) aLambdaS245S0300000_22.l1).get("log_pb"));
                mutableMap.put("live.intent.extra.REQUEST_ID", ((Map) aLambdaS245S0300000_22.l1).get("request_id"));
            }
        } else {
            mutableMap = null;
        }
        ((SearchLiveReplayCore) aLambdaS245S0300000_22.l2).getClass();
        SearchLiveReplayCore.LJIIJ(it, mutableMap);
        SearchLiveReplayCore searchLiveReplayCore = (SearchLiveReplayCore) aLambdaS245S0300000_22.l2;
        Map map2 = (Map) aLambdaS245S0300000_22.l0;
        searchLiveReplayCore.getClass();
        SearchLiveReplayCore.LJIIJ(it, map2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        RefreshMethod refreshMethod;
        RefreshType refreshType;
        RefreshType refreshType2;
        Exception it = (Exception) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C932530aGW.LIZLLL(((LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1) aLambdaS245S0300000_22.l2).LIZ, "doRefresh failed  ", it);
        C0M4N c0m4n = (C0M4N) aLambdaS245S0300000_22.l1;
        C933520aI7 c933520aI7 = (C933520aI7) aLambdaS245S0300000_22.l0;
        RefreshMethod refreshMethod2 = null;
        if (c933520aI7 != null) {
            refreshMethod = c933520aI7.LIZ;
            refreshType = c933520aI7.LIZIZ;
        } else {
            refreshMethod = null;
            refreshType = null;
        }
        c0m4n.wM(new C933660aIL(false, refreshMethod, refreshType));
        ((C0M4N) aLambdaS245S0300000_22.l1).wM(new C933760aIV());
        C933520aI7 c933520aI72 = (C933520aI7) aLambdaS245S0300000_22.l0;
        if (c933520aI72 != null) {
            refreshType2 = c933520aI72.LIZIZ;
        } else {
            refreshType2 = null;
        }
        if (refreshType2 == RefreshType.FULL) {
            C933550aIA.LIZ.getClass();
            if (c933520aI72 != null) {
                refreshMethod2 = c933520aI72.LIZ;
            }
            if (refreshMethod2 == RefreshMethod.REFRESH_AUTO) {
                C933550aIA.LJIL = C444680HPb.LIZ(2, it);
                C933550aIA.LJJI = Status.DATA_ERROR;
            }
        }
        InterfaceC933700aIP interfaceC933700aIPLIZ = ((LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1) aLambdaS245S0300000_22.l2).LJ().LIZ((C933520aI7) aLambdaS245S0300000_22.l0);
        if (interfaceC933700aIPLIZ != null) {
            interfaceC933700aIPLIZ.LIZJ(it);
        }
        C932400aGJ.LIZ.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        Exception it = (Exception) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C932530aGW.LIZLLL(((LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1) aLambdaS245S0300000_22.l2).LIZ, "doRefresh split revisit failed  ", it);
        C933550aIA c933550aIA = C933550aIA.LIZ;
        C933520aI7 c933520aI7 = (C933520aI7) aLambdaS245S0300000_22.l0;
        c933550aIA.getClass();
        C933550aIA.LIZIZ(c933520aI7, it);
        InterfaceC933700aIP interfaceC933700aIPLIZ = ((LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1) aLambdaS245S0300000_22.l2).LJ().LIZ((C933520aI7) aLambdaS245S0300000_22.l0);
        if (interfaceC933700aIPLIZ != null) {
            interfaceC933700aIPLIZ.LIZJ(it);
        }
        LiveTabRevisitLoadStrategyManager.LJ.LIZIZ = false;
        Function3 function3 = (Function3) aLambdaS245S0300000_22.l1;
        RequestSourceType requestSourceType = RequestSourceType.SPLIT_REVISIT;
        Boolean bool = Boolean.TRUE;
        function3.invoke(requestSourceType, bool, bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        String secAnchorId;
        String actionType = (String) obj;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (((Ref.BooleanRef) aLambdaS245S0300000_22.l0).element && Intrinsics.areEqual(actionType, "draw")) {
            ((Ref.BooleanRef) aLambdaS245S0300000_22.l0).element = false;
        } else {
            InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS245S0300000_22.l1;
            String str = "";
            if (interfaceC948580agP == null || (secAnchorId = interfaceC948580agP.getSecAnchorId()) == null) {
                secAnchorId = "";
            }
            String strLJFF = ((C947720af1) aLambdaS245S0300000_22.l2).LIZ.LJFF();
            if (strLJFF != null) {
                str = strLJFF;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sslocal://webcast_webview?url=https%3A%2F%2Fffh.jinritemai.com%2Ffalcon%2Fe_commerce%2Fecommerce_webcast_gaia%2Fpages%2Fwebcast_ecom%2Flive_appointment%2Findex.html%3Fauthor_id%3D");
            sb.append(secAnchorId);
            sb.append("%26appointment_id%3D");
            sb.append(str);
            sb.append("%26enter_from%3Dlive_trend_page%26action_type%3D");
            sb.append(actionType);
            sb.append("&type=fullscreen&gravity=bottom&hide_nav_bar=1&author_id=");
            sb.append(secAnchorId);
            sb.append("&appointment_id=");
            sb.append(str);
            sb.append("&trans_status_bar=1&web_bg_color=ffffff&__live_platform__=webcast&hide_loading=0&enter_from=live_trend_page&action_type=");
            sb.append(actionType);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("schema", StringBuilderCache.release(sb)));
            Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            C950330ajE.LIZ(TypeIntrinsics.asMutableMap(mapMutableMapOf), AFLambdaS356S0000000_4.get$arr$(19));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        C0B36 liveOntologyRecord;
        String enterFromMerge;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C939790aSE c939790aSE = (C939790aSE) aLambdaS245S0300000_22.l1;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS245S0300000_22.l0;
        String strLIZIZ = c939790aSE.LIZIZ();
        String str = "";
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        linkedHashMap.put("enter_from_merge", strLIZIZ);
        String strLIZJ = c939790aSE.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        linkedHashMap.put("enter_method", strLIZJ);
        linkedHashMap.put("action_type", "click");
        linkedHashMap.put("request_page", "long_press");
        String strLJFF = c939790aSE.LJFF();
        if (strLJFF == null) {
            strLJFF = "";
        }
        linkedHashMap.put("to_user_id", strLJFF);
        linkedHashMap.put("event_page", "live_cover");
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (liveOntologyRecord = liveService.getLiveOntologyRecord()) != null && (enterFromMerge = liveOntologyRecord.getEnterFromMerge()) != null) {
            str = enterFromMerge;
        }
        linkedHashMap.put("drawer_page", str);
        LiveVSLog liveVSLog = (LiveVSLog) objectRef.element;
        if (liveVSLog != null) {
            linkedHashMap.putAll(liveVSLog.LIZ());
        }
        iLiveLoggerLIZLLL.sendLog("livesdk_unfollow", linkedHashMap, LiveAdLog.inst());
        ((C939830aSI) aLambdaS245S0300000_22.l2).finishWithSuccess();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        ViewParent parent;
        ViewGroup viewGroup;
        Room it = (Room) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((NewVideoInnerFloatManager) aLambdaS245S0300000_22.l2).LJIIL("data ready");
        LiveBizWindowAbilityEnv liveBizWindowAbilityEnv = ((NewVideoInnerFloatManager) aLambdaS245S0300000_22.l2).LJIIJJI;
        InnerContextEntity innerContextEntity = (InnerContextEntity) aLambdaS245S0300000_22.l1;
        liveBizWindowAbilityEnv.setRoom(it);
        liveBizWindowAbilityEnv.setRequestPage(innerContextEntity.LJ);
        NewVideoInnerFloatManager newVideoInnerFloatManager = (NewVideoInnerFloatManager) aLambdaS245S0300000_22.l2;
        VideoFloatWindowView videoFloatWindowView = newVideoInnerFloatManager.LIZ;
        if (videoFloatWindowView != null) {
            videoFloatWindowView.setBizAbilityCenter(newVideoInnerFloatManager.LJIIL);
        }
        if (!((NewVideoInnerFloatManager) aLambdaS245S0300000_22.l2).LJIILIIL && new SSettingKey<Boolean>() { // from class: X.0OmI
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            NewVideoInnerFloatManager newVideoInnerFloatManager2 = (NewVideoInnerFloatManager) aLambdaS245S0300000_22.l2;
            newVideoInnerFloatManager2.LJIILIIL = true;
            newVideoInnerFloatManager2.LJIIL.initAbility();
        }
        VideoFloatWindowView videoFloatWindowView2 = ((NewVideoInnerFloatManager) aLambdaS245S0300000_22.l2).LIZ;
        ViewParent parent2 = null;
        if (videoFloatWindowView2 != null) {
            parent = videoFloatWindowView2.getParent();
        } else {
            parent = null;
        }
        if (parent == ((FrameLayout) aLambdaS245S0300000_22.l0)) {
            VideoFloatWindowView videoFloatWindowView3 = ((NewVideoInnerFloatManager) aLambdaS245S0300000_22.l2).LIZ;
            if (videoFloatWindowView3 != null) {
                videoFloatWindowView3.LIZLLL(it, true);
            }
        } else {
            VideoFloatWindowView videoFloatWindowView4 = ((NewVideoInnerFloatManager) aLambdaS245S0300000_22.l2).LIZ;
            if (videoFloatWindowView4 != null) {
                parent2 = videoFloatWindowView4.getParent();
            }
            if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, ((NewVideoInnerFloatManager) aLambdaS245S0300000_22.l2).LIZ);
            }
            ((FrameLayout) aLambdaS245S0300000_22.l0).addView(((NewVideoInnerFloatManager) aLambdaS245S0300000_22.l2).LIZ);
            VideoFloatWindowView videoFloatWindowView5 = ((NewVideoInnerFloatManager) aLambdaS245S0300000_22.l2).LIZ;
            if (videoFloatWindowView5 != null) {
                videoFloatWindowView5.LIZLLL(it, true);
            }
            NewVideoInnerFloatManager newVideoInnerFloatManager3 = (NewVideoInnerFloatManager) aLambdaS245S0300000_22.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("change to ");
            sb.append((InnerContextEntity) aLambdaS245S0300000_22.l1);
            newVideoInnerFloatManager3.LJIIL(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        Room room;
        long jLIZ;
        String str;
        EndingPageAnchorInfo anchorInfo;
        EndingPageAnchorInfo anchorInfo2;
        TapEvent e = (TapEvent) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        C947290aeK c947290aeK = (C947290aeK) ((WeakReference) aLambdaS245S0300000_22.l0).get();
        if (c947290aeK != null) {
            InterfaceC947210aeC interfaceC947210aeC = c947290aeK.LIZLLL;
            InterfaceC947230aeE pageSource = interfaceC947210aeC.getPageSource();
            interfaceC947210aeC.getAppInfo();
            LiveEndInfo liveEndInfoInvoke = c947290aeK.LIZJ.invoke();
            C947320aeN appointment = null;
            if (liveEndInfoInvoke != null && (anchorInfo2 = liveEndInfoInvoke.getAnchorInfo()) != null) {
                room = anchorInfo2.getRoom();
            } else {
                room = null;
            }
            LiveEndInfo liveEndInfoInvoke2 = c947290aeK.LIZJ.invoke();
            if (liveEndInfoInvoke2 != null && (anchorInfo = liveEndInfoInvoke2.getAnchorInfo()) != null) {
                appointment = anchorInfo.getAppointment();
            }
            C947180ae9 c947180ae9 = c947290aeK.LJFF;
            if (c947180ae9 != null) {
                boolean zBooleanValue = ((Boolean) ((Function0) aLambdaS245S0300000_22.l2).invoke()).booleanValue();
                InterfaceC947170ae8 appInfo = c947180ae9.LIZJ().getAppInfo();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                c947180ae9.LIZ(linkedHashMap, zBooleanValue);
                linkedHashMap.put("push_open_type", appInfo.getLivePushOpenType());
                if (zBooleanValue) {
                    str = "booking";
                } else {
                    str = "cancel";
                }
                linkedHashMap.put("booking_status", str);
                c947180ae9.LIZLLL().LJ("livesdk_live_announce_card_click", linkedHashMap, C948920agx.LJIIJJI(LogClass.Room, LogClass.PageSource), null);
            }
            InterfaceC947270aeI interfaceC947270aeI = c947290aeK.LJI;
            if (appointment != null) {
                jLIZ = appointment.LIZ();
            } else {
                jLIZ = 0;
            }
            interfaceC947270aeI.LIZLLL(jLIZ, pageSource.getEnterFromMerge(), !((Boolean) ((Function0) aLambdaS245S0300000_22.l2).invoke()).booleanValue(), new ALambdaS11S0600000_22((Function1) aLambdaS245S0300000_22.l1, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) aLambdaS245S0300000_22.l0, (WeakReference<C947290aeK>) aLambdaS245S0300000_22.l2, (Function0<Boolean>) pageSource, (InterfaceC947230aeE) appointment, (C947320aeN) room, (Room) 7));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        Pair pair = (Pair) obj;
        int iIntValue = ((Number) pair.getSecond()).intValue();
        int iIntValue2 = ((Number) pair.getFirst()).intValue();
        if (Intrinsics.areEqual(((C1319820kLB) aLambdaS245S0300000_22.l0).h.c.getValue(), Boolean.TRUE)) {
            iIntValue2 = 1;
        }
        if (((C1319820kLB) aLambdaS245S0300000_22.l0).f.f10430m) {
            iIntValue2 = 1;
        }
        HotSpotVideoNumPresenter hotSpotVideoNumPresenter = (HotSpotVideoNumPresenter) aLambdaS245S0300000_22.l2;
        HotSpotVideoNumIndicatorView hotSpotVideoNumIndicatorView = (HotSpotVideoNumIndicatorView) aLambdaS245S0300000_22.l1;
        hotSpotVideoNumPresenter.getClass();
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = iIntValue;
        if (iIntValue >= iIntValue2) {
            iIntValue = iIntValue2 - 1;
        }
        if (iIntValue < 0) {
            iIntValue = 0;
        }
        intRef.element = iIntValue;
        if (iIntValue != hotSpotVideoNumPresenter.a || iIntValue2 != hotSpotVideoNumPresenter.b) {
            Disposable disposable = hotSpotVideoNumPresenter.c;
            if (disposable != null) {
                disposable.dispose();
            }
            if (iIntValue2 == hotSpotVideoNumPresenter.b && Math.abs(hotSpotVideoNumPresenter.a - intRef.element) == 1) {
                hotSpotVideoNumIndicatorView.LIZJ(intRef.element, iIntValue2);
            } else {
                hotSpotVideoNumPresenter.c = Observable.just("").delay(300L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS72S0201000_22(hotSpotVideoNumIndicatorView, intRef, iIntValue2, 4), 219));
            }
        }
        hotSpotVideoNumPresenter.a = intRef.element;
        hotSpotVideoNumPresenter.b = iIntValue2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        UrlModel avatarThumb;
        ImagePiplinePriority imagePiplinePriority;
        if (((Boolean) obj).booleanValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS245S0300000_22.l1, R.id.c3__res_0x7f0a1845);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                NormalVideoCardHolder normalVideoCardHolder = (NormalVideoCardHolder) aLambdaS245S0300000_22.l2;
                Aweme aweme = (Aweme) aLambdaS245S0300000_22.l0;
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.c5a);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.c58);
                normalVideoCardHolder.getClass();
                if (smartImageView != null) {
                    if (((Number) CardUIOpt.LIZ.getValue()).intValue() != 0) {
                        ViewExtensionsKt.makeGone(smartImageView);
                    } else {
                        ViewExtensionsKt.LJIIIIZZ(smartImageView);
                        User author = aweme.getAuthor();
                        if (author != null && (avatarThumb = author.getAvatarThumb()) != null) {
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarThumb));
                            if (MLChannelPerfOpt1.LIZ().LIZIZ() == 1) {
                                imagePiplinePriority = ImagePiplinePriority.HIGH;
                            } else {
                                imagePiplinePriority = ImagePiplinePriority.MEDIUM;
                            }
                            lightenImageRequestBuilderLoad.LJJIIJZLJL = imagePiplinePriority;
                            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                            builderNewBuilder.roundAsCircle(true);
                            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(smartImageView.getContext(), R.color.__res_0x7f0600f2);
                            float fApplyDimension = TypedValue.applyDimension(1, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                            builderNewBuilder.LIZJ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                            builderNewBuilder.LIZIZ = fApplyDimension;
                            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                            lightenImageRequestBuilderLoad.callerId("ml_video_channel");
                            lightenImageRequestBuilderLoad.LJIIZILJ = ContextCompat.getDrawable(smartImageView.getContext(), R.drawable.ic_img_signin_defaultavatar);
                            lightenImageRequestBuilderLoad.resize(smartImageView.getWidth(), smartImageView.getHeight());
                            lightenImageRequestBuilderLoad.into(smartImageView);
                            lightenImageRequestBuilderLoad.display();
                        }
                    }
                    if (textView != null) {
                        ViewExtensionsKt.LJIIIIZZ(textView);
                        textView.setText(CardUIUtilsKt.LJIIIIZZ(aweme));
                    }
                }
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS245S0300000_22.l1, R.id.c3__res_0x7f0a1845);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        UrlModel avatarThumb;
        ImagePiplinePriority imagePiplinePriority;
        if (((Boolean) obj).booleanValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS245S0300000_22.l1, R.id.c3__res_0x7f0a1845);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                SpecialVideoCardHolder specialVideoCardHolder = (SpecialVideoCardHolder) aLambdaS245S0300000_22.l2;
                Aweme aweme = (Aweme) aLambdaS245S0300000_22.l0;
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.c5a);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.c58);
                specialVideoCardHolder.getClass();
                if (smartImageView != null) {
                    if (((Number) CardUIOpt.LIZ.getValue()).intValue() != 0) {
                        ViewExtensionsKt.makeGone(smartImageView);
                    } else {
                        ViewExtensionsKt.LJIIIIZZ(smartImageView);
                        User author = aweme.getAuthor();
                        if (author != null && (avatarThumb = author.getAvatarThumb()) != null) {
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarThumb));
                            if (MLChannelPerfOpt1.LIZ().LIZIZ() == 1) {
                                imagePiplinePriority = ImagePiplinePriority.HIGH;
                            } else {
                                imagePiplinePriority = ImagePiplinePriority.MEDIUM;
                            }
                            lightenImageRequestBuilderLoad.LJJIIJZLJL = imagePiplinePriority;
                            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                            builderNewBuilder.roundAsCircle(true);
                            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(smartImageView.getContext(), R.color.__res_0x7f0600f2);
                            float fApplyDimension = TypedValue.applyDimension(1, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                            builderNewBuilder.LIZJ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                            builderNewBuilder.LIZIZ = fApplyDimension;
                            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                            lightenImageRequestBuilderLoad.callerId("ml_video_channel");
                            lightenImageRequestBuilderLoad.LJIIZILJ = ContextCompat.getDrawable(smartImageView.getContext(), R.drawable.ic_img_signin_defaultavatar);
                            lightenImageRequestBuilderLoad.resize(smartImageView.getWidth(), smartImageView.getHeight());
                            lightenImageRequestBuilderLoad.into(smartImageView);
                            lightenImageRequestBuilderLoad.display();
                        }
                    }
                    if (textView != null) {
                        ViewExtensionsKt.LJIIIIZZ(textView);
                        textView.setText(CardUIUtilsKt.LJIIIIZZ(aweme));
                    }
                }
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS245S0300000_22.l1, R.id.c3__res_0x7f0a1845);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        boolean z;
        long jLongValue;
        String enterFromMerge;
        String enterMethod;
        String anchorId;
        Intrinsics.checkNotNullParameter((TapEvent) obj, "<unused var>");
        C948400ag7 c948400ag7Invoke = ((C948380ag5) aLambdaS245S0300000_22.l2).LIZ.invoke();
        ArrayList<C948400ag7> arrayListInvoke = ((C948380ag5) aLambdaS245S0300000_22.l2).LIZJ.invoke();
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("video_id", c948400ag7Invoke.LJI());
        pairArr[1] = TuplesKt.to("is_on_top", ((Function0) aLambdaS245S0300000_22.l1).invoke());
        if (C948920agx.LJ(arrayListInvoke) > 0) {
            z = true;
        } else {
            z = false;
        }
        pairArr[2] = TuplesKt.to("have_top_video", Boolean.valueOf(z));
        Long lLIZLLL = ((C948380ag5) aLambdaS245S0300000_22.l2).LIZ.invoke().LIZLLL();
        long jLongValue2 = 0;
        if (lLIZLLL != null) {
            jLongValue = lLIZLLL.longValue();
        } else {
            jLongValue = 0;
        }
        pairArr[3] = TuplesKt.to("like_counts", Long.valueOf(jLongValue));
        Long lLIZJ = ((C948380ag5) aLambdaS245S0300000_22.l2).LIZ.invoke().LIZJ();
        if (lLIZJ != null) {
            jLongValue2 = lLIZJ.longValue();
        }
        pairArr[4] = TuplesKt.to("comment_counts", Long.valueOf(jLongValue2));
        String strInvoke = ((C948380ag5) aLambdaS245S0300000_22.l2).LJ.invoke();
        String str = "";
        if (strInvoke == null) {
            strInvoke = "";
        }
        pairArr[5] = TuplesKt.to("topic_name", strInvoke);
        String strLIZIZ = ((C948380ag5) aLambdaS245S0300000_22.l2).LIZ.invoke().LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        pairArr[6] = TuplesKt.to("topic_id", strLIZIZ);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        Map mapAsMutableMap = TypeIntrinsics.asMutableMap(mapMutableMapOf);
        InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS245S0300000_22.l0;
        if (interfaceC948580agP == null || (enterFromMerge = interfaceC948580agP.getEnterFromMerge()) == null) {
            enterFromMerge = "";
        }
        InterfaceC948580agP interfaceC948580agP2 = (InterfaceC948580agP) aLambdaS245S0300000_22.l0;
        if (interfaceC948580agP2 == null || (enterMethod = interfaceC948580agP2.getEnterMethod()) == null) {
            enterMethod = "";
        }
        InterfaceC948580agP interfaceC948580agP3 = (InterfaceC948580agP) aLambdaS245S0300000_22.l0;
        if (interfaceC948580agP3 != null && (anchorId = interfaceC948580agP3.getAnchorId()) != null) {
            str = anchorId;
        }
        String strLIZLLL = C950140aiv.LIZLLL(mapAsMutableMap);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initial_data=");
        sb.append(strLIZLLL);
        sb.append("&enter_from_merge=");
        sb.append(enterFromMerge);
        sb.append("&enter_method=");
        sb.append(enterMethod);
        sb.append("&anchor_id=");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sslocal://webcast_redirect?entry=dynamic_fans_video_popup&scheme_query=");
        sb2.append(C0HPG.LIZ(strRelease));
        sb2.append("&decode_query_value=1");
        Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("schema", StringBuilderCache.release(sb2)));
        Intrinsics.checkNotNull(mapMutableMapOf2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        C950330ajE.LIZ(TypeIntrinsics.asMutableMap(mapMutableMapOf2), AFLambdaS356S0000000_4.get$arr$(23));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) throws IOException {
        String str;
        String str2;
        Map mapAsMutableMap;
        ArrayList arrayList;
        String str3 = (String) obj;
        Map map = (Map) aLambdaS245S0300000_22.l2;
        Bridge bridge = Bridge.LIZIZ;
        C950360ajH.LJ(map, "fetch_time", Long.valueOf(System.currentTimeMillis() - ((Ref.LongRef) aLambdaS245S0300000_22.l1).element));
        if (str3 != null && str3.length() != 0) {
            Object objLIZ = C950140aiv.LIZ(C950140aiv.LIZJ(str3), "data");
            Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            Map mapAsMutableMap2 = TypeIntrinsics.asMutableMap(objLIZ);
            if (C950140aiv.LIZIZ("id", mapAsMutableMap2)) {
                Object objLIZ2 = C950140aiv.LIZ(mapAsMutableMap2, "id");
                Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type kotlin.String");
                str = (String) objLIZ2;
            } else {
                str = null;
            }
            if (C950140aiv.LIZIZ("strategy_hash", mapAsMutableMap2)) {
                Object objLIZ3 = C950140aiv.LIZ(mapAsMutableMap2, "strategy_hash");
                Intrinsics.checkNotNull(objLIZ3, "null cannot be cast to non-null type kotlin.String");
                str2 = (String) objLIZ3;
            } else {
                str2 = null;
            }
            if (C950140aiv.LIZIZ("ab_info", mapAsMutableMap2)) {
                Object objLIZ4 = C950140aiv.LIZ(mapAsMutableMap2, "ab_info");
                Intrinsics.checkNotNull(objLIZ4, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                mapAsMutableMap = TypeIntrinsics.asMutableMap(objLIZ4);
            } else {
                mapAsMutableMap = null;
            }
            if (C950140aiv.LIZIZ("combine", mapAsMutableMap2)) {
                Object objLIZ5 = C950140aiv.LIZ(mapAsMutableMap2, "combine");
                Intrinsics.checkNotNull(objLIZ5, "null cannot be cast to non-null type java.util.ArrayList<kotlin.collections.MutableMap<kotlin.String, kotlin.Any>>");
                arrayList = (ArrayList) objLIZ5;
            } else {
                arrayList = null;
            }
            if (str2 == null) {
                Bridge.LIZJ("[strategy-center] remote strategy is not updated!");
                C950360ajH.LJ((Map) aLambdaS245S0300000_22.l2, "fetch_result", 1005);
                ((Function3) aLambdaS245S0300000_22.l0).invoke(null, Boolean.FALSE, (Map) aLambdaS245S0300000_22.l2);
            } else {
                bridge.LIZIZ("k_strategy_cache_key_v2", str3);
                bridge.LIZIZ("k_strategy_hash_key", str2);
                C950360ajH.LJ((Map) aLambdaS245S0300000_22.l2, "fetch_result", 1008);
                C950360ajH.LJ((Map) aLambdaS245S0300000_22.l2, "init_by_cache", 0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[strategy-center] remote strategy_hash is ");
                sb.append(str2);
                Bridge.LIZJ(StringBuilderCache.release(sb));
                StrategyDataModel strategyDataModel = new StrategyDataModel(str, mapAsMutableMap, arrayList);
                Map map2 = (Map) aLambdaS245S0300000_22.l2;
                if (str != null) {
                    Intrinsics.checkNotNull(str);
                } else {
                    str = "";
                }
                C950360ajH.LJ(map2, "strategy_id", str);
                ((Function3) aLambdaS245S0300000_22.l0).invoke(strategyDataModel, Boolean.FALSE, (Map) aLambdaS245S0300000_22.l2);
            }
        } else {
            Bridge.LIZJ("[strategy-center] request strategy failed!");
            C950360ajH.LJ((Map) aLambdaS245S0300000_22.l2, "fetch_result", 1006);
            ((Function3) aLambdaS245S0300000_22.l0).invoke(null, Boolean.FALSE, (Map) aLambdaS245S0300000_22.l2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e4, code lost:
    
        if ((!r4.isEmpty()) == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e6, code lost:
    
        r0 = r5.LIZ.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ee, code lost:
    
        if (r0 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f0, code lost:
    
        r0 = r0.getEventHub();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f4, code lost:
    
        if (r0 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00f6, code lost:
    
        r0 = r0.getDisableResolutionList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00fa, code lost:
    
        if (r0 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00fc, code lost:
    
        r0.postValue(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$22(kotlin.jvm.internal.ALambdaS245S0300000_22 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS245S0300000_22.invoke$22(kotlin.jvm.internal.ALambdaS245S0300000_22, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        long jLongValue;
        C947180ae9 c947180ae9;
        String idStr;
        EndingPageReservation reservation;
        Long appointmentId;
        TapEvent e = (TapEvent) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        C947280aeJ c947280aeJ = (C947280aeJ) ((WeakReference) aLambdaS245S0300000_22.l1).get();
        if (c947280aeJ != null) {
            if (!c947280aeJ.LIZJ.getUserInfo().isLogin()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("enter_from", "live_detail");
                linkedHashMap.put("source", "live");
                linkedHashMap.put("from_type", -1);
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("context", linkedHashMap));
                Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                Map mapAsMutableMap = TypeIntrinsics.asMutableMap(mapMutableMapOf);
                C950140aiv.LJ(mapAsMutableMap);
                ALambdaS492S0200000_19 aLambdaS492S0200000_19 = new ALambdaS492S0200000_19((WeakReference) aLambdaS245S0300000_22.l1, (WeakReference<C947280aeJ>) e, (TapEvent) 12);
                Object obj2 = ((WeakReference) aLambdaS245S0300000_22.l1).get();
                Intrinsics.checkNotNull(obj2);
                C950320ajD.LIZ(mapAsMutableMap, aLambdaS492S0200000_19, ((C947280aeJ) obj2).LJI);
            } else {
                LiveEndInfo liveEndInfoInvoke = c947280aeJ.LIZ.invoke();
                if (liveEndInfoInvoke != null && (reservation = liveEndInfoInvoke.getReservation()) != null && (appointmentId = reservation.getAppointmentId()) != null) {
                    jLongValue = appointmentId.longValue();
                } else {
                    jLongValue = 0;
                }
                if (((Boolean) ((Function0) aLambdaS245S0300000_22.l0).invoke()).booleanValue()) {
                    c947280aeJ.LIZLLL.LJFF(jLongValue, new ALambdaS544S0200000_19((Function1) aLambdaS245S0300000_22.l2, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) aLambdaS245S0300000_22.l1, (WeakReference<C947280aeJ>) 11), new ALambdaS850S0100000_19((WeakReference) aLambdaS245S0300000_22.l1, (WeakReference<C947280aeJ>) 88));
                } else {
                    c947280aeJ.LIZLLL.LJI(jLongValue, new ALambdaS544S0200000_19((Function1) aLambdaS245S0300000_22.l2, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) aLambdaS245S0300000_22.l1, (WeakReference<C947280aeJ>) 12), new ALambdaS850S0100000_19((WeakReference) aLambdaS245S0300000_22.l1, (WeakReference<C947280aeJ>) 89));
                }
                C947280aeJ c947280aeJ2 = (C947280aeJ) ((WeakReference) aLambdaS245S0300000_22.l1).get();
                if (c947280aeJ2 != null && (c947180ae9 = c947280aeJ2.LIZIZ) != null) {
                    InterfaceC947210aeC interfaceC947210aeCLIZJ = c947180ae9.LIZJ();
                    InterfaceC947230aeE pageSource = interfaceC947210aeCLIZJ.getPageSource();
                    InterfaceC947220aeD roomInfo = interfaceC947210aeCLIZJ.getRoomInfo();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("request_page", "live_end");
                    linkedHashMap2.put("subscription_source", "ad");
                    linkedHashMap2.put("enter_method", pageSource.getEnterMethod());
                    linkedHashMap2.put("enter_from_merge", pageSource.getEnterFromMerge());
                    Room room = roomInfo.getRoom();
                    if (room == null || (idStr = room.getIdStr()) == null) {
                        idStr = "";
                    }
                    linkedHashMap2.put("room_id", idStr);
                    linkedHashMap2.put("anchor_id", c947180ae9.LIZIZ());
                    c947180ae9.LIZLLL().LJ("livesdk_subscription_click", linkedHashMap2, C948920agx.LJIIJJI(LogClass.Room, LogClass.PageSource), null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$33(kotlin.jvm.internal.ALambdaS245S0300000_22 r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS245S0300000_22.invoke$33(kotlin.jvm.internal.ALambdaS245S0300000_22, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$34(kotlin.jvm.internal.ALambdaS245S0300000_22 r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS245S0300000_22.invoke$34(kotlin.jvm.internal.ALambdaS245S0300000_22, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS245S0300000_22 aLambdaS245S0300000_22, Object obj) {
        CopyOnWriteArrayList<CombinCharacterInfo> chList;
        CombinCharacterInfo next;
        Object objLIZ;
        String lowerCase;
        String alias = (String) obj;
        Intrinsics.checkNotNullParameter(alias, "alias");
        CombineInfo combineInfo = (CombineInfo) aLambdaS245S0300000_22.l1;
        if (combineInfo != null && (chList = combineInfo.getChList()) != null) {
            Iterator<CombinCharacterInfo> it = chList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.getAlias(), alias)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            CombinCharacterInfo combinCharacterInfo = next;
            if (combinCharacterInfo != null) {
                if (Intrinsics.areEqual("all", combinCharacterInfo.getOp())) {
                    return Boolean.TRUE;
                }
                if (Intrinsics.areEqual("all not", combinCharacterInfo.getOp())) {
                    return Boolean.FALSE;
                }
                if (((Map) aLambdaS245S0300000_22.l0).containsKey(combinCharacterInfo.getChName())) {
                    objLIZ = ((Map) aLambdaS245S0300000_22.l0).get(combinCharacterInfo.getChName());
                } else {
                    BaseFactorProcessor baseFactorProcessor = (BaseFactorProcessor) aLambdaS245S0300000_22.l2;
                    String chName = combinCharacterInfo.getChName();
                    if (chName == null) {
                        chName = "";
                    }
                    baseFactorProcessor.getClass();
                    objLIZ = C1162904a0.LIZ(chName);
                    if (baseFactorProcessor.LIZ()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("curent character ");
                        sb.append(chName);
                        sb.append(" is ");
                        sb.append(objLIZ);
                        ALogger.i("strategy_tag", StringBuilderCache.release(sb));
                    }
                    String chName2 = combinCharacterInfo.getChName();
                    if (chName2 != null) {
                        ((Map) aLambdaS245S0300000_22.l0).put(chName2, objLIZ);
                    }
                }
                if (objLIZ == null) {
                    return Boolean.FALSE;
                }
                List<InterfaceC923820a2T> list = ((BaseFactorProcessor) aLambdaS245S0300000_22.l2).LIZLLL;
                if (list != null) {
                    Iterator it2 = ((ArrayList) list).iterator();
                    while (it2.hasNext()) {
                        InterfaceC923820a2T interfaceC923820a2T = (InterfaceC923820a2T) it2.next();
                        if (combinCharacterInfo.getChValue() != null && combinCharacterInfo.getOp() != null) {
                            Object chValue = combinCharacterInfo.getChValue();
                            String chType = combinCharacterInfo.getChType();
                            if (chType != null) {
                                Locale locale = Locale.getDefault();
                                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                                lowerCase = chType.toLowerCase(locale);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            } else {
                                lowerCase = null;
                            }
                            if (Intrinsics.areEqual(lowerCase, "double") && chValue != null) {
                                chValue = Double.valueOf(C939940aST.LIZIZ(chValue));
                            }
                            if (interfaceC923820a2T.LIZ(objLIZ, chValue, combinCharacterInfo.getOp())) {
                                return Boolean.TRUE;
                            }
                        }
                    }
                }
                return Boolean.FALSE;
            }
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS245S0300000_22(Map map, Map<String, ? extends Object> map2, SearchLiveReplayCore searchLiveReplayCore, Map<String, ? extends Object> map3) {
        super(1);
        this.$t = map3;
        this.l1 = map;
        this.l2 = map2;
        this.l0 = searchLiveReplayCore;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS245S0300000_22(View view, SpecialVideoCardHolder specialVideoCardHolder, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = view;
        this.l2 = specialVideoCardHolder;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS245S0300000_22(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.l1 = layoutInflater;
        this.l2 = viewGroup;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS245S0300000_22(View view, NormalVideoCardHolder normalVideoCardHolder, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = view;
        this.l2 = normalVideoCardHolder;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS245S0300000_22(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Function1<Object, Unit> function1, Function1<Object, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l0 = booleanRef;
        this.l1 = booleanRef2;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS245S0300000_22(C948840agp c948840agp, C948840agp<Object> c948840agp2, ScrollOrientation scrollOrientation, Function1<? super Function1<? super Integer, Integer>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = c948840agp;
        this.l1 = c948840agp2;
        this.l2 = scrollOrientation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS245S0300000_22(Ref.BooleanRef booleanRef, InterfaceC948580agP interfaceC948580agP, C947720af1 c947720af1, int i) {
        super(1);
        this.$t = i;
        this.l0 = booleanRef;
        this.l1 = interfaceC948580agP;
        this.l2 = c947720af1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS245S0300000_22(FragmentActivity fragmentActivity, HotSearchItem hotSearchItem, HotSpotViewHolder hotSpotViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = hotSearchItem;
        this.l2 = hotSpotViewHolder;
    }
}
