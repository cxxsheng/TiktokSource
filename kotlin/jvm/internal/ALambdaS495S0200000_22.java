package kotlin.jvm.internal;

import X.AbstractC923030a1C;
import X.AbstractC924270a3C;
import X.AbstractC930990aE2;
import X.AbstractC933230aHe;
import X.AbstractC955140aqz;
import X.C072D;
import X.C073G;
import X.C078C;
import X.C0B27;
import X.C0B29;
import X.C0BJ6;
import X.C0BZY;
import X.C0G04;
import X.C0HPG;
import X.C0LN8;
import X.C0UUH;
import X.C0ZO6;
import X.C0ZSC;
import X.C0ZTD;
import X.C0ZVG;
import X.C0ZW2;
import X.C0ZZ2;
import X.C1008830cFa;
import X.C1029150cmM;
import X.C12M5;
import X.C1319970kLQ;
import X.C1407910mdG;
import X.C1408020mdR;
import X.C1430760nE7;
import X.C1621630sBy;
import X.C18485075s;
import X.C1EWD;
import X.C1EWF;
import X.C2249371CuC;
import X.C2293841Ejj;
import X.C279640Aqt;
import X.C289910BHu;
import X.C509890JsO;
import X.C513870Jyo;
import X.C562840Lvb;
import X.C567060M5t;
import X.C675902de;
import X.C849740XEz;
import X.C858630XfW;
import X.C902990ZNu;
import X.C903040ZNz;
import X.C903890ZRg;
import X.C905480ZXj;
import X.C913410Zlg;
import X.C916610Zqq;
import X.C920700ZxR;
import X.C922050Zzc;
import X.C924170a32;
import X.C924620a3l;
import X.C924660a3p;
import X.C925080a4V;
import X.C925280a4p;
import X.C925450a56;
import X.C925970a5w;
import X.C928130a9Q;
import X.C928160a9T;
import X.C932530aGW;
import X.C932890aH6;
import X.C933160aHX;
import X.C937500aOX;
import X.C941030aUE;
import X.C941480aUx;
import X.C942170aW4;
import X.C943370aY0;
import X.C943390aY2;
import X.C943400aY3;
import X.C943420aY5;
import X.C945150aas;
import X.C945520abT;
import X.C946840adb;
import X.C947000adr;
import X.C947040adv;
import X.C947050adw;
import X.C947180ae9;
import X.C947190aeA;
import X.C947200aeB;
import X.C947290aeK;
import X.C947380aeT;
import X.C947450aea;
import X.C947490aee;
import X.C947540aej;
import X.C947730af2;
import X.C947740af3;
import X.C947810afA;
import X.C947970afQ;
import X.C948120aff;
import X.C948680agZ;
import X.C948920agx;
import X.C949110ahG;
import X.C949870aiU;
import X.C950140aiv;
import X.C950330ajE;
import X.C950340ajF;
import X.C950360ajH;
import X.C950390ajK;
import X.C950400ajL;
import X.C950510ajW;
import X.C950530ajY;
import X.C953710aog;
import X.C954580aq5;
import X.C954840aqV;
import X.C955800as3;
import X.C955810as4;
import X.C956630atO;
import X.InterfaceC1162204Zt;
import X.InterfaceC1438060nPt;
import X.InterfaceC1604640rkZ;
import X.InterfaceC23656098p;
import X.InterfaceC374080Eep;
import X.InterfaceC909240Zex;
import X.InterfaceC923930a2e;
import X.InterfaceC925640a5P;
import X.InterfaceC934040aIx;
import X.InterfaceC941490aUy;
import X.InterfaceC947170ae8;
import X.InterfaceC947210aeC;
import X.InterfaceC947220aeD;
import X.InterfaceC947260aeH;
import X.InterfaceC947330aeO;
import X.InterfaceC948580agP;
import X.InterfaceC948620agT;
import X.InterfaceC949960aid;
import X.InterfaceC953360ao7;
import X.InterfaceC953690aoe;
import X.InterfaceC956770atc;
import X.InterfaceC957380aub;
import X.ViewOnAttachStateChangeListenerC941310aUg;
import Y.ACListenerS35S0200000_22;
import Y.AConsumerS109S0100000_22;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DiffUtil;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.dynamic.LiveDynamicActivity;
import com.bytedance.android.dynamic.LiveDynamicPageActionType;
import com.bytedance.android.dynamic.LiveDynamicPageFetchType;
import com.bytedance.android.dynamic.RequestKt;
import com.bytedance.android.dynamic.UtilsOpenKt;
import com.bytedance.android.dynamic.UtilsReportKt;
import com.bytedance.android.dynamic.model.HTSLiveHistoryPrecipitationDetail;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAudienceData;
import com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer;
import com.bytedance.android.dynamic.utils.LiveBusinessService;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.Appointment;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.base.model.feedback.GetFeedbackCardResponse;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.UserProfileDataResp;
import com.bytedance.android.live.browser.schema.core.strategy.BlockStateStrategy;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.platformplayer.effect.VrEffectDownloader;
import com.bytedance.android.live.platformplayer.extrarender.PlayerExtraRenderObserver;
import com.bytedance.android.live.profile.NewLiveProfileDialogFragment;
import com.bytedance.android.live.profile.NewProfileInfoViewModel;
import com.bytedance.android.live.profile.model.EnterExitStateType;
import com.bytedance.android.live.profile.p008enum.ProfileMode;
import com.bytedance.android.live.profile.servicewidget.ProfileServiceWidget;
import com.bytedance.android.live.profile.ui.base.ProfileContextKt;
import com.bytedance.android.live.profile.ui.component.descriptioncomponent.ProfileGroupLiveMemberComponent;
import com.bytedance.android.live.profile.ui.component.descriptioncomponent.mylive.ProfileTabsComponent;
import com.bytedance.android.live.profit.player.profilepreview.ProfilePreviewEvent;
import com.bytedance.android.live.room.share.summersinging.GroupPhotoShareLayoutViewHolder;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.v2.Bridge;
import com.bytedance.android.live.v2.StrategyDataModel;
import com.bytedance.android.livesdk.chatroom.end.LiveAudienceEndFragment;
import com.bytedance.android.livesdk.chatroom.end.LiveEndTitleWidget;
import com.bytedance.android.livesdk.chatroom.end.salamander.host.RTSLiveEndFetchService;
import com.bytedance.android.livesdk.chatroom.event.SetProfileModeEvent;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.componentv2.GameStickerLynxComponentV2;
import com.bytedance.android.livesdk.chatroom.model.EndingPageAnchorInfo;
import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.android.livesdk.chatroom.model.RecommendedRooms;
import com.bytedance.android.livesdk.dislike.NotificationSettingBottomDialog;
import com.bytedance.android.livesdk.end.EndingPageGuideCardInfo;
import com.bytedance.android.livesdk.end.LiveEndPageData;
import com.bytedance.android.livesdk.end.WindowCardType;
import com.bytedance.android.livesdk.feedback.api.IFeedbackApi;
import com.bytedance.android.livesdk.feedback.condition.observer.BaseFeedbackConditionObserver;
import com.bytedance.android.livesdk.feedback.condition.observer.LiveRoomFeedbackConditionObserver;
import com.bytedance.android.livesdk.feedback.light.LiveLightFeedbackWidget;
import com.bytedance.android.livesdk.feedback.light.help.FeedbackIntervalHelper;
import com.bytedance.android.livesdk.feedback.service.FeedbackWithMessageService;
import com.bytedance.android.livesdk.feedback.service.RoomLightFeedbackConfig;
import com.bytedance.android.livesdk.feedback.utils.FeedbackMonitor;
import com.bytedance.android.livesdk.floatview.datasource.FetchRoomDataSource;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.carnival.ui.ChatCarnivalView;
import com.bytedance.android.livesdk.message.model.FeedbackCardMessage;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.statehandler.PreparingStateHandler;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.ErrorUtilsKt;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.browse.LiveSubscriberJsEvent;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType;
import com.bytedance.android.livesdkapi.depend.message.wrds.PreviewPromotionSyncData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.PortraitData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePremierePlay;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData;
import com.bytedance.android.livesdkapi.distribution.LiveExternalScene;
import com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener;
import com.bytedance.android.livesdkapi.model.PlayerExtraRenderInfo;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper;
import com.bytedance.android.livesdkapi.roomplayer.ComposerResult;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.livesdk.preview.AbsPreviewDelegateViewHolder;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.livesdk.preview.widgets.AbsPlayerWidget;
import com.bytedance.livesdk.profile.view.viewholder.VSLivePreviewViewHolder;
import com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.rts.foundation.Promise;
import com.bytedance.salamander.endlive.ShowRecommendHeight;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.google.android.material.tabs.TabLayout;
import com.relax.relaxframework.ExposureEvent;
import com.relax.relaxframework.LayoutEvent;
import com.relax.relaxframework.RefreshViewEventComment;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.relaxframework.ScrollOrientation;
import com.relax.relaxframework.TapEvent;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCore;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.activities.PreviewActivitiesConfigType;
import com.ss.android.ugc.aweme.feed.area.api.PreviewRoomApi;
import com.ss.android.ugc.aweme.feed.detail.DetailLivePreviewContainer;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.experiment.LongPressNotInterestingReason;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.live.VSEpisodeStruct;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeVideo;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeVideoModelContainer;
import com.ss.android.ugc.aweme.feed.resolution.PreviewAutoResolution;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.notintersting.NotInterestingCommonFeedReasonAction;
import com.ss.android.ugc.aweme.feed.viewholder.DetailFeedLiveViewHolder;
import com.ss.android.ugc.aweme.feed.widget.ExtendAreaWidget;
import com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewCoverWidget;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewGestureWidget;
import com.ss.android.ugc.aweme.feed.widget.PreviewBottomFollowWidget;
import com.ss.android.ugc.aweme.feed.widget.activities.pk.PreviewActivitiesPkController;
import com.ss.android.ugc.aweme.feed.widget.background.BackgroundFrameBlurPreview;
import com.ss.android.ugc.aweme.feed.widget.bottomsearch.PreviewBottomUniversalSearchWidget;
import com.ss.android.ugc.aweme.feed.widget.detailpreview.AbsInnerRoomWidget;
import com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.LiveAutoEnterGuideHandler;
import com.ss.android.ugc.aweme.feed.widget.extendarea.utils.ExtendViewFlipper;
import com.ss.android.ugc.aweme.feed.widget.interactwidget.PreviewInteractLikeWidget;
import com.ss.android.ugc.aweme.following.ui.SelfFollowingRelationFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.ShareLiveViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RoundCornerFrameLayout;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel$dispatch$2$1;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelKt;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.live.ILivePluginContext;
import com.ss.android.ugc.aweme.live.IMRevFeedViewManager;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.OLivePlayHelperServiceImpl;
import com.ss.android.ugc.aweme.live.base.ICheckLiveStateService;
import com.ss.android.ugc.aweme.live.feedpage.LiveFeedHelper;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.live.multitab.preload.MultiTabPreloadView;
import com.ss.android.ugc.aweme.live.response.Response;
import com.ss.android.ugc.aweme.live.util.VrPreviewUtils;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.EntWebcastInfo;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.live.LiveAppointmentFullSpanCardHolder;
import com.ss.android.ugc.aweme.o.oplayer.client.live.DLiveAbility;
import com.ss.android.ugc.aweme.o.oplayer.client.live.OILivePlayHelperService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.xsearch.livereplay.SearchLiveReplayCore;
import com.ss.android.ugc.aweme.xtab.newtab.component.KMPRevisitComponent;
import com.ss.android.ugc.aweme.xtab.newtab.component.LiveCapsuleComponent;
import com.ss.android.ugc.aweme.xtab.newtab.component.LiveSkyLightComponent;
import com.ss.android.ugc.aweme.xtab.newtab.strategy.LiveTabRevisitLoadStrategyManager;
import com.ss.android.ugc.aweme.xtab.singlefeed.AbsLiveTabExtensionsFactory$getDataFetcher$1;
import com.ss.android.ugc.aweme.xtab.skylight.LiveAnnouncementXtabViewHolder;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ugc.aweme.ChanFeedLiveStruct;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ALambdaS495S0200000_22 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(C902990ZNu c902990ZNu, C902990ZNu c902990ZNu2, ObservableEmitter<Bitmap> observableEmitter) {
        super(1);
        this.$t = observableEmitter;
        this.l0 = c902990ZNu;
        this.l1 = c902990ZNu2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(InterfaceC925640a5P interfaceC925640a5P, T t2, Function1<? super T, ? extends R> function1) {
        super(1);
        this.$t = function1;
        this.l1 = interfaceC925640a5P;
        this.l0 = t2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(ViewOnAttachStateChangeListenerC941310aUg viewOnAttachStateChangeListenerC941310aUg, EntItemStruct entItemStruct, int i) {
        super(1);
        this.$t = i;
        this.l1 = viewOnAttachStateChangeListenerC941310aUg;
        this.l0 = entItemStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(C947380aeT c947380aeT, C947380aeT c947380aeT2, WeakReference<C947380aeT> weakReference) {
        super(1);
        this.$t = weakReference;
        this.l0 = c947380aeT;
        this.l1 = c947380aeT2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(C947450aea c947450aea, C947450aea c947450aea2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = c947450aea;
        this.l1 = c947450aea2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(C947490aee c947490aee, C947490aee c947490aee2, Function0<? extends ArrayList<Room>> function0) {
        super(1);
        this.$t = function0;
        this.l0 = c947490aee;
        this.l1 = c947490aee2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(C947540aej c947540aej, C947540aej c947540aej2, Ref.ObjectRef<WeakReference<C947540aej>> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l0 = c947540aej;
        this.l1 = c947540aej2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(C947730af2 c947730af2, C947730af2 c947730af22, WeakReference<C947730af2> weakReference) {
        super(1);
        this.$t = weakReference;
        this.l0 = c947730af2;
        this.l1 = c947730af22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(C947740af3 c947740af3, C947740af3 c947740af32, WeakReference<C947740af3> weakReference) {
        super(1);
        this.$t = weakReference;
        this.l0 = c947740af3;
        this.l1 = c947740af32;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(C948120aff c948120aff, C948120aff c948120aff2, Function2<? super HTSLiveHistoryPrecipitationDetail, ? super Boolean, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l1 = c948120aff;
        this.l0 = c948120aff2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(InterfaceC948580agP interfaceC948580agP, InterfaceC948580agP interfaceC948580agP2, Function2<? super LiveDynamicPageFetchType, ? super Function0<Unit>, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l0 = interfaceC948580agP;
        this.l1 = interfaceC948580agP2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(C953710aog c953710aog, Integer num, int i) {
        super(1);
        this.$t = i;
        this.l1 = c953710aog;
        this.l0 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(C954580aq5 c954580aq5, Integer num, int i) {
        super(1);
        this.$t = i;
        this.l1 = c954580aq5;
        this.l0 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(InterfaceC1604640rkZ interfaceC1604640rkZ, AbstractC955140aqz abstractC955140aqz, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1604640rkZ;
        this.l1 = abstractC955140aqz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(Activity activity, Uri uri, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(Context context, NotInterestingCommonFeedReasonAction notInterestingCommonFeedReasonAction, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = notInterestingCommonFeedReasonAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(Bundle bundle, Bundle bundle2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = bundle;
        this.l1 = bundle2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(View view, Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.l1 = view;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(FragmentActivity fragmentActivity, C945520abT c945520abT, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = c945520abT;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(HTSLiveLiveDynamicDetailsForAnchorData hTSLiveLiveDynamicDetailsForAnchorData, HTSLiveLiveDynamicDetailsForAnchorData hTSLiveLiveDynamicDetailsForAnchorData2, Function0<HTSLiveLiveDynamicDetailsForAnchorData> function0) {
        super(1);
        this.$t = function0;
        this.l1 = hTSLiveLiveDynamicDetailsForAnchorData;
        this.l0 = hTSLiveLiveDynamicDetailsForAnchorData2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(HTSLiveLiveDynamicDetailsForAudienceData hTSLiveLiveDynamicDetailsForAudienceData, HTSLiveLiveDynamicDetailsForAudienceData hTSLiveLiveDynamicDetailsForAudienceData2, Function0<HTSLiveLiveDynamicDetailsForAudienceData> function0) {
        super(1);
        this.$t = function0;
        this.l1 = hTSLiveLiveDynamicDetailsForAudienceData;
        this.l0 = hTSLiveLiveDynamicDetailsForAudienceData2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(Appointment appointment, Appointment appointment2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = appointment;
        this.l0 = appointment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(Appointment appointment, Appointment appointment2, Function2<? super Boolean, ? super String, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l1 = appointment;
        this.l0 = appointment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(FeedItem feedItem, LiveAnnouncementXtabViewHolder liveAnnouncementXtabViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedItem;
        this.l1 = liveAnnouncementXtabViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(BlockStateStrategy blockStateStrategy, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l1 = blockStateStrategy;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(VrEffectDownloader vrEffectDownloader, ILivePlayerClient iLivePlayerClient, int i) {
        super(1);
        this.$t = i;
        this.l1 = vrEffectDownloader;
        this.l0 = iLivePlayerClient;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(NewLiveProfileDialogFragment newLiveProfileDialogFragment, NewLiveProfileDialogFragment newLiveProfileDialogFragment2, C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra> c1430760nE7) {
        super(1);
        this.$t = c1430760nE7;
        this.l1 = newLiveProfileDialogFragment;
        this.l0 = newLiveProfileDialogFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(NewLiveProfileDialogFragment newLiveProfileDialogFragment, ProfileMode profileMode, int i) {
        super(1);
        this.$t = i;
        this.l1 = newLiveProfileDialogFragment;
        this.l0 = profileMode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(NewProfileInfoViewModel newProfileInfoViewModel, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = newProfileInfoViewModel;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(ProfileServiceWidget profileServiceWidget, SetProfileModeEvent setProfileModeEvent, int i) {
        super(1);
        this.$t = i;
        this.l1 = profileServiceWidget;
        this.l0 = setProfileModeEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(ProfileTabsComponent profileTabsComponent, TabLayout tabLayout, int i) {
        super(1);
        this.$t = i;
        this.l1 = profileTabsComponent;
        this.l0 = tabLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(IStrategyService iStrategyService, PreviewAutoResolution previewAutoResolution, int i) {
        super(1);
        this.$t = i;
        this.l0 = iStrategyService;
        this.l1 = previewAutoResolution;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(LiveEndTitleWidget liveEndTitleWidget, Room room, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveEndTitleWidget;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(RTSLiveEndFetchService rTSLiveEndFetchService, C947050adw c947050adw, int i) {
        super(1);
        this.$t = i;
        this.l1 = rTSLiveEndFetchService;
        this.l0 = c947050adw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(GameStickerLynxComponentV2 gameStickerLynxComponentV2, GameStickerLynxComponentV2 gameStickerLynxComponentV22, Function5<? super String, ? super Integer, ? super Integer, ? super String, ? super View, Unit> function5) {
        super(1);
        this.$t = function5;
        this.l1 = gameStickerLynxComponentV2;
        this.l0 = gameStickerLynxComponentV22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(LiveLightFeedbackWidget liveLightFeedbackWidget, C0ZW2 c0zw2, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveLightFeedbackWidget;
        this.l0 = c0zw2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(RoomLightFeedbackConfig roomLightFeedbackConfig, Long l, int i) {
        super(1);
        this.$t = i;
        this.l1 = roomLightFeedbackConfig;
        this.l0 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(FetchRoomDataSource fetchRoomDataSource, FetchRoomDataSource fetchRoomDataSource2, Function1<? super Room, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = fetchRoomDataSource;
        this.l0 = fetchRoomDataSource2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(ChatCarnivalView chatCarnivalView, HSImageView hSImageView, int i) {
        super(1);
        this.$t = i;
        this.l1 = chatCarnivalView;
        this.l0 = hSImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(FeedbackCardMessage feedbackCardMessage, LiveRoomFeedbackConditionObserver liveRoomFeedbackConditionObserver, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedbackCardMessage;
        this.l1 = liveRoomFeedbackConditionObserver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(FeedbackCardMessage feedbackCardMessage, FeedbackWithMessageService feedbackWithMessageService, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedbackCardMessage;
        this.l1 = feedbackWithMessageService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(LivePlayerClient livePlayerClient, LivePlayerClient livePlayerClient2, Function1<? super Bitmap, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = livePlayerClient;
        this.l0 = livePlayerClient2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(IPreviewSyncDataType iPreviewSyncDataType, OnWRDSDataUpdateListener onWRDSDataUpdateListener, int i) {
        super(1);
        this.$t = i;
        this.l1 = iPreviewSyncDataType;
        this.l0 = onWRDSDataUpdateListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(ILivePlayerExtraRenderController iLivePlayerExtraRenderController, PlayerExtraRenderObserver playerExtraRenderObserver, int i) {
        super(1);
        this.$t = i;
        this.l0 = iLivePlayerExtraRenderController;
        this.l1 = playerExtraRenderObserver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(IRoomEventHub iRoomEventHub, LifecycleOwner lifecycleOwner, int i) {
        super(1);
        this.$t = i;
        this.l0 = iRoomEventHub;
        this.l1 = lifecycleOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(AbsPreviewDelegateViewHolder absPreviewDelegateViewHolder, Room room, int i) {
        super(1);
        this.$t = i;
        this.l1 = absPreviewDelegateViewHolder;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(VHWidget vHWidget, VHWidget vHWidget2, Function1<? super Class<? extends VHWidget>, ? extends VHWidget> function1) {
        super(1);
        this.$t = function1;
        this.l1 = vHWidget;
        this.l0 = vHWidget2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(VHPreviewContext vHPreviewContext, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l0 = vHPreviewContext;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(VHPreviewContext vHPreviewContext, LiveAutoEnterGuideHandler liveAutoEnterGuideHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = vHPreviewContext;
        this.l1 = liveAutoEnterGuideHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(AbsPlayerWidget absPlayerWidget, SurfaceRenderView surfaceRenderView, int i) {
        super(1);
        this.$t = i;
        this.l1 = absPlayerWidget;
        this.l0 = surfaceRenderView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(VSLivePreviewViewHolder vSLivePreviewViewHolder, Room room, int i) {
        super(1);
        this.$t = i;
        this.l1 = vSLivePreviewViewHolder;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(VSProgramViewModel vSProgramViewModel, VSProgramViewModel vSProgramViewModel2, Function1<? super Integer, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = vSProgramViewModel;
        this.l0 = vSProgramViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(ScrollOrientation scrollOrientation, LayoutEvent layoutEvent, int i) {
        super(1);
        this.$t = i;
        this.l1 = scrollOrientation;
        this.l0 = layoutEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(SearchLiveCore searchLiveCore, Room room, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchLiveCore;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(DetailFeedLiveViewHolder detailFeedLiveViewHolder, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l1 = detailFeedLiveViewHolder;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(ExtendAreaWidget extendAreaWidget, Room room, int i) {
        super(1);
        this.$t = i;
        this.l1 = extendAreaWidget;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(LivePlayerWidget livePlayerWidget, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = livePlayerWidget;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(LivePreviewCoverWidget livePreviewCoverWidget, LivePreviewCoverWidget livePreviewCoverWidget2, Ref.ObjectRef<Disposable> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = livePreviewCoverWidget;
        this.l0 = livePreviewCoverWidget2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(LivePreviewGestureWidget livePreviewGestureWidget, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = livePreviewGestureWidget;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(PreviewBottomFollowWidget previewBottomFollowWidget, Room room, int i) {
        super(1);
        this.$t = i;
        this.l1 = previewBottomFollowWidget;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(PreviewActivitiesPkController previewActivitiesPkController, Room room, int i) {
        super(1);
        this.$t = i;
        this.l1 = previewActivitiesPkController;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(AbsInnerRoomWidget absInnerRoomWidget, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l1 = absInnerRoomWidget;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(PreviewInteractLikeWidget previewInteractLikeWidget, Room room, int i) {
        super(1);
        this.$t = i;
        this.l1 = previewInteractLikeWidget;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(ShareLiveViewHolder shareLiveViewHolder, Room room, int i) {
        super(1);
        this.$t = i;
        this.l1 = shareLiveViewHolder;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(QStateViewModel qStateViewModel, QStateViewModel<S> qStateViewModel2, InterfaceC23656098p interfaceC23656098p) {
        super(1);
        this.$t = interfaceC23656098p;
        this.l1 = qStateViewModel;
        this.l0 = qStateViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(LiveFeedHelper liveFeedHelper, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveFeedHelper;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(MultiTabPreloadView multiTabPreloadView, Room room, int i) {
        super(1);
        this.$t = i;
        this.l1 = multiTabPreloadView;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(EntItemStruct entItemStruct, ViewOnAttachStateChangeListenerC941310aUg viewOnAttachStateChangeListenerC941310aUg, int i) {
        super(1);
        this.$t = i;
        this.l0 = entItemStruct;
        this.l1 = viewOnAttachStateChangeListenerC941310aUg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(LiveAppointmentFullSpanCardHolder liveAppointmentFullSpanCardHolder, ChanFeedLiveStruct chanFeedLiveStruct, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveAppointmentFullSpanCardHolder;
        this.l0 = chanFeedLiveStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(DLiveAbility dLiveAbility, C941480aUx c941480aUx, int i) {
        super(1);
        this.$t = i;
        this.l1 = dLiveAbility;
        this.l0 = c941480aUx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(DLiveAbility dLiveAbility, C942170aW4 c942170aW4, int i) {
        super(1);
        this.$t = i;
        this.l1 = dLiveAbility;
        this.l0 = c942170aW4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(User user, SelfFollowingRelationFragment selfFollowingRelationFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = user;
        this.l1 = selfFollowingRelationFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(User user, LiveFeedHelper liveFeedHelper, int i) {
        super(1);
        this.$t = i;
        this.l0 = user;
        this.l1 = liveFeedHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(SearchLiveReplayCore searchLiveReplayCore, IReplayPlayerHelper iReplayPlayerHelper, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchLiveReplayCore;
        this.l0 = iReplayPlayerHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(KMPRevisitComponent kMPRevisitComponent, LiveTabRevisitLoadStrategyManager liveTabRevisitLoadStrategyManager, int i) {
        super(1);
        this.$t = i;
        this.l1 = kMPRevisitComponent;
        this.l0 = liveTabRevisitLoadStrategyManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(LiveCapsuleComponent liveCapsuleComponent, LiveTabRevisitLoadStrategyManager liveTabRevisitLoadStrategyManager, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveCapsuleComponent;
        this.l0 = liveTabRevisitLoadStrategyManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(LiveSkyLightComponent liveSkyLightComponent, C932890aH6 c932890aH6, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveSkyLightComponent;
        this.l0 = c932890aH6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(AbsLiveTabExtensionsFactory$getDataFetcher$1 absLiveTabExtensionsFactory$getDataFetcher$1, C1008830cFa c1008830cFa, int i) {
        super(1);
        this.$t = i;
        this.l1 = absLiveTabExtensionsFactory$getDataFetcher$1;
        this.l0 = c1008830cFa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(Long l, PreviewBottomUniversalSearchWidget previewBottomUniversalSearchWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = l;
        this.l1 = previewBottomUniversalSearchWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(WeakReference weakReference, WeakReference<C947190aeA> weakReference2, Function1<? super Function1<? super ArrayList<String>, ? extends ArrayList<String>>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = weakReference;
        this.l1 = weakReference2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(WeakReference weakReference, WeakReference<C947190aeA> weakReference2, Ref.ObjectRef<LiveEndInfo> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = weakReference;
        this.l0 = weakReference2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(Map map, Map<String, Object> map2, Function3<? super StrategyDataModel, ? super Boolean, ? super Map<String, Object>, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l1 = map;
        this.l0 = map2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS495S0200000_22(kotlin.jvm.functions.Function0 r3, kotlin.jvm.functions.Function0<com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAudienceData> r4, X.InterfaceC948580agP r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 4: goto Lf;
                case 5: goto L5;
                case 6: goto L5;
                case 7: goto L5;
                case 8: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 1
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS495S0200000_22.<init>(kotlin.jvm.functions.Function0, X.0agP, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(Function0 function0, Function0<Unit> function02, LiveDynamicPageActionType liveDynamicPageActionType) {
        super(1);
        this.$t = liveDynamicPageActionType;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(Function0 function0, Function0<Unit> function02, GroupPhotoShareLayoutViewHolder groupPhotoShareLayoutViewHolder) {
        super(1);
        this.$t = groupPhotoShareLayoutViewHolder;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(Function0 function0, Function0<Integer> function02, Ref.ObjectRef<ArrayList<Integer>> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = function0;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(Function1 function1, Function1<? super Boolean, Unit> function12, C924620a3l c924620a3l) {
        super(1);
        this.$t = c924620a3l;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(Function1 function1, Function1<? super Boolean, Unit> function12, C924660a3p c924660a3p) {
        super(1);
        this.$t = c924660a3p;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(Function1 function1, Function1<? super ITTLivePlayer, Boolean> function12, PreparingStateHandler preparingStateHandler) {
        super(1);
        this.$t = preparingStateHandler;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(Function1 function1, Function1<? super Throwable, Unit> function12, Function2<? super String, ? super String, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(Function1 function1, Function1<? super Function1<? super Boolean, Boolean>, Unit> function12, Ref.ObjectRef<C947290aeK> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(Function2 function2, Function2<? super String, Object, Unit> function22, Function1<? super Function1<? super Boolean, Boolean>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = function2;
        this.l1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(Function2 function2, Function2<? super LiveDynamicPageFetchType, ? super Function0<Unit>, Unit> function22, Ref.ObjectRef<InterfaceC948620agT> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l0 = function2;
        this.l1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(Function3 function3, Function3<? super LiveEndInfo, ? super Room, ? super C0B27, Unit> function32, Function1<? super ArrayList<String>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = function3;
        this.l1 = function32;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(Ref.LongRef longRef, ChatCarnivalView chatCarnivalView, int i) {
        super(1);
        this.$t = i;
        this.l0 = longRef;
        this.l1 = chatCarnivalView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(Ref.ObjectRef objectRef, Ref.ObjectRef<C947190aeA> objectRef2, ArrayList<String> arrayList) {
        super(1);
        this.$t = arrayList;
        this.l1 = objectRef;
        this.l0 = objectRef2;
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
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            case 99:
                return invoke$99(this, obj);
            case 100:
                return invoke$100(this, obj);
            case 101:
                return invoke$101(this, obj);
            case 102:
                return invoke$102(this, obj);
            case 103:
                return invoke$103(this, obj);
            case 104:
                return invoke$104(this, obj);
            case 105:
                return invoke$105(this, obj);
            case 106:
                return invoke$106(this, obj);
            case 107:
                return invoke$107(this, obj);
            case 108:
                return invoke$108(this, obj);
            case 109:
                return invoke$109(this, obj);
            case 110:
                return invoke$110(this, obj);
            case 111:
                return invoke$111(this, obj);
            case 112:
                return invoke$112(this, obj);
            case 113:
                return invoke$113(this, obj);
            case 114:
                return invoke$114(this, obj);
            case 115:
                return invoke$115(this, obj);
            case 116:
                return invoke$116(this, obj);
            case 117:
                return invoke$117(this, obj);
            case 118:
                return invoke$118(this, obj);
            case 119:
                return invoke$119(this, obj);
            case 120:
                return invoke$120(this, obj);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this, obj);
            case 122:
                return invoke$122(this, obj);
            case 123:
                return invoke$123(this, obj);
            case 124:
                return invoke$124(this, obj);
            case 125:
                return invoke$125(this, obj);
            case 126:
                return invoke$126(this, obj);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this, obj);
            case 128:
                return invoke$128(this, obj);
            case 129:
                return invoke$129(this, obj);
            case 130:
                return invoke$130(this, obj);
            case 131:
                return invoke$131(this, obj);
            case 132:
                return invoke$132(this, obj);
            case 133:
                return invoke$133(this, obj);
            case 134:
                return invoke$134(this, obj);
            case 135:
                return invoke$135(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        ((AbsPlayerWidget) aLambdaS495S0200000_22.l1).zi((SurfaceRenderView) aLambdaS495S0200000_22.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) throws JSONException {
        AbsInnerRoomWidget.vi((AbsInnerRoomWidget) aLambdaS495S0200000_22.l1, "click", null, 0L, (JSONObject) aLambdaS495S0200000_22.l0, 6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        String strLIZJ = C1319970kLQ.LIZJ((FragmentActivity) aLambdaS495S0200000_22.l0);
        ((C945520abT) aLambdaS495S0200000_22.l1).h2((String) obj, strLIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        ILivePluginContext execute = (ILivePluginContext) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        InterfaceC925640a5P interfaceC925640a5P = (InterfaceC925640a5P) aLambdaS495S0200000_22.l1;
        interfaceC925640a5P.withLiveInit(interfaceC925640a5P.getInit());
        return ((Function1) aLambdaS495S0200000_22.l0).invoke((InterfaceC925640a5P) aLambdaS495S0200000_22.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        C933160aHX it = (C933160aHX) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS296S0300000_22(it, (LiveSkyLightComponent) aLambdaS495S0200000_22.l1, (C932890aH6) aLambdaS495S0200000_22.l0, 83));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        AbstractC933230aHe eachComponent = (AbstractC933230aHe) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.LJIILJJIL((View) aLambdaS495S0200000_22.l1, (Bundle) aLambdaS495S0200000_22.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        ArrayList<HTSLiveHistoryPrecipitationDetail> historyData;
        HTSLiveLiveDynamicDetailsForAnchorData hTSLiveLiveDynamicDetailsForAnchorData = (HTSLiveLiveDynamicDetailsForAnchorData) aLambdaS495S0200000_22.l1;
        HTSLiveLiveDynamicDetailsForAnchorData hTSLiveLiveDynamicDetailsForAnchorData2 = (HTSLiveLiveDynamicDetailsForAnchorData) ((Function0) aLambdaS495S0200000_22.l0).invoke();
        if (hTSLiveLiveDynamicDetailsForAnchorData2 != null) {
            historyData = hTSLiveLiveDynamicDetailsForAnchorData2.getHistoryData();
        } else {
            historyData = null;
        }
        hTSLiveLiveDynamicDetailsForAnchorData.setHistoryData(historyData);
        return (HTSLiveLiveDynamicDetailsForAnchorData) aLambdaS495S0200000_22.l1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        ((Appointment) aLambdaS495S0200000_22.l1).isReserved = Boolean.FALSE;
        ((Function2) aLambdaS495S0200000_22.l0).invoke(Boolean.TRUE, "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Appointment appointment = (Appointment) aLambdaS495S0200000_22.l1;
        Boolean bool = Boolean.TRUE;
        appointment.isReserved = bool;
        ((Function2) aLambdaS495S0200000_22.l0).invoke(bool, "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        ArrayList<HTSLiveHistoryPrecipitationDetail> historyData;
        HTSLiveLiveDynamicDetailsForAudienceData hTSLiveLiveDynamicDetailsForAudienceData = (HTSLiveLiveDynamicDetailsForAudienceData) aLambdaS495S0200000_22.l1;
        HTSLiveLiveDynamicDetailsForAudienceData hTSLiveLiveDynamicDetailsForAudienceData2 = (HTSLiveLiveDynamicDetailsForAudienceData) ((Function0) aLambdaS495S0200000_22.l0).invoke();
        if (hTSLiveLiveDynamicDetailsForAudienceData2 != null) {
            historyData = hTSLiveLiveDynamicDetailsForAudienceData2.getHistoryData();
        } else {
            historyData = null;
        }
        hTSLiveLiveDynamicDetailsForAudienceData.setHistoryData(historyData);
        return (HTSLiveLiveDynamicDetailsForAudienceData) aLambdaS495S0200000_22.l1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Intrinsics.checkNotNullParameter((RefreshViewEventComment) obj, "<unused var>");
        ((Function2) aLambdaS495S0200000_22.l0).invoke(LiveDynamicPageFetchType.ALL, new ALambdaS853S0100000_22((Ref.ObjectRef) aLambdaS495S0200000_22.l1, (Ref.ObjectRef<InterfaceC948620agT>) 266));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        NewLiveProfileDialogFragment newLiveProfileDialogFragment = (NewLiveProfileDialogFragment) aLambdaS495S0200000_22.l1;
        InterfaceC957380aub interfaceC957380aub = newLiveProfileDialogFragment.transitionManager;
        if (interfaceC957380aub != null) {
            interfaceC957380aub.LIZ((ProfileMode) aLambdaS495S0200000_22.l0, newLiveProfileDialogFragment);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Room room = (Room) obj;
        FetchRoomDataSource fetchRoomDataSource = (FetchRoomDataSource) aLambdaS495S0200000_22.l1;
        fetchRoomDataSource.LIZIZ = room;
        FetchRoomDataSource.LIZLLL.put(Long.valueOf(fetchRoomDataSource.LIZ), room);
        Function1 function1 = (Function1) aLambdaS495S0200000_22.l0;
        Intrinsics.checkNotNull(room);
        function1.invoke(room);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap == null) {
            ((LivePlayerClient) aLambdaS495S0200000_22.l1).getBitmap((Function1) aLambdaS495S0200000_22.l0);
        } else {
            ((Function1) aLambdaS495S0200000_22.l0).invoke(bitmap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        TapEvent e = (TapEvent) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        ((C947540aej) aLambdaS495S0200000_22.l0).LIZ.LJIIL(new ALambdaS853S0100000_22((Ref.ObjectRef) aLambdaS495S0200000_22.l1, (Ref.ObjectRef<InterfaceC948620agT>) 515));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (((C947450aea) aLambdaS495S0200000_22.l0).LJI.LJIJJLI(e)) {
            ((Function1) aLambdaS495S0200000_22.l1).invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        ArrayList v = (ArrayList) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        T t2 = ((Ref.ObjectRef) aLambdaS495S0200000_22.l1).element;
        Intrinsics.checkNotNull(t2);
        InterfaceC947260aeH interfaceC947260aeH = ((C947190aeA) t2).LIZLLL;
        ArrayList<String> arrayList = (ArrayList) aLambdaS495S0200000_22.l0;
        interfaceC947260aeH.LJIILJJIL(arrayList);
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Function0 upperThresholdItemCount = (Function0) obj;
        Intrinsics.checkNotNullParameter(upperThresholdItemCount, "upperThresholdItemCount");
        return RelaxFrameworkKt.LJIIJJI(new ALambdaS296S0300000_22((Function0) aLambdaS495S0200000_22.l1, (Function0<Integer>) aLambdaS495S0200000_22.l0, (Ref.ObjectRef<ArrayList<Integer>>) upperThresholdItemCount, (Function0<Integer>) 70));
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Function0 lowerThresholdItemCount = (Function0) obj;
        Intrinsics.checkNotNullParameter(lowerThresholdItemCount, "lowerThresholdItemCount");
        return RelaxFrameworkKt.LJIIJJI(new ALambdaS296S0300000_22((Function0) aLambdaS495S0200000_22.l1, (Function0<Integer>) aLambdaS495S0200000_22.l0, (Ref.ObjectRef<ArrayList<Integer>>) lowerThresholdItemCount, (Function0<Integer>) 71));
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        SmartRoute smartRouteLLIIII = execute.LLIIII((Activity) aLambdaS495S0200000_22.l0, (Uri) aLambdaS495S0200000_22.l1);
        if (smartRouteLLIIII != null) {
            smartRouteLLIIII.open();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        ((Appointment) aLambdaS495S0200000_22.l1).isReserved = Boolean.FALSE;
        ((Function1) aLambdaS495S0200000_22.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Appointment appointment = (Appointment) aLambdaS495S0200000_22.l1;
        Boolean bool = Boolean.TRUE;
        appointment.isReserved = bool;
        ((Function1) aLambdaS495S0200000_22.l0).invoke(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        ILiveService liveService;
        if (Intrinsics.areEqual((Boolean) obj, Boolean.TRUE) && (liveService = TTLiveService.getLiveService()) != null) {
            liveService.observePlayerEventHub((IRoomEventHub) aLambdaS495S0200000_22.l0, (LifecycleOwner) aLambdaS495S0200000_22.l1, "livesdk_virtual_live_background_duration");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) throws JSONException {
        DetailFeedLiveViewHolder.adLogDetailLive$default((DetailFeedLiveViewHolder) aLambdaS495S0200000_22.l1, "click", null, 0L, (JSONObject) aLambdaS495S0200000_22.l0, 6, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        String str;
        AbstractC924270a3C it = (AbstractC924270a3C) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        VHPreviewContext vHPreviewContext = (VHPreviewContext) aLambdaS495S0200000_22.l0;
        if (vHPreviewContext != null) {
            str = vHPreviewContext.j;
        } else {
            str = null;
        }
        return Boolean.valueOf(!it.LIZ((Aweme) aLambdaS495S0200000_22.l1, str));
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            C902990ZNu c902990ZNu = (C902990ZNu) aLambdaS495S0200000_22.l0;
            ObservableEmitter observableEmitter = (ObservableEmitter) aLambdaS495S0200000_22.l1;
            C2293841Ejj.LIZ(bitmap, bitmap, c902990ZNu.LIZIZ());
            observableEmitter.onNext(bitmap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        LivePreviewGestureWidget livePreviewGestureWidget = (LivePreviewGestureWidget) aLambdaS495S0200000_22.l1;
        View view = (View) aLambdaS495S0200000_22.l0;
        Intrinsics.checkNotNull(view);
        livePreviewGestureWidget.Li(view);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        C858630XfW.LIZIZ("关注成功");
        ((PreviewBottomFollowWidget) aLambdaS495S0200000_22.l1).Gi((Room) aLambdaS495S0200000_22.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Intrinsics.checkNotNullParameter((TapEvent) obj, "<unused var>");
        C562840Lvb.LIZ(1000, new ALambdaS547S0200000_22((C947740af3) aLambdaS495S0200000_22.l0, (C947740af3) aLambdaS495S0200000_22.l1, (WeakReference<C947740af3>) 11)).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Function1 function1 = (Function1) aLambdaS495S0200000_22.l0;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        C924620a3l c924620a3l = (C924620a3l) aLambdaS495S0200000_22.l1;
        ViewSwitcher viewSwitcher = c924620a3l.b;
        int iIndexOfChild = viewSwitcher.indexOfChild(c924620a3l.f);
        if (iIndexOfChild >= 0 && viewSwitcher.getDisplayedChild() != iIndexOfChild) {
            viewSwitcher.setDisplayedChild(iIndexOfChild);
        }
        ((C924620a3l) aLambdaS495S0200000_22.l1).c.LIZ();
        C924620a3l c924620a3l2 = (C924620a3l) aLambdaS495S0200000_22.l1;
        c924620a3l2.j = null;
        c924620a3l2.f2712m = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Function1 function1 = (Function1) aLambdaS495S0200000_22.l0;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        C924660a3p c924660a3p = (C924660a3p) aLambdaS495S0200000_22.l1;
        c924660a3p.LJII(c924660a3p.b, c924660a3p.f);
        ((C924660a3p) aLambdaS495S0200000_22.l1).c.LIZ();
        C924660a3p c924660a3p2 = (C924660a3p) aLambdaS495S0200000_22.l1;
        c924660a3p2.k = null;
        c924660a3p2.n = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        InterfaceC374080Eep setState = (InterfaceC374080Eep) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List listZk1 = ((QStateViewModel) aLambdaS495S0200000_22.l1).Zk1();
        InterfaceC374080Eep interfaceC374080EepAl1 = ((QStateViewModel) aLambdaS495S0200000_22.l1).al1();
        QStateViewModel qStateViewModel = (QStateViewModel) aLambdaS495S0200000_22.l1;
        InterfaceC23656098p interfaceC23656098p = (InterfaceC23656098p) aLambdaS495S0200000_22.l0;
        Iterator it = listZk1.iterator();
        while (it.hasNext()) {
            interfaceC374080EepAl1 = (InterfaceC374080Eep) ((InterfaceC934040aIx) it.next()).LIZIZ(qStateViewModel, interfaceC374080EepAl1, interfaceC23656098p);
        }
        return interfaceC374080EepAl1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        InterfaceC374080Eep it = (InterfaceC374080Eep) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(QViewModelKt.getViewModelScope((QStateViewModel) aLambdaS495S0200000_22.l1), null, null, new QStateViewModel$dispatch$2$1((QStateViewModel) aLambdaS495S0200000_22.l1, it, (InterfaceC23656098p) aLambdaS495S0200000_22.l0, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        UserLiveStatus status = (UserLiveStatus) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        if (status.getLiveStatus() == ICheckLiveStateService.DistributionStatus.LIVING_OFF.getValue()) {
            ((LiveFeedHelper) aLambdaS495S0200000_22.l1).LJ((Aweme) aLambdaS495S0200000_22.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) throws JSONException {
        Pair<Integer, Integer> pair = (Pair) obj;
        ((MultiTabPreloadView) aLambdaS495S0200000_22.l1).LIZ((Room) aLambdaS495S0200000_22.l0, pair);
        MultiTabPreloadView multiTabPreloadView = (MultiTabPreloadView) aLambdaS495S0200000_22.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoSizeChanged(");
        sb.append(pair);
        sb.append(')');
        C913410Zlg.LIZ(multiTabPreloadView, "MultiTabPreloadView", "", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Long appointmentId;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        EntWebcastInfo webcastSpInfo = ((EntItemStruct) aLambdaS495S0200000_22.l0).getWebcastSpInfo();
        if (webcastSpInfo != null) {
            appointmentId = webcastSpInfo.getAppointmentId();
        } else {
            appointmentId = null;
        }
        sb.append(appointmentId);
        sb.append(" subscribe errpr: ");
        sb.append(th);
        StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        EntWebcastInfo webcastSpInfo = ((EntItemStruct) aLambdaS495S0200000_22.l0).getWebcastSpInfo();
        if (webcastSpInfo != null) {
            webcastSpInfo.mockHasRight();
        }
        ((ViewOnAttachStateChangeListenerC941310aUg) aLambdaS495S0200000_22.l1).k2((EntItemStruct) aLambdaS495S0200000_22.l0);
        ((ViewOnAttachStateChangeListenerC941310aUg) aLambdaS495S0200000_22.l1).l2((EntItemStruct) aLambdaS495S0200000_22.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        DmtToast.makeNeutralToast(((LiveAppointmentFullSpanCardHolder) aLambdaS495S0200000_22.l1).itemView.getContext(), "取消预约成功").show();
        ChanFeedLiveStruct chanFeedLiveStruct = (ChanFeedLiveStruct) aLambdaS495S0200000_22.l0;
        chanFeedLiveStruct.hasSubscribed = false;
        ((LiveAppointmentFullSpanCardHolder) aLambdaS495S0200000_22.l1).u2(chanFeedLiveStruct);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ((Function2) aLambdaS495S0200000_22.l0).invoke(C947970afQ.LIZJ.LJI, params);
        ((Function1) aLambdaS495S0200000_22.l1).invoke(new ALambdaS52S1000000_1((String) params, 12));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Throwable th = (Throwable) obj;
        LiveTabRevisitLoadStrategyManager liveTabRevisitLoadStrategyManager = LiveTabRevisitLoadStrategyManager.LIZ;
        Intrinsics.checkNotNull(th);
        C932530aGW.LIZLLL("LiveTabRevisitLoadStrategyManager", "首帧完成，尝试加载复访区", th);
        ((KMPRevisitComponent) aLambdaS495S0200000_22.l1).LJJIFFI(false);
        ((LiveTabRevisitLoadStrategyManager) aLambdaS495S0200000_22.l0).getClass();
        LiveTabRevisitLoadStrategyManager.LIZ().onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Throwable th = (Throwable) obj;
        LiveTabRevisitLoadStrategyManager liveTabRevisitLoadStrategyManager = LiveTabRevisitLoadStrategyManager.LIZ;
        Intrinsics.checkNotNull(th);
        C932530aGW.LIZLLL("LiveTabRevisitLoadStrategyManager", "首帧完成，尝试加载复访区", th);
        ((LiveCapsuleComponent) aLambdaS495S0200000_22.l1).LJJIJIIJI(false);
        ((LiveTabRevisitLoadStrategyManager) aLambdaS495S0200000_22.l0).getClass();
        LiveTabRevisitLoadStrategyManager.LIZ().onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        FeedItemList feedItemList = (FeedItemList) obj;
        AbsLiveTabExtensionsFactory$getDataFetcher$1 absLiveTabExtensionsFactory$getDataFetcher$1 = (AbsLiveTabExtensionsFactory$getDataFetcher$1) aLambdaS495S0200000_22.l1;
        int i = ((C1008830cFa) aLambdaS495S0200000_22.l0).LIZ;
        Intrinsics.checkNotNull(feedItemList);
        absLiveTabExtensionsFactory$getDataFetcher$1.getClass();
        if (C675902de.LIZ) {
            LiveOuterService.LLLLLLIL().LLJIJIL();
            C928130a9Q c928130a9Q = C928130a9Q.LIZ;
            C928160a9T c928160a9T = C928160a9T.LJFF;
            if (i == 1) {
                c928130a9Q.LJIJI(c928160a9T, C0LN8.LIZIZ);
            }
            List<Aweme> items = feedItemList.getItems();
            if (items != null) {
                c928130a9Q.LJIILJJIL(c928160a9T, items);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        C943390aY2 c943390aY2 = (C943390aY2) obj;
        if (c943390aY2.LIZLLL()) {
            ((Function1) aLambdaS495S0200000_22.l1).invoke(c943390aY2);
        } else {
            Function1 function1 = (Function1) aLambdaS495S0200000_22.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("errorMsg = ");
            sb.append(c943390aY2.LIZIZ());
            sb.append(", ");
            sb.append(c943390aY2.LIZJ());
            function1.invoke(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        C943420aY5 c943420aY5 = (C943420aY5) obj;
        if (c943420aY5.LIZLLL()) {
            ((Function1) aLambdaS495S0200000_22.l1).invoke(c943420aY5);
        } else {
            Function1 function1 = (Function1) aLambdaS495S0200000_22.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("errorMsg = ");
            sb.append(c943420aY5.LIZIZ());
            sb.append(", ");
            sb.append(c943420aY5.LIZJ());
            function1.invoke(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        C943420aY5 c943420aY5 = (C943420aY5) obj;
        if (c943420aY5.LIZLLL()) {
            ((Function1) aLambdaS495S0200000_22.l1).invoke(c943420aY5);
        } else {
            Function1 function1 = (Function1) aLambdaS495S0200000_22.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("errorMsg = ");
            sb.append(c943420aY5.LIZIZ());
            sb.append(", ");
            sb.append(c943420aY5.LIZJ());
            function1.invoke(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        ToastUtil.centerToast("网络错误，请稍后重试");
        Function0 function0 = (Function0) aLambdaS495S0200000_22.l0;
        if (function0 != null) {
            function0.invoke();
        }
        if (((LiveDynamicPageActionType) aLambdaS495S0200000_22.l1) == LiveDynamicPageActionType.INIT) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("type", "fetch_error");
            linkedHashMap.put("page_type", "relax");
            UtilsReportKt.LIZ("livesdk_relax_dynamic_page_show", linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Intrinsics.checkNotNullParameter((TapEvent) obj, "<unused var>");
        C562840Lvb.LIZ(1000, new ALambdaS547S0200000_22((C947730af2) aLambdaS495S0200000_22.l0, (C947730af2) aLambdaS495S0200000_22.l1, (WeakReference<C947730af2>) 18)).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        IMessageManager msg = (IMessageManager) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((ILivePlayerExtraRenderController) aLambdaS495S0200000_22.l0).LJJ("register commentary change message listener", false);
        msg.addMessageListener("WebcastCommentaryChangeMessage", (OnMessageListener) ((PlayerExtraRenderObserver) aLambdaS495S0200000_22.l1).LJFF.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        IMessageManager msg = (IMessageManager) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((ILivePlayerExtraRenderController) aLambdaS495S0200000_22.l0).LJJ("remove commentary change message listener", false);
        msg.removeMessageListener("WebcastCommentaryChangeMessage", (OnMessageListener) ((PlayerExtraRenderObserver) aLambdaS495S0200000_22.l1).LJFF.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        if (Intrinsics.areEqual((String) obj, "r_aweme_new_hk_mo_blocked")) {
            ToastUtil.centerToast(R.string.__res_0x7f11a0bc);
        } else {
            NewProfileInfoViewModel newProfileInfoViewModel = (NewProfileInfoViewModel) aLambdaS495S0200000_22.l1;
            C956630atO c956630atO = newProfileInfoViewModel.f6040t;
            if (c956630atO != null) {
                c956630atO.LJ((FragmentActivity) aLambdaS495S0200000_22.l0, newProfileInfoViewModel.o, newProfileInfoViewModel.h);
            }
            NewProfileInfoViewModel newProfileInfoViewModel2 = (NewProfileInfoViewModel) aLambdaS495S0200000_22.l1;
            newProfileInfoViewModel2.y.LJIILJJIL(newProfileInfoViewModel2.f.getLiveRoomId(), newProfileInfoViewModel2.i);
            ((NewProfileInfoViewModel) aLambdaS495S0200000_22.l1).dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) throws NumberFormatException {
        LiveDynamicActivity context;
        Intrinsics.checkNotNullParameter((TapEvent) obj, "<unused var>");
        C0G04 c0g04 = new C0G04("create", 1, 0, 5);
        ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19((Function2) aLambdaS495S0200000_22.l1, (Function2<? super LiveDynamicPageFetchType, ? super Function0<Unit>, Unit>) 13);
        InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS495S0200000_22.l0;
        if (interfaceC948580agP != null) {
            context = interfaceC948580agP.getContext();
        } else {
            context = null;
        }
        C950530ajY.LJ(c0g04, aLambdaS850S0100000_19, context);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        String scheme = (String) obj;
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        ((ProfileTabsComponent) aLambdaS495S0200000_22.l1).LIZIZ.dismiss();
        ProfileContextKt.LJII(((ProfileTabsComponent) aLambdaS495S0200000_22.l1).LIZIZ, EnterExitStateType.EXIT_END, new ALambdaS147S1100000_22((TabLayout) aLambdaS495S0200000_22.l0, scheme, 5));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object err) throws IOException {
        Intrinsics.checkNotNullParameter(err, "err");
        Bridge.LIZJ("[strategy-center] fetch strategy error!");
        C950360ajH.LJ((Map) aLambdaS495S0200000_22.l1, "fetch_result", 1006);
        ((Function3) aLambdaS495S0200000_22.l0).invoke(null, Boolean.FALSE, (Map) aLambdaS495S0200000_22.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        ExposureEvent e = (ExposureEvent) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strLIZIZ = ((C947810afA) aLambdaS495S0200000_22.l1).LIZIZ();
        String str = "";
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        linkedHashMap.put("topic_name", strLIZIZ);
        String strLIZ = ((C947810afA) aLambdaS495S0200000_22.l1).LIZ();
        if (strLIZ != null) {
            str = strLIZ;
        }
        linkedHashMap.put("topic_id", str);
        UtilsReportKt.LIZIZ("livesdk_anchor_fans_selected_topic_tab_show", linkedHashMap, (InterfaceC948580agP) aLambdaS495S0200000_22.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        ChatCarnivalView chatCarnivalView = (ChatCarnivalView) aLambdaS495S0200000_22.l1;
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri((Uri) obj);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        chatCarnivalView.o = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        ((HSImageView) aLambdaS495S0200000_22.l0).setController(((ChatCarnivalView) aLambdaS495S0200000_22.l1).o);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        ChatCarnivalView chatCarnivalView = (ChatCarnivalView) aLambdaS495S0200000_22.l1;
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri((Uri) obj);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        chatCarnivalView.o = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        ((HSImageView) aLambdaS495S0200000_22.l0).setController(((ChatCarnivalView) aLambdaS495S0200000_22.l1).o);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        ChatCarnivalView chatCarnivalView = (ChatCarnivalView) aLambdaS495S0200000_22.l1;
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri((Uri) obj);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        chatCarnivalView.n = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        ((HSImageView) aLambdaS495S0200000_22.l0).setController(((ChatCarnivalView) aLambdaS495S0200000_22.l1).n);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        ITTLivePlayer it = (ITTLivePlayer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zBooleanValue = ((Boolean) ((Function1) aLambdaS495S0200000_22.l0).invoke(it)).booleanValue();
        C905480ZXj c905480ZXj = ((PreparingStateHandler) aLambdaS495S0200000_22.l1).LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rest to stop player! doubleCheck result:");
        sb.append(zBooleanValue);
        c905480ZXj.LIZIZ(StringBuilderCache.release(sb), true);
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        String str = ((AbsPreviewDelegateViewHolder) aLambdaS495S0200000_22.l1).LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchMergeInfo Error ");
        sb.append((Throwable) obj);
        ALogger.e(str, StringBuilderCache.release(sb));
        AbsPreviewDelegateViewHolder absPreviewDelegateViewHolder = (AbsPreviewDelegateViewHolder) aLambdaS495S0200000_22.l1;
        if (absPreviewDelegateViewHolder.LJIILIIL == 1) {
            absPreviewDelegateViewHolder.LJIILIIL = 0;
            absPreviewDelegateViewHolder.LIZJ((Room) aLambdaS495S0200000_22.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Class it = (Class) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Map) ((VHWidget) aLambdaS495S0200000_22.l1).g.getValue()).put(it, ((Function1) aLambdaS495S0200000_22.l0).invoke(it));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        boolean z;
        C925970a5w it = (C925970a5w) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ.equals((IPreviewSyncDataType) aLambdaS495S0200000_22.l1) && Intrinsics.areEqual(it.LIZIZ, (OnWRDSDataUpdateListener) aLambdaS495S0200000_22.l0)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Throwable th = (Throwable) obj;
        AbstractC930990aE2 abstractC930990aE2 = ((VSProgramViewModel) aLambdaS495S0200000_22.l1).u;
        if (abstractC930990aE2 != null) {
            abstractC930990aE2.LJ(null);
        }
        ((VSProgramViewModel) aLambdaS495S0200000_22.l1).x = false;
        ((Function1) aLambdaS495S0200000_22.l0).invoke(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        VSProgramViewModel vSProgramViewModel = (VSProgramViewModel) aLambdaS495S0200000_22.l1;
        vSProgramViewModel.B = true;
        vSProgramViewModel.d.postValue(new C0UUH(false, null));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        ((VSProgramViewModel) aLambdaS495S0200000_22.l1).x = false;
        ((Function1) aLambdaS495S0200000_22.l0).invoke(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        VSProgramViewModel vSProgramViewModel = (VSProgramViewModel) aLambdaS495S0200000_22.l1;
        vSProgramViewModel.B = true;
        vSProgramViewModel.d.postValue(new C0UUH(false, null));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        C947180ae9 c947180ae9;
        C949870aiU res = (C949870aiU) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        ((Function1) aLambdaS495S0200000_22.l1).invoke(AFLambdaS365S0000000_12.get$arr$(113));
        C947290aeK c947290aeK = (C947290aeK) ((Ref.ObjectRef) aLambdaS495S0200000_22.l0).element;
        if (c947290aeK != null && (c947180ae9 = c947290aeK.LJFF) != null) {
            c947180ae9.LJFF("livesdk_live_announce_card_click_success");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        C947200aeB responseData = (C947200aeB) obj;
        Intrinsics.checkNotNullParameter(responseData, "responseData");
        ((Function3) aLambdaS495S0200000_22.l0).invoke(responseData.LIZ, responseData.LIZIZ, responseData.LIZJ);
        Function1 function1 = (Function1) aLambdaS495S0200000_22.l1;
        ArrayList<String> arrayListLJIIJJI = responseData.LIZLLL;
        if (arrayListLJIIJJI == null) {
            arrayListLJIIJJI = C948920agx.LJIIJJI(new String[0]);
        }
        function1.invoke(arrayListLJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        String anchorId;
        ExposureEvent e = (ExposureEvent) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        if (!((Boolean) ((Function0) aLambdaS495S0200000_22.l1).invoke()).booleanValue()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS495S0200000_22.l0;
            if (interfaceC948580agP == null || (anchorId = interfaceC948580agP.getAnchorId()) == null) {
                anchorId = "";
            }
            linkedHashMap.put("anchor_id", anchorId);
            UtilsReportKt.LIZIZ("livesdk_fans_selected_post_selected_show", linkedHashMap, (InterfaceC948580agP) aLambdaS495S0200000_22.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        ArrayList hideViews = (ArrayList) obj;
        Intrinsics.checkNotNullParameter(hideViews, "hideViews");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r0 = ((WeakReference) aLambdaS495S0200000_22.l0).get();
        objectRef.element = r0;
        if (r0 != 0) {
            ((Function1) aLambdaS495S0200000_22.l1).invoke(new ALambdaS495S0200000_22(objectRef, (Ref.ObjectRef<C947190aeA>) hideViews, (ArrayList<String>) 71));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        double width;
        ((Number) obj).intValue();
        if (((ScrollOrientation) aLambdaS495S0200000_22.l1) == ScrollOrientation.Horizontal) {
            width = ((LayoutEvent) aLambdaS495S0200000_22.l0).getDetail().getHeight();
        } else {
            width = ((LayoutEvent) aLambdaS495S0200000_22.l0).getDetail().getWidth();
        }
        InterfaceC949960aid interfaceC949960aid = RelaxFrameworkKt.LIZ;
        int i = C949110ahG.LIZ;
        return Integer.valueOf((int) Math.rint(width));
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        C943400aY3 c943400aY3 = (C943400aY3) obj;
        if (c943400aY3.LIZLLL()) {
            ((Function1) aLambdaS495S0200000_22.l1).invoke(c943400aY3.LIZ());
        } else {
            Function1 function1 = (Function1) aLambdaS495S0200000_22.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c943400aY3.LIZIZ());
            sb.append(' ');
            sb.append(c943400aY3.LIZJ());
            function1.invoke(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        C943370aY0 c943370aY0 = (C943370aY0) obj;
        if (c943370aY0.LIZJ()) {
            ((Function0) aLambdaS495S0200000_22.l1).invoke();
        } else {
            Function1 function1 = (Function1) aLambdaS495S0200000_22.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c943370aY0.LIZ());
            sb.append(' ');
            sb.append(c943370aY0.LIZIZ());
            function1.invoke(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Pair<Integer, Integer> pair = (Pair) obj;
        ((DetailLivePreviewContainer) aLambdaS495S0200000_22.l1).LIZ((Room) aLambdaS495S0200000_22.l0, pair);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoSizeChanged (");
        sb.append(pair);
        sb.append(')');
        C0ZTD.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        ILivePlayerClient iLivePlayerClient;
        LivePlayerWidget livePlayerWidget = (LivePlayerWidget) aLambdaS495S0200000_22.l1;
        if ((!livePlayerWidget.q || !((Ref.BooleanRef) aLambdaS495S0200000_22.l0).element) && (iLivePlayerClient = livePlayerWidget.u) != null && !iLivePlayerClient.getHasFirstFrame()) {
            ((LivePlayerWidget) aLambdaS495S0200000_22.l1).Yh();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Intrinsics.checkNotNullParameter((TapEvent) obj, "<unused var>");
        Function1<String, Unit> function1 = UtilsOpenKt.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://webcast_redirect?entry=community_live_publish&url_query=");
        sb.append(C0HPG.LIZ("enter_from=live_trend&_pia_=1"));
        function1.invoke(StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("button_name", "highlight_reply_manage");
        UtilsReportKt.LIZIZ("livesdk_live_trend_page_history_manage_panel_click", linkedHashMap, (InterfaceC948580agP) aLambdaS495S0200000_22.l0);
        ((Function0) aLambdaS495S0200000_22.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        if (!AccountProxyService.userService().isLogin()) {
            ALogger.i("preview_digg", "userDigg, but user isn't login");
        } else if (((PreviewInteractLikeWidget) aLambdaS495S0200000_22.l1).vi()) {
            ALogger.i("preview_digg", "userDigg, but isRoomAuthDisableDigg");
        } else {
            C922050Zzc unRecyclableData = ((PreviewInteractLikeWidget) aLambdaS495S0200000_22.l1).getUnRecyclableData();
            if (unRecyclableData != null) {
                unRecyclableData.LJIILLIIL = true;
            }
            Room room = (Room) aLambdaS495S0200000_22.l0;
            if (room != null) {
                PreviewInteractLikeWidget previewInteractLikeWidget = (PreviewInteractLikeWidget) aLambdaS495S0200000_22.l1;
                long j = room.diggCount + 1;
                room.diggCount = j;
                previewInteractLikeWidget.wi(j);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        UserLiveStatus status = (UserLiveStatus) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        User user = (User) aLambdaS495S0200000_22.l0;
        long j = user.roomId;
        user.roomId = status.LIZJ();
        User user2 = (User) aLambdaS495S0200000_22.l0;
        long j2 = user2.liveStatus;
        user2.liveStatus = status.getLiveStatus();
        SelfFollowingRelationFragment selfFollowingRelationFragment = (SelfFollowingRelationFragment) aLambdaS495S0200000_22.l1;
        long liveStatus = status.getLiveStatus();
        long jLIZJ = status.LIZJ();
        selfFollowingRelationFragment.getClass();
        if ((j2 != liveStatus || j != jLIZJ) && liveStatus != 0) {
            ((SelfFollowingRelationFragment) aLambdaS495S0200000_22.l1).sW().LJJIJIL(status, (User) aLambdaS495S0200000_22.l0);
        }
        SelfFollowingRelationFragment selfFollowingRelationFragment2 = (SelfFollowingRelationFragment) aLambdaS495S0200000_22.l1;
        User user3 = (User) aLambdaS495S0200000_22.l0;
        selfFollowingRelationFragment2.getClass();
        SelfFollowingRelationFragment.AW(user3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        C948680agZ c948680agZ;
        ArrayList<C948680agZ> paidLive;
        int iIntValue = ((Number) obj).intValue();
        HTSLivePaidLiveContainer hTSLivePaidLiveContainer = (HTSLivePaidLiveContainer) ((Function0) aLambdaS495S0200000_22.l0).invoke();
        if (hTSLivePaidLiveContainer != null && (paidLive = hTSLivePaidLiveContainer.getPaidLive()) != null) {
            c948680agZ = paidLive.get(iIntValue);
            if (c948680agZ == null || (strLJIILIIL = c948680agZ.LJIILIIL()) == null) {
            }
            ALambdaS41S0301000_22 aLambdaS41S0301000_22 = new ALambdaS41S0301000_22(c948680agZ, (C948680agZ) aLambdaS495S0200000_22.l0, (Function0<HTSLivePaidLiveContainer>) iIntValue, (int) aLambdaS495S0200000_22.l1, (Function1<? super Function1<? super HTSLivePaidLiveContainer, HTSLivePaidLiveContainer>, Unit>) 0);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("id_type", 1), TuplesKt.to("id", strLJIILIIL));
            Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            C950340ajF.LIZ(new C950390ajK(Boolean.TRUE, "https://webcast.amemv.com/webcast/room/paid_live_view_right/", "GET", null, TypeIntrinsics.asMutableMap(mapMutableMapOf), null, 8168), new ALambdaS906S0100000_22(aLambdaS41S0301000_22, (Function1<? super String, Unit>) 47));
            return Unit.INSTANCE;
        }
        c948680agZ = null;
        String strLJIILIIL = "";
        ALambdaS41S0301000_22 aLambdaS41S0301000_222 = new ALambdaS41S0301000_22(c948680agZ, (C948680agZ) aLambdaS495S0200000_22.l0, (Function0<HTSLivePaidLiveContainer>) iIntValue, (int) aLambdaS495S0200000_22.l1, (Function1<? super Function1<? super HTSLivePaidLiveContainer, HTSLivePaidLiveContainer>, Unit>) 0);
        Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("id_type", 1), TuplesKt.to("id", strLJIILIIL));
        Intrinsics.checkNotNull(mapMutableMapOf2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        C950340ajF.LIZ(new C950390ajK(Boolean.TRUE, "https://webcast.amemv.com/webcast/room/paid_live_view_right/", "GET", null, TypeIntrinsics.asMutableMap(mapMutableMapOf2), null, 8168), new ALambdaS906S0100000_22(aLambdaS41S0301000_222, (Function1<? super String, Unit>) 47));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        UserLiveStatus status = (UserLiveStatus) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        User user = (User) aLambdaS495S0200000_22.l0;
        long j = user.roomId;
        user.roomId = status.LIZJ();
        User user2 = (User) aLambdaS495S0200000_22.l0;
        long j2 = user2.liveStatus;
        user2.liveStatus = status.getLiveStatus();
        LiveFeedHelper liveFeedHelper = (LiveFeedHelper) aLambdaS495S0200000_22.l1;
        long liveStatus = status.getLiveStatus();
        long jLIZJ = status.LIZJ();
        liveFeedHelper.getClass();
        if ((j2 != liveStatus || j != jLIZJ) && liveStatus != 0) {
            ((LiveFeedHelper) aLambdaS495S0200000_22.l1).LJI().LJJIJIL(status, (User) aLambdaS495S0200000_22.l0);
        }
        LiveFeedHelper liveFeedHelper2 = (LiveFeedHelper) aLambdaS495S0200000_22.l1;
        User user3 = (User) aLambdaS495S0200000_22.l0;
        liveFeedHelper2.getClass();
        LiveFeedHelper.LJIIL(user3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        ILivePlayerClient client;
        IRoomEventHub eventHub;
        LifecycleOwner owner = (LifecycleOwner) obj;
        Intrinsics.checkNotNullParameter(owner, "owner");
        MultiTabPreloadView multiTabPreloadView = (MultiTabPreloadView) aLambdaS495S0200000_22.l1;
        Room room = (Room) aLambdaS495S0200000_22.l0;
        LivePlayerView livePlayerView = multiTabPreloadView.b;
        if (livePlayerView != null && (client = livePlayerView.getClient()) != null && (eventHub = client.getEventHub()) != null) {
            MutableLiveData<Pair<Integer, Integer>> videoSizeChanged = eventHub.getVideoSizeChanged();
            if (videoSizeChanged != null) {
                videoSizeChanged.observe(owner, new C509890JsO(new ALambdaS495S0200000_22(multiTabPreloadView, room, 113)));
            }
            MutableLiveData<Boolean> firstFrame = eventHub.getFirstFrame();
            if (firstFrame != null) {
                firstFrame.observe(owner, new C509890JsO(new ALambdaS906S0100000_22(multiTabPreloadView, 607)));
            }
            MutableLiveData<String> playerMediaError = eventHub.getPlayerMediaError();
            if (playerMediaError != null) {
                playerMediaError.observe(owner, new C509890JsO(new ALambdaS906S0100000_22(multiTabPreloadView, 608)));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) throws JSONException {
        Response response = (Response) obj;
        Bundle bundle = (Bundle) aLambdaS495S0200000_22.l0;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("msgType", 110);
            String strLIZ = ((C950510ajW) response.data).LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            jSONObject.putOpt("msgContent", new JSONObject(strLIZ));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.sol.sha.PersonalKaraokeStationSharePackage$Companion$fetchImCardContent$disposable$1", "inv1", "org/json/JSONException", ProfileManager.VERSION);
        }
        bundle.putString("im_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        bundle.putBoolean("data_ready", true);
        Function1 function1 = (Function1) aLambdaS495S0200000_22.l1;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$12(kotlin.jvm.internal.ALambdaS495S0200000_22 r4, java.lang.Object r5) {
        /*
            X.0aiU r5 = (X.C949870aiU) r5
            java.lang.String r0 = "res"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Class<X.0agL> r1 = X.C948540agL.class
            X.0aiT r0 = r5.LIZIZ
            if (r0 == 0) goto L4d
            java.lang.String r0 = r0.LIZJ
        Lf:
            java.util.Map r3 = X.C950530ajY.LJI(r1, r0)
            java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3
            java.lang.String r2 = "data"
            java.lang.Object r0 = r3.get(r2)
            if (r0 == 0) goto L43
            java.lang.String r0 = "status_code"
            java.lang.Object r1 = r3.get(r0)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r0 = r1.intValue()
            if (r0 != 0) goto L43
            java.lang.Object r2 = r3.get(r2)
            java.lang.Object r1 = r4.l1
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Any"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            r1.invoke(r2)
        L40:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L43:
            java.lang.Object r1 = r4.l0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.String r0 = "fetch fail"
            r1.invoke(r0)
            goto L40
        L4d:
            r0 = 0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS495S0200000_22.invoke$12(kotlin.jvm.internal.ALambdaS495S0200000_22, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$120(kotlin.jvm.internal.ALambdaS495S0200000_22 r5, java.lang.Object r6) {
        /*
            androidx.lifecycle.LifecycleOwner r6 = (androidx.lifecycle.LifecycleOwner) r6
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.o.oplayer.client.live.DLiveAbility r0 = (com.ss.android.ugc.aweme.o.oplayer.client.live.DLiveAbility) r0
            r0.LLJJ(r6)
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.o.oplayer.client.live.DLiveAbility r0 = (com.ss.android.ugc.aweme.o.oplayer.client.live.DLiveAbility) r0
            X.0aUy r0 = r0.g
            if (r0 == 0) goto L21
            com.bytedance.android.livesdkapi.roomplayer.LivePlayerView r1 = r0.getPlayerView()
            if (r1 == 0) goto L21
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r1.setBackgroundColor(r0)
        L21:
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.o.oplayer.client.live.DLiveAbility r0 = (com.ss.android.ugc.aweme.o.oplayer.client.live.DLiveAbility) r0
            X.0aUy r0 = r0.g
            if (r0 == 0) goto L53
            com.bytedance.android.livesdkapi.roomplayer.LivePlayerView r4 = r0.getPlayerView()
            if (r4 == 0) goto L53
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.o.oplayer.client.live.DLiveAbility r0 = (com.ss.android.ugc.aweme.o.oplayer.client.live.DLiveAbility) r0
            com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig r0 = r0.a
            X.0Zeu r0 = r0.LJIIZILJ
            r3 = 0
            r2 = 2
            if (r0 == 0) goto L56
            com.ss.android.ugc.aweme.o.oplayer.config.RenderType r0 = r0.LIZIZ
            if (r0 == 0) goto L56
            int[] r1 = X.C941500aUz.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L50
            if (r1 == r2) goto L5f
            r0 = 3
            if (r1 != r0) goto L61
            r3 = 1
        L50:
            r4.setScaleType(r3)
        L53:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L56:
            java.lang.Object r0 = r5.l0
            X.0aUx r0 = (X.C941480aUx) r0
            boolean r0 = r0.LJ
            if (r0 == 0) goto L5f
            goto L50
        L5f:
            r3 = 2
            goto L50
        L61:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS495S0200000_22.invoke$120(kotlin.jvm.internal.ALambdaS495S0200000_22, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        DLiveAbility dLiveAbility;
        InterfaceC941490aUy interfaceC941490aUy;
        OILivePlayHelperService oILivePlayHelperServiceLIZLLL;
        FrameLayout v = (FrameLayout) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        DLiveAbility dLiveAbility2 = (DLiveAbility) aLambdaS495S0200000_22.l1;
        if (dLiveAbility2.g == null) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(OILivePlayHelperService.class, false);
            if (serviceFromMap != null) {
                oILivePlayHelperServiceLIZLLL = (OILivePlayHelperService) serviceFromMap;
            } else {
                oILivePlayHelperServiceLIZLLL = OLivePlayHelperServiceImpl.LIZLLL();
            }
            dLiveAbility2.g = oILivePlayHelperServiceLIZLLL.LIZIZ();
        }
        C941480aUx c941480aUx = (C941480aUx) aLambdaS495S0200000_22.l0;
        Room room = c941480aUx.LIZJ;
        if (room != null && (interfaceC941490aUy = (dLiveAbility = (DLiveAbility) aLambdaS495S0200000_22.l1).g) != null) {
            interfaceC941490aUy.LIZ(c941480aUx.LIZIZ, room, v, c941480aUx.LIZLLL, new ALambdaS495S0200000_22(dLiveAbility, c941480aUx, 120));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        String str;
        VSEpisodeStruct episodeStruct;
        Episode episode;
        EpisodeVideo episodeVideo;
        EpisodeVideoModelContainer episodeVideoModelContainer;
        C937500aOX builder = (C937500aOX) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.getClass();
        Aweme aweme = ((SearchLiveReplayCore) aLambdaS495S0200000_22.l1).getDataProvider().f;
        if (aweme != null && (episodeStruct = aweme.getEpisodeStruct()) != null && (episode = episodeStruct.episode) != null && (episodeVideo = episode.video) != null && (episodeVideoModelContainer = episodeVideo.playInfo) != null) {
            str = episodeVideoModelContainer.json;
        } else {
            str = null;
        }
        builder.LIZJ = str;
        if (((SearchLiveReplayCore) aLambdaS495S0200000_22.l1).l) {
            builder.LIZLLL = Boolean.TRUE;
            C072D.LIZ = ((IReplayPlayerHelper) aLambdaS495S0200000_22.l0).getVideoSnapshotInfo();
            ((IReplayPlayerHelper) aLambdaS495S0200000_22.l0).setReleaseEnable(false);
        } else {
            builder.LIZLLL = Boolean.FALSE;
            ((IReplayPlayerHelper) aLambdaS495S0200000_22.l0).setReleaseEnable(true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$17(kotlin.jvm.internal.ALambdaS495S0200000_22 r5, java.lang.Object r6) {
        /*
            X.0aiU r6 = (X.C949870aiU) r6
            java.lang.String r0 = "res"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Class<X.0ai7> r1 = X.C949640ai7.class
            X.0aiT r0 = r6.LIZIZ
            if (r0 == 0) goto L54
            java.lang.String r0 = r0.LIZJ
        Lf:
            java.util.Map r4 = X.C950530ajY.LJI(r1, r0)
            java.util.LinkedHashMap r4 = (java.util.LinkedHashMap) r4
            java.lang.String r3 = "data"
            java.lang.Object r0 = r4.get(r3)
            if (r0 == 0) goto L45
            java.lang.String r0 = "status_code"
            java.lang.Object r1 = r4.get(r0)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r0 = r1.intValue()
            if (r0 != 0) goto L45
            java.lang.Object r2 = r5.l1
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            if (r2 == 0) goto L42
            java.lang.Object r1 = r4.get(r3)
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.dynamic.model.AppointmentIMShareData"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            r2.invoke(r1)
        L42:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L45:
            java.lang.String r0 = "网络错误，请稍后重试"
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            java.lang.Object r0 = r5.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L42
            r0.invoke()
            goto L42
        L54:
            r0 = 0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS495S0200000_22.invoke$17(kotlin.jvm.internal.ALambdaS495S0200000_22, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        String strLIZ;
        C941030aUE c941030aUE = (C941030aUE) obj;
        if (((C945150aas) c941030aUE.data).LIZIZ() != null && (!r0.isEmpty()) && (strLIZ = ((C945150aas) c941030aUE.data).LIZ()) != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
            Function2 function2 = (Function2) aLambdaS495S0200000_22.l1;
            String strLIZ2 = ((C945150aas) c941030aUE.data).LIZ();
            Intrinsics.checkNotNullExpressionValue(strLIZ2, "getUri(...)");
            String str = ((C945150aas) c941030aUE.data).LIZIZ().get(0);
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            function2.invoke(strLIZ2, str);
        } else {
            Function1 function1 = (Function1) aLambdaS495S0200000_22.l0;
            if (function1 != null) {
                function1.invoke(new Throwable("uri or url list is empty"));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        C955810as4 it = (C955810as4) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("调用面板update run, 状态: ");
        sb.append(it);
        ALogger.i("NewUserProfile_ProfilePre", StringBuilderCache.release(sb));
        NewLiveProfileDialogFragment newLiveProfileDialogFragment = (NewLiveProfileDialogFragment) aLambdaS495S0200000_22.l1;
        newLiveProfileDialogFragment.shouldUpdate = true;
        newLiveProfileDialogFragment.response = (C1430760nE7) aLambdaS495S0200000_22.l0;
        NewProfileInfoViewModel mNewProfileInfoViewModel = newLiveProfileDialogFragment.getMNewProfileInfoViewModel();
        mNewProfileInfoViewModel.d = mNewProfileInfoViewModel.f;
        mNewProfileInfoViewModel.e = mNewProfileInfoViewModel.h;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("savePreUser, User: ");
        sb2.append(mNewProfileInfoViewModel.e);
        sb2.append(", ProfileUser: ");
        sb2.append(mNewProfileInfoViewModel.d);
        ALogger.i("NewUserProfile_ProfilePre", StringBuilderCache.release(sb2));
        ((NewLiveProfileDialogFragment) aLambdaS495S0200000_22.l1).getMNewProfileInfoViewModel().gl1((C1430760nE7) aLambdaS495S0200000_22.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        long j;
        int i;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI;
        C941030aUE response = (C941030aUE) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        InterfaceC956770atc interfaceC956770atcLIZIZ = C0BZY.LIZIZ(null, 3);
        if (interfaceC956770atcLIZIZ != null && (interfaceC1162204ZtLJI = interfaceC956770atcLIZIZ.LJI()) != null) {
            interfaceC1162204ZtLJI.setValue(Boolean.TRUE);
        }
        if (response.statusCode == 0) {
            InterfaceC956770atc interfaceC956770atcLIZIZ2 = C0BZY.LIZIZ(((ProfileServiceWidget) aLambdaS495S0200000_22.l1).dataCenter, 2);
            if (interfaceC956770atcLIZIZ2 != null) {
                SetProfileModeEvent setProfileModeEvent = (SetProfileModeEvent) aLambdaS495S0200000_22.l0;
                InterfaceC1162204Zt<Integer> interfaceC1162204ZtLIZLLL = interfaceC956770atcLIZIZ2.LIZLLL();
                if (interfaceC1162204ZtLIZLLL != null) {
                    if (setProfileModeEvent != null) {
                        i = (int) setProfileModeEvent.LIZIZ;
                    } else {
                        i = 0;
                    }
                    interfaceC1162204ZtLIZLLL.setValue(Integer.valueOf(i));
                }
                InterfaceC1162204Zt<Long> interfaceC1162204ZtLJII = interfaceC956770atcLIZIZ2.LJII();
                long j2 = 0;
                if (interfaceC1162204ZtLJII != null) {
                    if (setProfileModeEvent != null) {
                        j = setProfileModeEvent.LIZJ;
                    } else {
                        j = 0;
                    }
                    interfaceC1162204ZtLJII.setValue(Long.valueOf(j));
                }
                InterfaceC1162204Zt<Long> interfaceC1162204ZtLIZIZ = interfaceC956770atcLIZIZ2.LIZIZ();
                if (interfaceC1162204ZtLIZIZ != null) {
                    if (setProfileModeEvent != null) {
                        j2 = setProfileModeEvent.LIZLLL;
                    }
                    interfaceC1162204ZtLIZIZ.setValue(Long.valueOf(j2));
                }
            }
            ToastUtil.centerToast("操作成功");
        } else {
            ToastUtil.centerToast("服务异常，请稍后重试");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Unit unit;
        DiffUtil.DiffResult diffResult = (DiffUtil.DiffResult) obj;
        Intrinsics.checkNotNullParameter(diffResult, "diffResult");
        List<C0BJ6> list = ((ProfileGroupLiveMemberComponent) aLambdaS495S0200000_22.l1).LIZJ;
        if (list != null) {
            list.clear();
        }
        List<C0BJ6> list2 = ((ProfileGroupLiveMemberComponent) aLambdaS495S0200000_22.l1).LIZJ;
        if (list2 != null) {
            list2.addAll((List) aLambdaS495S0200000_22.l0);
        }
        try {
            C849740XEz c849740XEz = ((ProfileGroupLiveMemberComponent) aLambdaS495S0200000_22.l1).LIZIZ;
            if (c849740XEz != null) {
                diffResult.dispatchUpdatesTo(c849740XEz);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.pr.ui.com3.des1.ProfileGroupLiveMemberComponent$update$1$2$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("save bitmap error: ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        ALogger.e("GroupPhotoShareLayoutViewHolder", StringBuilderCache.release(sb));
        ToastUtil.centerToast(R.string.__res_0x7f11999e);
        Function0 function0 = (Function0) aLambdaS495S0200000_22.l0;
        if (function0 != null) {
            function0.invoke();
        }
        Disposable disposable = ((GroupPhotoShareLayoutViewHolder) aLambdaS495S0200000_22.l1).LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        ((GroupPhotoShareLayoutViewHolder) aLambdaS495S0200000_22.l1).LIZJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Map ab_keys = (Map) obj;
        Intrinsics.checkNotNullParameter(ab_keys, "ab_keys");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("ab_keys", ab_keys);
        Map querys = (Map) aLambdaS495S0200000_22.l1;
        Map linkedHashMap2 = (Map) aLambdaS495S0200000_22.l0;
        Intrinsics.checkNotNullParameter(querys, "querys");
        String str = "https://live-ueo.bytedance.net";
        if (!Intrinsics.areEqual("prod", "boe") && !Intrinsics.areEqual("prod", "ppe")) {
            str = "https://webcast.amemv.com";
        }
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap();
        }
        Intrinsics.checkNotNull(linkedHashMap2);
        linkedHashMap2.put("Content-Type", "application/json");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("/webcast/strategy/setting/");
        return new Promise(new ALambdaS959S0100000_22(new C950390ajK(Boolean.TRUE, StringBuilderCache.release(sb), "POST", linkedHashMap, querys, linkedHashMap2, 8128), 12));
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        String xTtLogId;
        String idStr;
        CustomApiServerException customApiServerException;
        Throwable th = (Throwable) obj;
        ExceptionUtils.handleException(((LiveAudienceEndFragment) aLambdaS495S0200000_22.l1).getContext(), th);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(((Room) aLambdaS495S0200000_22.l0).getId());
        sb.append("] render failed!  ");
        Intrinsics.checkNotNull(th);
        sb.append(ErrorUtilsKt.errorMsg(th));
        ALogger.d("audience_live_end_page", StringBuilderCache.release(sb));
        LiveAudienceEndFragment liveAudienceEndFragment = (LiveAudienceEndFragment) aLambdaS495S0200000_22.l1;
        if (!(th instanceof CustomApiServerException) || (customApiServerException = (CustomApiServerException) th) == null || (xTtLogId = customApiServerException.getXTtLogId()) == null) {
            xTtLogId = "";
        }
        com.bytedance.android.live.base.model.user.User owner = ((Room) aLambdaS495S0200000_22.l0).getOwner();
        if (owner != null) {
            idStr = owner.getIdStr();
        } else {
            idStr = null;
        }
        liveAudienceEndFragment.getClass();
        LiveAudienceEndFragment.uV(null, xTtLogId, idStr);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        String xTtLogId;
        String idStr;
        CustomApiServerException customApiServerException;
        Throwable th = (Throwable) obj;
        ExceptionUtils.handleException(((LiveAudienceEndFragment) aLambdaS495S0200000_22.l1).getContext(), th);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(((Room) aLambdaS495S0200000_22.l0).getId());
        sb.append("] render failed!  ");
        Intrinsics.checkNotNull(th);
        sb.append(ErrorUtilsKt.errorMsg(th));
        ALogger.d("audience_live_end_page", StringBuilderCache.release(sb));
        LiveAudienceEndFragment liveAudienceEndFragment = (LiveAudienceEndFragment) aLambdaS495S0200000_22.l1;
        if (!(th instanceof CustomApiServerException) || (customApiServerException = (CustomApiServerException) th) == null || (xTtLogId = customApiServerException.getXTtLogId()) == null) {
            xTtLogId = "";
        }
        com.bytedance.android.live.base.model.user.User owner = ((Room) aLambdaS495S0200000_22.l0).getOwner();
        if (owner != null) {
            idStr = owner.getIdStr();
        } else {
            idStr = null;
        }
        liveAudienceEndFragment.getClass();
        LiveAudienceEndFragment.uV(null, xTtLogId, idStr);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        LiveEndTitleWidget liveEndTitleWidget = (LiveEndTitleWidget) aLambdaS495S0200000_22.l1;
        liveEndTitleWidget.U = true;
        TextView textView = liveEndTitleWidget.S;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("announcementSubscribeDescTv");
            textView = null;
        }
        textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b1bc));
        ImageView imageView2 = ((LiveEndTitleWidget) aLambdaS495S0200000_22.l1).R;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("announcementSubscribeIv");
        } else {
            imageView = imageView2;
        }
        imageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086c01));
        ((LiveEndTitleWidget) aLambdaS495S0200000_22.l1).Ch((Room) aLambdaS495S0200000_22.l0, "livesdk_update_reward_button_show");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        String xTtLogId;
        CustomApiServerException customApiServerException;
        Throwable th = (Throwable) obj;
        ExceptionUtils.handleException(((RTSLiveEndFetchService) aLambdaS495S0200000_22.l1).LIZJ, th);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(((C947050adw) aLambdaS495S0200000_22.l0).LIZIZ);
        sb.append("] render failed!  ");
        Intrinsics.checkNotNull(th);
        sb.append(ErrorUtilsKt.errorMsg(th));
        ALogger.d("audience_live_end_page_relax", StringBuilderCache.release(sb));
        RTSLiveEndFetchService rTSLiveEndFetchService = (RTSLiveEndFetchService) aLambdaS495S0200000_22.l1;
        if (!(th instanceof CustomApiServerException) || (customApiServerException = (CustomApiServerException) th) == null || (xTtLogId = customApiServerException.getXTtLogId()) == null) {
            xTtLogId = "";
        }
        String str = ((C947050adw) aLambdaS495S0200000_22.l0).LIZJ;
        rTSLiveEndFetchService.getClass();
        RTSLiveEndFetchService.LIZIZ(null, xTtLogId, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        String xTtLogId;
        CustomApiServerException customApiServerException;
        Throwable th = (Throwable) obj;
        ExceptionUtils.handleException(((RTSLiveEndFetchService) aLambdaS495S0200000_22.l1).LIZJ, th);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(((C947050adw) aLambdaS495S0200000_22.l0).LIZIZ);
        sb.append("] render failed!  ");
        Intrinsics.checkNotNull(th);
        sb.append(ErrorUtilsKt.errorMsg(th));
        ALogger.d("audience_live_end_page_relax", StringBuilderCache.release(sb));
        RTSLiveEndFetchService rTSLiveEndFetchService = (RTSLiveEndFetchService) aLambdaS495S0200000_22.l1;
        if (!(th instanceof CustomApiServerException) || (customApiServerException = (CustomApiServerException) th) == null || (xTtLogId = customApiServerException.getXTtLogId()) == null) {
            xTtLogId = "";
        }
        String str = ((C947050adw) aLambdaS495S0200000_22.l0).LIZJ;
        rTSLiveEndFetchService.getClass();
        RTSLiveEndFetchService.LIZIZ(null, xTtLogId, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        ((IFeedbackApi) LiveClient.get().getService(IFeedbackApi.class)).getLiveRoomFeedbackCard(((FeedbackCardMessage) aLambdaS495S0200000_22.l0).a, DataCenterExtensionsKt.room(((LiveRoomFeedbackConditionObserver) aLambdaS495S0200000_22.l1).getDataCenter()).getRoomId()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22((LiveRoomFeedbackConditionObserver) aLambdaS495S0200000_22.l1, 192), 79), new AConsumerS109S0100000_22((Function1) AFLambdaS369S0000000_15.get$arr$(125), 79));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        ((IFeedbackApi) LiveClient.get().getService(IFeedbackApi.class)).getLiveRoomFeedbackCard(((FeedbackCardMessage) aLambdaS495S0200000_22.l0).a, DataCenterExtensionsKt.room(((FeedbackWithMessageService) aLambdaS495S0200000_22.l1).getDataCenter()).getRoomId()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22((FeedbackWithMessageService) aLambdaS495S0200000_22.l1, 218), 91), new AConsumerS109S0100000_22((Function1) AFLambdaS369S0000000_15.get$arr$(126), 91));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        long j = ((Ref.LongRef) aLambdaS495S0200000_22.l0).element;
        if (j > 0) {
            String str = ((ChatCarnivalView) aLambdaS495S0200000_22.l1).p.format(Long.valueOf(j));
            TextView textView = ((ChatCarnivalView) aLambdaS495S0200000_22.l1).k;
            String str2 = String.format("%1s", Arrays.copyOf(new Object[]{str}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView.setText(str2);
            ((Ref.LongRef) aLambdaS495S0200000_22.l0).element -= 1000;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        String anchorId;
        ExposureEvent e = (ExposureEvent) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        if (((Boolean) ((Function0) aLambdaS495S0200000_22.l1).invoke()).booleanValue()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS495S0200000_22.l0;
            if (interfaceC948580agP == null || (anchorId = interfaceC948580agP.getAnchorId()) == null) {
                anchorId = "";
            }
            linkedHashMap.put("anchor_id", anchorId);
            linkedHashMap.put("click_area", "btn");
            UtilsReportKt.LIZIZ("livesdk_anchor_fans_selected_open_guide_show", linkedHashMap, (InterfaceC948580agP) aLambdaS495S0200000_22.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        IPaidLivePresenter iPaidLivePresenter;
        LifecycleOwner owner = (LifecycleOwner) obj;
        Intrinsics.checkNotNullParameter(owner, "owner");
        ((VSLivePreviewViewHolder) aLambdaS495S0200000_22.l1).p2(owner);
        IMessageManager iMessageManager = ((VSLivePreviewViewHolder) aLambdaS495S0200000_22.l1).H;
        if (iMessageManager != null) {
            iMessageManager.startMessage();
        }
        VSLivePreviewViewHolder vSLivePreviewViewHolder = (VSLivePreviewViewHolder) aLambdaS495S0200000_22.l1;
        Room room = (Room) aLambdaS495S0200000_22.l0;
        vSLivePreviewViewHolder.getClass();
        if (room.isPaidRoom()) {
            IPaidLivePresenter iPaidLivePresenter2 = vSLivePreviewViewHolder.D;
            if (iPaidLivePresenter2 != null) {
                iPaidLivePresenter2.LJ(false);
            }
            ILivePlayerClient iLivePlayerClient = vSLivePreviewViewHolder.A;
            if (iLivePlayerClient != null && (iPaidLivePresenter = vSLivePreviewViewHolder.D) != null) {
                iPaidLivePresenter.LJFF(iLivePlayerClient, Boolean.TRUE);
            }
            vSLivePreviewViewHolder.s2();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        int i;
        Boolean bool;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Map<String, Object> settings = ((C947490aee) aLambdaS495S0200000_22.l0).LIZJ.getSettings();
        int i2 = 0;
        if (zBooleanValue || !((C947490aee) aLambdaS495S0200000_22.l0).LJIILIIL.invoke().booleanValue() || (bool = (Boolean) settings.get("live_end_recommend_log_live_show_new")) == null || !bool.booleanValue()) {
            if (((C947490aee) aLambdaS495S0200000_22.l0).LJII.invoke() == ShowRecommendHeight.OneLine) {
                i = 2;
            } else {
                i = 4;
            }
            Iterable<Room> iterable = (Iterable) ((Function0) aLambdaS495S0200000_22.l1).invoke();
            C947490aee c947490aee = (C947490aee) aLambdaS495S0200000_22.l0;
            for (Room room : iterable) {
                if (i2 < i) {
                    c947490aee.LIZ.LJI(room, i2);
                    i2++;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        boolean zLIZ;
        Room room;
        Room room2;
        OfficialChannelInfo officialChannelInfo;
        InterfaceC947210aeC interfaceC947210aeC;
        InterfaceC947220aeD roomInfo;
        C947190aeA c947190aeA = (C947190aeA) ((WeakReference) aLambdaS495S0200000_22.l1).get();
        if (c947190aeA != null && (interfaceC947210aeC = c947190aeA.LIZ) != null && (roomInfo = interfaceC947210aeC.getRoomInfo()) != null) {
            zLIZ = roomInfo.LIZ();
        } else {
            zLIZ = false;
        }
        if (zLIZ) {
            EndingPageAnchorInfo anchorInfo = ((LiveEndInfo) ((Ref.ObjectRef) aLambdaS495S0200000_22.l0).element).getAnchorInfo();
            if (anchorInfo == null || (room2 = anchorInfo.getRoom()) == null || (officialChannelInfo = room2.officialChannelInfo) == null) {
                return null;
            }
            return officialChannelInfo.channelUser;
        }
        EndingPageAnchorInfo anchorInfo2 = ((LiveEndInfo) ((Ref.ObjectRef) aLambdaS495S0200000_22.l0).element).getAnchorInfo();
        if (anchorInfo2 == null || (room = anchorInfo2.getRoom()) == null) {
            return null;
        }
        return room.getOwner();
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        LivePlayerView playerView;
        ILivePlayerClient client;
        LifecycleOwner owner = (LifecycleOwner) obj;
        Intrinsics.checkNotNullParameter(owner, "owner");
        ((SearchLiveCore) aLambdaS495S0200000_22.l1).getStatusDelegate().onLoading();
        ((SearchLiveCore) aLambdaS495S0200000_22.l1).LJJIIJ(owner);
        ((SearchLiveCore) aLambdaS495S0200000_22.l1).LJIJ();
        InterfaceC909240Zex livePlayHelperOpt = ((SearchLiveCore) aLambdaS495S0200000_22.l1).getLivePlayHelperOpt();
        if (livePlayHelperOpt != null && (playerView = livePlayHelperOpt.getPlayerView()) != null && (client = playerView.getClient()) != null) {
            Room room = (Room) aLambdaS495S0200000_22.l0;
            SearchLiveCore searchLiveCore = (SearchLiveCore) aLambdaS495S0200000_22.l1;
            client.setGyroStatusInitial(VrPreviewUtils.getGyroInitialStatusForRoom(room));
            searchLiveCore.LJJII(client);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        ILivePlayerClient client;
        IRoomEventHub eventHub;
        LifecycleOwner owner = (LifecycleOwner) obj;
        Intrinsics.checkNotNullParameter(owner, "owner");
        DetailLivePreviewContainer detailLivePreviewContainer = (DetailLivePreviewContainer) aLambdaS495S0200000_22.l1;
        Room room = (Room) aLambdaS495S0200000_22.l0;
        LivePlayerView livePlayerView = detailLivePreviewContainer.b;
        if (livePlayerView != null && (client = livePlayerView.getClient()) != null && (eventHub = client.getEventHub()) != null) {
            MutableLiveData<Pair<Integer, Integer>> videoSizeChanged = eventHub.getVideoSizeChanged();
            if (videoSizeChanged != null) {
                videoSizeChanged.observe(owner, new C513870Jyo(new ALambdaS495S0200000_22(detailLivePreviewContainer, room, 83)));
            }
            MutableLiveData<Boolean> firstFrame = eventHub.getFirstFrame();
            if (firstFrame != null) {
                firstFrame.observe(owner, new C513870Jyo(new ALambdaS906S0100000_22(detailLivePreviewContainer, 356)));
            }
            MutableLiveData<String> playerMediaError = eventHub.getPlayerMediaError();
            if (playerMediaError != null) {
                playerMediaError.observe(owner, new C513870Jyo(AFLambdaS380S0000000_22.get$arr$(153)));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        int i;
        Activity activity = ViewUtils.getActivity((Context) aLambdaS495S0200000_22.l0);
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            i = R.string.__res_0x7f111a50;
        } else if (((NotInterestingCommonFeedReasonAction) aLambdaS495S0200000_22.l1).h == LongPressNotInterestingReason.DISLIKE_NO_REASON_IN_MENU) {
            i = R.string.__res_0x7f111a4e;
        } else {
            i = R.string.__res_0x7f111a4f;
        }
        DmtToast.makePositiveToast(activity, i).show();
        if (!TextUtils.equals("personal_homepage", ((NotInterestingCommonFeedReasonAction) aLambdaS495S0200000_22.l1).c) && !TextUtils.equals("others_homepage", ((NotInterestingCommonFeedReasonAction) aLambdaS495S0200000_22.l1).c) && !TextUtils.equals("chat", ((NotInterestingCommonFeedReasonAction) aLambdaS495S0200000_22.l1).c)) {
            NotInterestingCommonFeedReasonAction notInterestingCommonFeedReasonAction = (NotInterestingCommonFeedReasonAction) aLambdaS495S0200000_22.l1;
            EventBusWrapper.post(new DeleteAwemeEvent(notInterestingCommonFeedReasonAction.a.b, notInterestingCommonFeedReasonAction.c, "NotInterestingCommonFeedReasonAction.doClick"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        HTSLiveHistoryPrecipitationDetail hTSLiveHistoryPrecipitationDetailInvoke = ((C948120aff) aLambdaS495S0200000_22.l1).LIZIZ.invoke();
        if (zBooleanValue) {
            RequestKt.LIZ(((C948120aff) aLambdaS495S0200000_22.l1).LIZIZ.invoke().getRoomIdStr(), new ALambdaS83S0210000_22((Function2) aLambdaS495S0200000_22.l0, (Function2<? super HTSLiveHistoryPrecipitationDetail, ? super Boolean, Unit>) hTSLiveHistoryPrecipitationDetailInvoke, (HTSLiveHistoryPrecipitationDetail) zBooleanValue, true), false);
        } else {
            RequestKt.LIZIZ(((C948120aff) aLambdaS495S0200000_22.l1).LIZIZ.invoke().getRoomIdStr(), new ALambdaS83S0210000_22((Function2) aLambdaS495S0200000_22.l0, (Function2<? super HTSLiveHistoryPrecipitationDetail, ? super Boolean, Unit>) hTSLiveHistoryPrecipitationDetailInvoke, (HTSLiveHistoryPrecipitationDetail) zBooleanValue, true), false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        C903040ZNz c903040ZNz;
        C0ZO6 c0zo6 = (C0ZO6) obj;
        if ((c0zo6 instanceof C903040ZNz) && (c903040ZNz = (C903040ZNz) c0zo6) != null && c903040ZNz.LIZ) {
            final LivePreviewCoverWidget livePreviewCoverWidget = (LivePreviewCoverWidget) aLambdaS495S0200000_22.l1;
            if (!livePreviewCoverWidget.u && !livePreviewCoverWidget.v) {
                Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.feed.widget.LivePreviewCoverWidget$updateCoverImage$1
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<Bitmap> emitter) {
                        ILivePlayerClient iLivePlayerClient;
                        int width;
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        C0ZVG c0zvg = (C0ZVG) livePreviewCoverWidget.Nh(C0ZVG.class);
                        if (c0zvg != null && (iLivePlayerClient = c0zvg.c) != null && iLivePlayerClient.isPlaying() && (iLivePlayerClient.getRenderView() instanceof SurfaceView)) {
                            IRenderView renderView = iLivePlayerClient.getRenderView();
                            int height = 0;
                            if (renderView != null) {
                                width = renderView.getWidth();
                            } else {
                                width = 0;
                            }
                            IRenderView renderView2 = iLivePlayerClient.getRenderView();
                            if (renderView2 != null) {
                                height = renderView2.getHeight();
                            }
                            if (width != 0 && height != 0) {
                                boolean z = C903890ZRg.LIZ;
                                C902990ZNu c902990ZNu = (C902990ZNu) C903890ZRg.LIZ(new C902990ZNu(), "live_preview_cover_image_config");
                                float f = width;
                                int iRoundToInt = MathKt__MathJVMKt.roundToInt(c902990ZNu.LJ() * f);
                                float f2 = height;
                                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(c902990ZNu.LJFF() * f2);
                                int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(f * c902990ZNu.LIZLLL());
                                int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(f2 * c902990ZNu.LIZJ());
                                iLivePlayerClient.getBitmap(iRoundToInt3, iRoundToInt4, new Rect(iRoundToInt, iRoundToInt2, iRoundToInt + iRoundToInt3, iRoundToInt2 + iRoundToInt4), new ALambdaS495S0200000_22(c902990ZNu, (C902990ZNu) emitter, (ObservableEmitter<Bitmap>) 93));
                            }
                        }
                    }
                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS888S0100000_4(livePreviewCoverWidget, 234), 156), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(177), 156));
            }
            Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS495S0200000_22.l0).element;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        C903040ZNz c903040ZNz;
        LiveMode streamType;
        ILivePlayerClient iLivePlayerClient;
        C0ZO6 c0zo6 = (C0ZO6) obj;
        Boolean boolValueOf = null;
        if ((c0zo6 instanceof C903040ZNz) && (c903040ZNz = (C903040ZNz) c0zo6) != null && c903040ZNz.LIZ) {
            LivePreviewCoverWidget livePreviewCoverWidget = (LivePreviewCoverWidget) aLambdaS495S0200000_22.l1;
            BackgroundFrameBlurPreview backgroundFrameBlurPreview = livePreviewCoverWidget.f10157t;
            if (backgroundFrameBlurPreview != null) {
                C0ZVG c0zvg = (C0ZVG) livePreviewCoverWidget.Nh(C0ZVG.class);
                if (c0zvg != null) {
                    iLivePlayerClient = c0zvg.c;
                } else {
                    iLivePlayerClient = null;
                }
                backgroundFrameBlurPreview.LJ = iLivePlayerClient;
            }
            LivePreviewCoverWidget livePreviewCoverWidget2 = (LivePreviewCoverWidget) aLambdaS495S0200000_22.l1;
            BackgroundFrameBlurPreview backgroundFrameBlurPreview2 = livePreviewCoverWidget2.f10157t;
            if (backgroundFrameBlurPreview2 != null) {
                Room room = livePreviewCoverWidget2.p;
                if (room != null) {
                    streamType = room.getStreamType();
                } else {
                    streamType = null;
                }
                Room room2 = ((LivePreviewCoverWidget) aLambdaS495S0200000_22.l1).p;
                if (room2 != null) {
                    boolValueOf = Boolean.valueOf(room2.isMergeVSRoom());
                }
                backgroundFrameBlurPreview2.LIZIZ(streamType, boolValueOf);
            }
            Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS495S0200000_22.l0).element;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        ApiServerException apiServerException;
        Throwable th = (Throwable) obj;
        if ((th instanceof ApiServerException) && (apiServerException = (ApiServerException) th) != null) {
            C858630XfW.LIZIZ(apiServerException.getPrompt());
        } else {
            C858630XfW.LIZIZ("关注失败，请稍后重试");
        }
        ((PreviewBottomFollowWidget) aLambdaS495S0200000_22.l1).Gi((Room) aLambdaS495S0200000_22.l0);
        String mergeTag = ((PreviewBottomFollowWidget) aLambdaS495S0200000_22.l1).getMergeTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("roomid = ");
        sb.append(((PreviewBottomFollowWidget) aLambdaS495S0200000_22.l1).f10175t);
        sb.append("   follow_error  ");
        sb.append(th.getMessage());
        C1EWF.LIZIZ(4, mergeTag, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        C925450a56 c925450a56 = (C925450a56) obj;
        if (c925450a56 != null && AnchorV3ParamKt.isNotNullOrEmpty(c925450a56.LIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tagIcon ");
            sb.append(c925450a56.LJIIJ);
            sb.append(" recommendReason ");
            sb.append(c925450a56.LJIILIIL);
            sb.append(" tagText ");
            sb.append(c925450a56.LJIIJJI);
            sb.append(" tailTextColor ");
            sb.append(c925450a56.LJIIL);
            C1EWF.LIZIZ(4, "PreviewBottomUniversalSearchWidget", StringBuilderCache.release(sb));
            String str = PreviewBottomUniversalSearchWidget.L;
            PreviewBottomUniversalSearchWidget.M.put(((Long) aLambdaS495S0200000_22.l0).toString(), c925450a56);
            PreviewBottomUniversalSearchWidget previewBottomUniversalSearchWidget = (PreviewBottomUniversalSearchWidget) aLambdaS495S0200000_22.l1;
            if (!previewBottomUniversalSearchWidget.B) {
                previewBottomUniversalSearchWidget.Gi();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS495S0200000_22 r9, java.lang.Object r10) {
        /*
            java.lang.Number r10 = (java.lang.Number) r10
            long r7 = r10.longValue()
            java.lang.Object r0 = r9.l1
            X.0agP r0 = (X.InterfaceC948580agP) r0
            java.lang.String r1 = ""
            if (r0 == 0) goto L14
            java.lang.String r3 = r0.getUserId()
            if (r3 != 0) goto L15
        L14:
            r3 = r1
        L15:
            java.lang.Object r0 = r9.l1
            X.0agP r0 = (X.InterfaceC948580agP) r0
            if (r0 == 0) goto L21
            java.lang.String r6 = r0.getAnchorId()
            if (r6 != 0) goto L22
        L21:
            r6 = r1
        L22:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.lang.String r0 = "anchor_id"
            r4.put(r0, r6)
            r0 = 2
            kotlin.Pair[] r5 = new kotlin.Pair[r0]
            java.lang.String r2 = "eventName"
            java.lang.String r0 = "livesdk_personal_column_anchor_entrance_click"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
            r2 = 0
            r5[r2] = r0
            java.lang.String r0 = "params"
            kotlin.Pair r4 = kotlin.TuplesKt.to(r0, r4)
            r0 = 1
            r5[r0] = r4
            java.util.Map r4 = kotlin.collections.MapsKt.mutableMapOf(r5)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
            java.util.Map r4 = kotlin.jvm.internal.TypeIntrinsics.asMutableMap(r4)
            r0 = 14
            kotlin.jvm.internal.AFLambdaS356S0000000_4 r0 = kotlin.jvm.internal.AFLambdaS356S0000000_4.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS356S0000000_4 r0 = (kotlin.jvm.internal.AFLambdaS356S0000000_4) r0
            X.C949300ahZ.LIZ(r4, r0)
            r4 = 1
            int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            java.lang.String r5 = "&trans_status_bar=1&hide_nav_bar=1&hide_status_bar=0&status_bar_color=white&enable_latch=1&enable_preload=all"
            if (r0 != 0) goto Le5
            java.lang.Object r0 = r9.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r0 = r0.invoke()
            com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData r0 = (com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData) r0
            if (r0 == 0) goto L7f
            X.0agk r0 = r0.getAnchorColumn()
            if (r0 == 0) goto L7f
            java.lang.Integer r0 = r0.LIZIZ()
            if (r0 == 0) goto L7f
            int r2 = r0.intValue()
        L7f:
            r0 = 4
            java.lang.String r4 = "%26anchor_id%3D"
            if (r2 == r0) goto Lc4
            java.lang.Object r0 = r9.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r0 = r0.invoke()
            com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData r0 = (com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData) r0
            if (r0 == 0) goto L9c
            X.0agk r0 = r0.getAnchorColumn()
            if (r0 == 0) goto L9c
            java.lang.String r0 = r0.LIZJ()
            if (r0 != 0) goto L9d
        L9c:
            r0 = r1
        L9d:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto Lc4
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r2 = com.bytedance.android.dynamic.UtilsOpenKt.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "sslocal://webcast_lynxview?type=fullscreen&url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Fcommunity_anchor_lynx_douyin%2Fpages%2Fanchor_column%2Ftemplate.js%3Fstyle_type%3Dfullscreen%26enter_from%3Dlive_trend%26user_id%3D"
            r1.append(r0)
            r1.append(r3)
            r1.append(r4)
            r1.append(r6)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.invoke(r0)
        Lc1:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lc4:
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r2 = com.bytedance.android.dynamic.UtilsOpenKt.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "sslocal://webcast_lynxview?type=fullscreen&url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Fcommunity_anchor_lynx_douyin%2Fpages%2Fanchor_column_edit%2Ftemplate.js%3Fstyle_type%3Dfullscreen%26enter_from%3Dlive_trend%26user_id%3D"
            r1.append(r0)
            r1.append(r3)
            r1.append(r4)
            r1.append(r6)
            java.lang.String r0 = "%26android_soft_input_mode%3D48&trans_status_bar=1&hide_nav_bar=1&hide_status_bar=0&status_bar_color=white&enable_latch=1&enable_preload=all"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.invoke(r0)
            goto Lc1
        Le5:
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r2 = com.bytedance.android.dynamic.UtilsOpenKt.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "sslocal://webcast_lynxview?type=fullscreen&url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Fcommunity_anchor_lynx_douyin%2Fpages%2Fanchor_column_all%2Ftemplate.js%3Fstyle_type%3Dfullscreen%26enter_from%3Dlive_trend%26user_id%3D"
            r1.append(r0)
            r1.append(r3)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.invoke(r0)
            goto Lc1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS495S0200000_22.invoke$0(kotlin.jvm.internal.ALambdaS495S0200000_22, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$101(kotlin.jvm.internal.ALambdaS495S0200000_22 r10, java.lang.Object r11) {
        /*
            X.0ZrL r11 = (X.AbstractC916920ZrL) r11
            boolean r0 = r11 instanceof X.C916940ZrN
            r8 = 0
            if (r0 == 0) goto L2e
            r0 = r11
            X.0ZrN r0 = (X.C916940ZrN) r0
            boolean r0 = r0.LIZ
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r10.l0
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = (com.bytedance.livesdk.preview.viewmodel.VHPreviewContext) r0
            com.bytedance.livesdk.preview.enter.EnterRoomManager r0 = r0.q
            r0.getClass()
            com.bytedance.livesdk.preview.enter.EnterRoomManager$ExecuteManager r2 = new com.bytedance.livesdk.preview.enter.EnterRoomManager$ExecuteManager
            r2.<init>(r0)
            X.0Zwy r1 = new X.0Zwy
            java.lang.Object r0 = r10.l1
            com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.LiveAutoEnterGuideHandler r0 = (com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.LiveAutoEnterGuideHandler) r0
            r1.<init>()
            r2.LIZIZ(r1)
            r2.LIZ(r8)
        L2b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2e:
            boolean r0 = r11 instanceof X.C916930ZrM
            if (r0 == 0) goto L2b
            java.lang.Object r0 = r10.l1
            com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.LiveAutoEnterGuideHandler r0 = (com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.LiveAutoEnterGuideHandler) r0
            X.0ZxD r0 = r0.LJFF
            if (r0 == 0) goto L4c
            android.view.View r0 = r0.getView()
            if (r0 == 0) goto L4c
            android.content.Context r1 = r0.getContext()
            if (r1 == 0) goto L4c
            java.lang.String r0 = "accessibility"
            java.lang.Object r8 = r1.getSystemService(r0)
        L4c:
            boolean r0 = r8 instanceof android.view.accessibility.AccessibilityManager
            if (r0 == 0) goto L2b
            android.view.accessibility.AccessibilityManager r8 = (android.view.accessibility.AccessibilityManager) r8
            if (r8 == 0) goto L2b
            java.lang.Object r3 = r10.l1
            com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.LiveAutoEnterGuideHandler r3 = (com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.LiveAutoEnterGuideHandler) r3
            r3.getClass()
            r4 = 101307(0x18bbb, float:1.41961E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            r2 = 1
            if (r0 != 0) goto Lca
            java.lang.Object[] r9 = new java.lang.Object[r2]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1 = 0
            r9[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r0 != 0) goto Lca
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I)Ljava/util/List;"
            r11.<init>(r1, r0)
            r0 = -1446653901(0xffffffffa9c5d033, float:-8.784674E-14)
            r11.setHashTokenValue(r0)
            r11.psm = r1
            r5 = 101307(0x18bbb, float:1.41961E-40)
            java.lang.String r6 = "android/view/accessibility/AccessibilityManager"
            java.lang.String r7 = "getEnabledAccessibilityServiceList"
            java.lang.String r10 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto Lca
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        La1:
            java.lang.String r1 = "getEnabledAccessibilityServiceList(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L2b
            X.0ZxD r0 = r3.LJFF
            if (r0 == 0) goto L2b
            android.view.View r1 = r0.getView()
            if (r1 == 0) goto L2b
            r1.setImportantForAccessibility(r2)
            java.lang.String r0 = "自动进入直播间"
            r1.setContentDescription(r0)
            X.0Zx6 r0 = new X.0Zx6
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
            goto L2b
        Lca:
            java.util.List r0 = r8.getEnabledAccessibilityServiceList(r2)
            goto La1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS495S0200000_22.invoke$101(kotlin.jvm.internal.ALambdaS495S0200000_22, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0aW7, com.ss.android.videoshop.api.IVideoPlayListener, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        MutableLiveData<Integer> mutableLiveDataLLIIIILZ;
        MutableLiveData<Long> replayPaidCountDown;
        OILivePlayHelperService oILivePlayHelperServiceLIZLLL;
        FrameLayout v = (FrameLayout) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        DLiveAbility dLiveAbility = (DLiveAbility) aLambdaS495S0200000_22.l1;
        int i = 0;
        if (dLiveAbility.h == null) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(OILivePlayHelperService.class, false);
            if (serviceFromMap != null) {
                oILivePlayHelperServiceLIZLLL = (OILivePlayHelperService) serviceFromMap;
            } else {
                oILivePlayHelperServiceLIZLLL = OLivePlayHelperServiceImpl.LIZLLL();
            }
            dLiveAbility.h = oILivePlayHelperServiceLIZLLL.LIZ(v);
        }
        IReplayPlayerHelper iReplayPlayerHelper = ((DLiveAbility) aLambdaS495S0200000_22.l1).h;
        if (iReplayPlayerHelper != null) {
            C942170aW4 c942170aW4 = (C942170aW4) aLambdaS495S0200000_22.l0;
            iReplayPlayerHelper.LLII("ml_video", c942170aW4.LIZIZ, c942170aW4.LIZJ, c942170aW4.LIZLLL, c942170aW4.LJ, c942170aW4.LJFF, c942170aW4.LJI, c942170aW4.LJII, c942170aW4.LJIIIZ, false);
        }
        IReplayPlayerHelper iReplayPlayerHelper2 = ((DLiveAbility) aLambdaS495S0200000_22.l1).h;
        if (iReplayPlayerHelper2 != null) {
            C073G c073g = new C073G();
            if (!((C942170aW4) aLambdaS495S0200000_22.l0).LJIIIIZZ) {
                i = 2;
            }
            c073g.b = Integer.valueOf(i).intValue();
            iReplayPlayerHelper2.setPlayerConfiger(c073g);
        }
        Context context = v.getContext();
        if (context != null) {
            final DLiveAbility dLiveAbility2 = (DLiveAbility) aLambdaS495S0200000_22.l1;
            ?? r1 = new IVideoPlayListener.Stub() { // from class: X.0aW7
                @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
                public final void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                    super.onRenderStart(videoStateInquirer, playEntity);
                    dLiveAbility2.i.onRenderFirstFrame();
                }

                @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
                public final void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                    super.onVideoCompleted(videoStateInquirer, playEntity);
                    dLiveAbility2.i.onPlayCompleted();
                }

                @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
                public final void onError(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Error error) {
                    String string;
                    super.onError(videoStateInquirer, playEntity, error);
                    C942180aW5 c942180aW5 = dLiveAbility2.i;
                    if (error == null || (string = error.toString()) == null) {
                        string = "unknown";
                    }
                    c942180aW5.onPlayFailed(string);
                }

                @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
                public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i2, int i3) {
                    super.onProgressUpdate(videoStateInquirer, playEntity, i2, i3);
                    dLiveAbility2.i.LIZ(i2, i3);
                }
            };
            dLiveAbility2.j = r1;
            IReplayPlayerHelper iReplayPlayerHelper3 = dLiveAbility2.h;
            if (iReplayPlayerHelper3 != 0) {
                Intrinsics.checkNotNull(r1);
                iReplayPlayerHelper3.LLIIIL(context, r1);
            }
            IReplayPlayerHelper iReplayPlayerHelper4 = dLiveAbility2.h;
            if (iReplayPlayerHelper4 != null && (replayPaidCountDown = iReplayPlayerHelper4.getReplayPaidCountDown()) != null) {
                replayPaidCountDown.observeForever(new C1029150cmM(new ALambdaS906S0100000_22(dLiveAbility2, 634)));
            }
            IReplayPlayerHelper iReplayPlayerHelper5 = dLiveAbility2.h;
            if (iReplayPlayerHelper5 != null && (mutableLiveDataLLIIIILZ = iReplayPlayerHelper5.LLIIIILZ()) != null) {
                mutableLiveDataLLIIIILZ.observeForever(new C1029150cmM(new ALambdaS906S0100000_22(dLiveAbility2, 635)));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Object obj2;
        String str;
        Long longOrNull;
        TicketData ticketSession;
        Long lValueOf;
        IMainPaidLiveData iMainPaidLiveData;
        LiveSubscriberJsEvent liveSubscriberJsEvent = (LiveSubscriberJsEvent) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive ");
        sb.append(liveSubscriberJsEvent.LIZ);
        sb.append(" event, params:");
        sb.append(liveSubscriberJsEvent.getParams());
        C1EWD.LIZJ(3, "LiveAnnouncementXtabViewHolder", StringBuilderCache.release(sb));
        if (TextUtils.equals(liveSubscriberJsEvent.LIZ, "ticket_buy_success")) {
            Map<String, Object> params = liveSubscriberJsEvent.getParams();
            Long lValueOf2 = null;
            if (params != null) {
                obj2 = params.get("ticket_id");
            } else {
                obj2 = null;
            }
            if ((obj2 instanceof String) && (str = (String) obj2) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                FeedItem feedItem = (FeedItem) aLambdaS495S0200000_22.l0;
                LiveAnnouncementXtabViewHolder liveAnnouncementXtabViewHolder = (LiveAnnouncementXtabViewHolder) aLambdaS495S0200000_22.l1;
                long jLongValue = longOrNull.longValue();
                PaidLiveData paidLiveData = feedItem.paidLiveCard;
                if (paidLiveData != null && (iMainPaidLiveData = (IMainPaidLiveData) paidLiveData.castToOrNull(IMainPaidLiveData.class)) != null) {
                    ticketSession = iMainPaidLiveData.getTicketSession();
                    if (ticketSession != null && (jLongValue == ticketSession.ticketId || jLongValue == ticketSession.parentTicketSessionId)) {
                        PaidLiveData paidLiveData2 = feedItem.paidLiveCard;
                        if (paidLiveData2 != null) {
                            paidLiveData2.viewRight = 1;
                        }
                        liveAnnouncementXtabViewHolder.p2(feedItem);
                    }
                } else {
                    ticketSession = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("feedTicketId: ");
                if (ticketSession != null) {
                    lValueOf = Long.valueOf(ticketSession.ticketId);
                } else {
                    lValueOf = null;
                }
                sb2.append(lValueOf);
                sb2.append(", feedParentTicketId: ");
                if (ticketSession != null) {
                    lValueOf2 = Long.valueOf(ticketSession.parentTicketSessionId);
                }
                sb2.append(lValueOf2);
                C1EWD.LIZJ(3, "LiveAnnouncementXtabViewHolder", StringBuilderCache.release(sb2));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$18(kotlin.jvm.internal.ALambdaS495S0200000_22 r6, java.lang.Object r7) throws org.json.JSONException {
        /*
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Object r0 = r6.l1
            com.bytedance.android.live.browser.schema.core.strategy.BlockStateStrategy r0 = (com.bytedance.android.live.browser.schema.core.strategy.BlockStateStrategy) r0
            r0.getClass()
            java.lang.String r5 = "ug settings, key "
            java.lang.String r1 = "data."
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5f
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L5f
            r0.append(r7)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r4 = r0.toString()     // Catch: java.lang.Throwable -> L5f
            java.lang.Class<com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext> r0 = com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)     // Catch: java.lang.Throwable -> L5f
            com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext r1 = (com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext) r1     // Catch: java.lang.Throwable -> L5f
            r0 = 1
            java.lang.Object r3 = r1.getUgSettingsByKey(r0, r4)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r2 = "BlockStateStrategy"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5f
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L5f
            r1.append(r4)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r0 = ", value "
            r1.append(r0)     // Catch: java.lang.Throwable -> L5f
            r1.append(r3)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L5f
            X.C937270aOA.LIZ(r2, r0)     // Catch: java.lang.Throwable -> L5f
            if (r3 == 0) goto L51
            boolean r0 = r3 instanceof java.lang.Boolean     // Catch: java.lang.Throwable -> L5f
            if (r0 == 0) goto L4d
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch: java.lang.Throwable -> L5f
            goto L4e
        L4d:
            r3 = 0
        L4e:
            if (r3 == 0) goto L51
            goto L53
        L51:
            r0 = 0
            goto L57
        L53:
            boolean r0 = r3.booleanValue()     // Catch: java.lang.Throwable -> L5f
        L57:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L5f
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L5f
            goto L72
        L5f:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.l.bro1.sc.co.str.blo9"
            java.lang.String r2 = "gblsta1bk"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r2)
        L72:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L7b
            r2 = r1
        L7b:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r1 = r2.booleanValue()
            java.lang.Object r0 = r6.l0
            org.json.JSONObject r0 = (org.json.JSONObject) r0
            r0.put(r7, r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS495S0200000_22.invoke$18(kotlin.jvm.internal.ALambdaS495S0200000_22, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        final Effect effect = (Effect) obj;
        if (effect != null) {
            VrEffectDownloader vrEffectDownloader = (VrEffectDownloader) aLambdaS495S0200000_22.l1;
            if (vrEffectDownloader.LIZIZ < 0) {
                vrEffectDownloader.LIZIZ = System.currentTimeMillis();
            }
            String[] composerNodePaths = ((ILivePlayerClient) aLambdaS495S0200000_22.l0).getComposerNodePaths();
            if (composerNodePaths == null) {
                composerNodePaths = new String[0];
            }
            ArrayList arrayList = new ArrayList();
            for (String str : composerNodePaths) {
                Set<String> set = VrEffectDownloader.LJI;
                if (VrEffectDownloader.LJI.contains(str) && !Intrinsics.areEqual(str, effect.getUnzipPath())) {
                    arrayList.add(str);
                }
            }
            if (!arrayList.isEmpty()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove,path=");
                sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, ";", null, null, 0, null, null, 62, null));
                C0ZZ2.LIZJ("LiveVrEffect_VrEffectDownloader", StringBuilderCache.release(sb));
                ILivePlayerClient iLivePlayerClient = (ILivePlayerClient) aLambdaS495S0200000_22.l0;
                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                final VrEffectDownloader vrEffectDownloader2 = (VrEffectDownloader) aLambdaS495S0200000_22.l1;
                final ILivePlayerClient iLivePlayerClient2 = (ILivePlayerClient) aLambdaS495S0200000_22.l0;
                iLivePlayerClient.removeComposerNodes(strArr, new ComposerResult() { // from class: com.bytedance.android.live.platformplayer.effect.VrEffectDownloader$doDownloadEffect$1$1
                    @Override // com.bytedance.android.livesdkapi.roomplayer.ComposerResult
                    public final void onResult(int i) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("success removeEffect=");
                        sb2.append(i);
                        C0ZZ2.LJII("LiveVrEffect_VrEffectDownloader", StringBuilderCache.release(sb2));
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new VrEffectDownloader$doDownloadEffect$1$1$onResult$1(vrEffectDownloader2, iLivePlayerClient2, effect, null), 3, null);
                    }
                });
            } else {
                ((VrEffectDownloader) aLambdaS495S0200000_22.l1).LIZ((ILivePlayerClient) aLambdaS495S0200000_22.l0, effect.getUnzipPath(), effect.getTags());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        String scene;
        int curIndex;
        C954840aqV c954840aqVLIZIZ;
        DataCenter dataCenterBc;
        C078C c078c;
        C954840aqV c954840aqVLIZIZ2;
        DataCenter dataCenterBc2;
        C078C c078c2;
        LiveExternalScene liveExternalSceneNc;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C954580aq5) aLambdaS495S0200000_22.l1).LIZ.LIZIZ().jb1("shop", null);
        FragmentActivity activity = ((C954580aq5) aLambdaS495S0200000_22.l1).LIZJ.getActivity();
        if (activity != null) {
            C954580aq5 c954580aq5 = (C954580aq5) aLambdaS495S0200000_22.l1;
            Integer num = (Integer) aLambdaS495S0200000_22.l0;
            InterfaceC953360ao7 interfaceC953360ao7 = c954580aq5.LIZ;
            if (interfaceC953360ao7 != null && (c954840aqVLIZIZ2 = interfaceC953360ao7.LIZIZ()) != null && (dataCenterBc2 = c954840aqVLIZIZ2.Bc()) != null && (c078c2 = (C078C) dataCenterBc2.get("data_live_exter_config_judger", (String) null)) != null && (liveExternalSceneNc = c078c2.nc()) != null) {
                scene = liveExternalSceneNc.getScene();
            } else {
                scene = null;
            }
            InterfaceC953360ao7 interfaceC953360ao72 = c954580aq5.LIZ;
            if (interfaceC953360ao72 != null && (c954840aqVLIZIZ = interfaceC953360ao72.LIZIZ()) != null && (dataCenterBc = c954840aqVLIZIZ.Bc()) != null && (c078c = (C078C) dataCenterBc.get("data_live_exter_config_judger", (String) null)) != null) {
                curIndex = c078c.getCurIndex();
            } else {
                curIndex = -1;
            }
            if (scene != null && scene.equals("SCENE_ECOM_SHOP_MULTI") && curIndex == 0) {
                InterfaceC953690aoe interfaceC953690aoe = c954580aq5.LIZIZ;
                if (interfaceC953690aoe != null) {
                    interfaceC953690aoe.dismiss();
                }
            } else {
                InterfaceC953690aoe interfaceC953690aoe2 = c954580aq5.LIZIZ;
                if (interfaceC953690aoe2 != null) {
                    interfaceC953690aoe2.uH0(activity, num.intValue(), C954580aq5.class, "live_personal_button");
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$28(kotlin.jvm.internal.ALambdaS495S0200000_22 r3, java.lang.Object r4) {
        /*
            android.view.View r4 = (android.view.View) r4
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object r0 = r3.l1
            X.0aog r0 = (X.C953710aog) r0
            X.0ao7 r0 = r0.LIZ
            X.0aqV r1 = r0.LIZIZ()
            java.lang.String r0 = "shop"
            r2 = 0
            r1.jb1(r0, r2)
            java.lang.Object r0 = r3.l1
            X.0aog r0 = (X.C953710aog) r0
            X.0ao7 r0 = r0.LIZ
            if (r0 == 0) goto L64
            X.0aqV r0 = r0.LIZIZ()
            if (r0 == 0) goto L64
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r0.Bc()
            if (r1 == 0) goto L64
            java.lang.String r0 = "data_live_exter_config_judger"
            java.lang.Object r0 = r1.get(r0, r2)
            X.078C r0 = (X.C078C) r0
            if (r0 == 0) goto L64
            int r2 = r0.getCurIndex()
            com.bytedance.android.livesdkapi.distribution.LiveExternalScene r0 = r0.nc()
            if (r0 == 0) goto L64
            java.lang.String r1 = r0.getScene()
            if (r1 == 0) goto L64
            java.lang.String r0 = "SCENE_ECOM_SHOP_MULTI"
            boolean r1 = r1.equals(r0)
            r0 = 1
            if (r1 != r0) goto L64
            if (r2 != 0) goto L64
            java.lang.Object r0 = r3.l1
            X.0aog r0 = (X.C953710aog) r0
            X.0ao7 r0 = r0.LIZ
            if (r0 == 0) goto L61
            X.0aqV r0 = r0.LIZIZ()
            if (r0 == 0) goto L61
            r0.dismiss()
        L61:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L64:
            java.lang.Object r0 = r3.l1
            X.0aog r0 = (X.C953710aog) r0
            androidx.fragment.app.Fragment r0 = r0.LIZJ
            androidx.fragment.app.FragmentActivity r4 = r0.getActivity()
            if (r4 == 0) goto L61
            java.lang.Object r1 = r3.l1
            X.0aog r1 = (X.C953710aog) r1
            java.lang.Object r0 = r3.l0
            java.lang.Integer r0 = (java.lang.Integer) r0
            X.0aoe r3 = r1.LIZIZ
            int r2 = r0.intValue()
            java.lang.Class<X.0aog> r1 = X.C953710aog.class
            java.lang.String r0 = "live_personal_button"
            r3.uH0(r4, r2, r1, r0)
            goto L61
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS495S0200000_22.invoke$28(kotlin.jvm.internal.ALambdaS495S0200000_22, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        PublishSubject publishSubjectSo0 = ((InterfaceC1604640rkZ) aLambdaS495S0200000_22.l0).so0();
        Intrinsics.checkNotNull(publishSubjectSo0, "null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<com.bytedance.android.live.profit.player.profilepreview.ProfilePreviewEvent>");
        int i = C955800as3.LIZ[((C955810as4) obj).LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            publishSubjectSo0.onNext(new ProfilePreviewEvent(ProfilePreviewEvent.EventType.ExitStart, (AbstractC955140aqz) aLambdaS495S0200000_22.l1));
                            publishSubjectSo0.onNext(new ProfilePreviewEvent(ProfilePreviewEvent.EventType.ExitEnd, (AbstractC955140aqz) aLambdaS495S0200000_22.l1));
                        }
                    } else {
                        publishSubjectSo0.onNext(new ProfilePreviewEvent(ProfilePreviewEvent.EventType.ExitEnd, (AbstractC955140aqz) aLambdaS495S0200000_22.l1));
                    }
                } else {
                    publishSubjectSo0.onNext(new ProfilePreviewEvent(ProfilePreviewEvent.EventType.ExitStart, (AbstractC955140aqz) aLambdaS495S0200000_22.l1));
                }
            } else {
                publishSubjectSo0.onNext(new ProfilePreviewEvent(ProfilePreviewEvent.EventType.EnterEnd, (AbstractC955140aqz) aLambdaS495S0200000_22.l1));
            }
        } else {
            publishSubjectSo0.onNext(new ProfilePreviewEvent(ProfilePreviewEvent.EventType.EnterStart, (AbstractC955140aqz) aLambdaS495S0200000_22.l1));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        FollowInfo followInfo;
        String str;
        EndingPageAnchorInfo anchorInfo;
        Room room;
        com.bytedance.android.live.base.model.user.User owner;
        LiveEndInfo liveEndInfo;
        EndingPageAnchorInfo anchorInfo2;
        Room room2;
        com.bytedance.android.live.base.model.user.User owner2;
        EndingPageAnchorInfo anchorInfo3;
        Room room3;
        C941030aUE c941030aUE = (C941030aUE) obj;
        String idStr = null;
        if (((LiveAudienceEndFragment) aLambdaS495S0200000_22.l1).isViewValid() && c941030aUE != null && c941030aUE.data != 0) {
            LiveAudienceEndFragment liveAudienceEndFragment = (LiveAudienceEndFragment) aLambdaS495S0200000_22.l1;
            if (liveAudienceEndFragment.o) {
                Long nextWaitSeconds = null;
                RecommendedRooms recommendedRooms = null;
                EndingPageAnchorInfo endingPageAnchorInfo = new EndingPageAnchorInfo((Room) aLambdaS495S0200000_22.l0, 0L, 0L, null, null, null, null);
                LiveEndInfo liveEndInfo2 = (LiveEndInfo) c941030aUE.data;
                if (liveEndInfo2 != null) {
                    nextWaitSeconds = liveEndInfo2.getNextWaitSeconds();
                }
                LiveEndInfo liveEndInfo3 = (LiveEndInfo) c941030aUE.data;
                if (liveEndInfo3 != null) {
                    recommendedRooms = liveEndInfo3.getRecommendedRooms();
                }
                LiveEndInfo liveEndInfo4 = new LiveEndInfo(endingPageAnchorInfo, nextWaitSeconds, recommendedRooms, ((LiveEndInfo) c941030aUE.data).getAppointmentList(), null, null, null, null, null, null);
                DataCenter dataCenter = ((LiveAudienceEndFragment) aLambdaS495S0200000_22.l1).j;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("data_live_end_info", liveEndInfo4);
                }
            } else {
                DataCenter dataCenter2 = liveAudienceEndFragment.j;
                if (dataCenter2 != null) {
                    dataCenter2.lambda$put$1("data_live_end_info", c941030aUE.data);
                } else if (c941030aUE != null) {
                }
            }
            LiveEndInfo liveEndInfo5 = (LiveEndInfo) c941030aUE.data;
            if (liveEndInfo5 != null && (anchorInfo3 = liveEndInfo5.getAnchorInfo()) != null && (room3 = anchorInfo3.getRoom()) != null) {
                LiveAudienceEndFragment liveAudienceEndFragment2 = (LiveAudienceEndFragment) aLambdaS495S0200000_22.l1;
                com.bytedance.android.live.base.model.user.User owner3 = room3.getOwner();
                if (owner3 != null) {
                    ImageLoader.LJIIIZ((HSImageView) liveAudienceEndFragment2._$_findCachedViewById(R.id.o4__res_0x7f0a64b3), owner3.getAvatarLarge(), new LiveBlurProcessor(5, 1.0f, null));
                }
            }
        }
        LiveAudienceEndFragment liveAudienceEndFragment3 = (LiveAudienceEndFragment) aLambdaS495S0200000_22.l1;
        if (c941030aUE != null && (liveEndInfo = (LiveEndInfo) c941030aUE.data) != null && (anchorInfo2 = liveEndInfo.getAnchorInfo()) != null && (room2 = anchorInfo2.getRoom()) != null && (owner2 = room2.getOwner()) != null) {
            followInfo = owner2.getFollowInfo();
        } else {
            followInfo = null;
            if (c941030aUE == null) {
                str = null;
            }
            liveAudienceEndFragment3.getClass();
            LiveAudienceEndFragment.uV(followInfo, str, idStr);
            return Unit.INSTANCE;
        }
        str = c941030aUE.logId;
        LiveEndInfo liveEndInfo6 = (LiveEndInfo) c941030aUE.data;
        if (liveEndInfo6 != null && (anchorInfo = liveEndInfo6.getAnchorInfo()) != null && (room = anchorInfo.getRoom()) != null && (owner = room.getOwner()) != null) {
            idStr = owner.getIdStr();
        }
        liveAudienceEndFragment3.getClass();
        LiveAudienceEndFragment.uV(followInfo, str, idStr);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        long jLongValue;
        String anchorId;
        String secAnchorId;
        String anchorNickName;
        int i;
        Long pushStatus;
        Intrinsics.checkNotNullParameter((TapEvent) obj, "<unused var>");
        HTSLiveLiveDynamicDetailsForAudienceData hTSLiveLiveDynamicDetailsForAudienceData = (HTSLiveLiveDynamicDetailsForAudienceData) ((Function0) aLambdaS495S0200000_22.l0).invoke();
        long jLongValue2 = 0;
        if (hTSLiveLiveDynamicDetailsForAudienceData != null && (pushStatus = hTSLiveLiveDynamicDetailsForAudienceData.getPushStatus()) != null) {
            jLongValue = pushStatus.longValue();
        } else {
            jLongValue = 0;
        }
        InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS495S0200000_22.l1;
        LiveDynamicActivity context = null;
        if (interfaceC948580agP != null) {
            anchorId = interfaceC948580agP.getAnchorId();
        } else {
            anchorId = null;
        }
        InterfaceC948580agP interfaceC948580agP2 = (InterfaceC948580agP) aLambdaS495S0200000_22.l1;
        if (interfaceC948580agP2 != null) {
            secAnchorId = interfaceC948580agP2.getSecAnchorId();
        } else {
            secAnchorId = null;
        }
        HTSLiveLiveDynamicDetailsForAudienceData hTSLiveLiveDynamicDetailsForAudienceData2 = (HTSLiveLiveDynamicDetailsForAudienceData) ((Function0) aLambdaS495S0200000_22.l0).invoke();
        if (hTSLiveLiveDynamicDetailsForAudienceData2 != null) {
            anchorNickName = hTSLiveLiveDynamicDetailsForAudienceData2.getAnchorNickName();
        } else {
            anchorNickName = null;
        }
        Long lValueOf = Long.valueOf(jLongValue);
        C950400ajL c950400ajL = new C950400ajL(anchorId, secAnchorId, anchorNickName, lValueOf);
        InterfaceC948580agP interfaceC948580agP3 = (InterfaceC948580agP) aLambdaS495S0200000_22.l1;
        if (interfaceC948580agP3 != null) {
            context = interfaceC948580agP3.getContext();
        }
        LiveBusinessService liveBusinessService = LiveBusinessService.a;
        Intrinsics.checkNotNull(context);
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (C946840adb.LIZ >= 2) {
                if (lValueOf != null) {
                    jLongValue2 = lValueOf.longValue();
                }
                if (!NotificationManagerCompat.from(context).areNotificationsEnabled() && C946840adb.LIZ() && ((i = (int) jLongValue2) == 3 || i == 2)) {
                    if (!LiveBusinessService.b) {
                        LiveBusinessService.b = true;
                        if (anchorId != null && anchorNickName != null) {
                            IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class);
                            if (iMiddlewareLiveService != null) {
                                iMiddlewareLiveService.registerUgDialog(liveBusinessService);
                            }
                            liveBusinessService.LIZJ(anchorId, anchorNickName);
                        }
                        LiveBusinessService.c.add(new Pair<>(c950400ajL, context));
                    }
                } else {
                    LiveBusinessService.LIZIZ(c950400ajL, context);
                }
            } else {
                C1407910mdG c1407910mdG = new C1407910mdG();
                c1407910mdG.LIZIZ = anchorId;
                c1407910mdG.LIZ = "others_homepage";
                c1407910mdG.LIZJ = lValueOf;
                NotificationSettingBottomDialog notificationSettingBottomDialogLIZ = c1407910mdG.LIZ();
                notificationSettingBottomDialogLIZ.setCallBack(new InterfaceC1438060nPt() { // from class: X.0ais
                    @Override // X.InterfaceC1438060nPt
                    public final void onFailure() {
                    }

                    @Override // X.InterfaceC1438060nPt
                    public final void onSuccess(String anchorId2, long j) {
                        Intrinsics.checkNotNullParameter(anchorId2, "anchorId");
                        try {
                            LiveBusinessService.LJFF("H5_setLiveNotificationStatus", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", Long.valueOf(j))));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.dy.ut.LiveBusinessService$openLiveNotificationPanel$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                });
                C1408020mdR.LJ(context, notificationSettingBottomDialogLIZ);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.dy.ut.LiveBusinessService", "openLiveNotificationPanel", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        FollowInfo followInfo;
        String str;
        EndingPageAnchorInfo anchorInfo;
        Room room;
        com.bytedance.android.live.base.model.user.User owner;
        LiveEndInfo liveEndInfo;
        EndingPageAnchorInfo anchorInfo2;
        Room room2;
        com.bytedance.android.live.base.model.user.User owner2;
        LiveEndInfo liveEndInfo2;
        EndingPageAnchorInfo anchorInfo3;
        Room room3;
        long id;
        LiveEndInfo liveEndInfo3;
        List<String> hideViews;
        EndingPageGuideCardInfo guideCardInfo;
        Long cardType;
        C941030aUE c941030aUE = (C941030aUE) obj;
        if (c941030aUE != null && (liveEndInfo2 = (LiveEndInfo) c941030aUE.data) != null && (anchorInfo3 = liveEndInfo2.getAnchorInfo()) != null && (room3 = anchorInfo3.getRoom()) != null) {
            C947050adw c947050adw = (C947050adw) aLambdaS495S0200000_22.l0;
            RTSLiveEndFetchService rTSLiveEndFetchService = (RTSLiveEndFetchService) aLambdaS495S0200000_22.l1;
            if (c947050adw.LIZ) {
                id = c947050adw.LIZIZ;
            } else {
                id = room3.getId();
            }
            rTSLiveEndFetchService.LJ = Long.valueOf(id);
            ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(new String[0]);
            if (((LiveEndInfo) c941030aUE.data).getGuideCardInfo() != null && ((liveEndInfo3 = (LiveEndInfo) c941030aUE.data) == null || (guideCardInfo = liveEndInfo3.getGuideCardInfo()) == null || (cardType = guideCardInfo.getCardType()) == null || cardType.longValue() != WindowCardType.NO_COMPONENT.getType())) {
                EndingPageGuideCardInfo guideCardInfo2 = ((LiveEndInfo) c941030aUE.data).getGuideCardInfo();
                Intrinsics.checkNotNull(guideCardInfo2);
                T data = c941030aUE.data;
                Intrinsics.checkNotNullExpressionValue(data, "data");
                LiveEndPageData liveEndPageDataLIZJ = rTSLiveEndFetchService.LIZJ(guideCardInfo2, (LiveEndInfo) data);
                if (liveEndPageDataLIZJ != null && (hideViews = liveEndPageDataLIZJ.getHideViews()) != null) {
                    arrayListLJIIJJI = new ArrayList(hideViews);
                }
            }
            C0B29.LIZ.put(Long.valueOf(id), rTSLiveEndFetchService.LIZLLL);
            DataCenter dataCenter = rTSLiveEndFetchService.LIZ;
            if (dataCenter != null) {
                T data2 = c941030aUE.data;
                Intrinsics.checkNotNullExpressionValue(data2, "data");
                dataCenter.lambda$put$1("data_live_end_info", new C947200aeB((LiveEndInfo) data2, room3, ((LiveEndInfo) c941030aUE.data).getTabliveGuideData(), arrayListLJIIJJI));
            }
        }
        RTSLiveEndFetchService rTSLiveEndFetchService2 = (RTSLiveEndFetchService) aLambdaS495S0200000_22.l1;
        String idStr = null;
        if (c941030aUE != null && (liveEndInfo = (LiveEndInfo) c941030aUE.data) != null && (anchorInfo2 = liveEndInfo.getAnchorInfo()) != null && (room2 = anchorInfo2.getRoom()) != null && (owner2 = room2.getOwner()) != null) {
            followInfo = owner2.getFollowInfo();
        } else {
            followInfo = null;
            if (c941030aUE == null) {
                str = null;
            }
            rTSLiveEndFetchService2.getClass();
            RTSLiveEndFetchService.LIZIZ(followInfo, str, idStr);
            return Unit.INSTANCE;
        }
        str = c941030aUE.logId;
        LiveEndInfo liveEndInfo4 = (LiveEndInfo) c941030aUE.data;
        if (liveEndInfo4 != null && (anchorInfo = liveEndInfo4.getAnchorInfo()) != null && (room = anchorInfo.getRoom()) != null && (owner = room.getOwner()) != null) {
            idStr = owner.getIdStr();
        }
        rTSLiveEndFetchService2.getClass();
        RTSLiveEndFetchService.LIZIZ(followInfo, str, idStr);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Room room;
        FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
        monitor.LIZ = "LiveLightFeedbackWidget";
        monitor.LIZJ("onShowStartEvent");
        Pair[] pairArr = new Pair[1];
        DataCenter dataCenter = ((LiveLightFeedbackWidget) aLambdaS495S0200000_22.l1).dataCenter;
        String idStr = null;
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
            idStr = room.getIdStr();
        }
        pairArr[0] = TuplesKt.to("roomId", idStr);
        monitor.LIZIZ(pairArr);
        monitor.LIZLLL();
        ((LiveLightFeedbackWidget) aLambdaS495S0200000_22.l1).vh(FeedbackCard.FeedbackStatus.SHOWING);
        C0ZW2 c0zw2 = ((LiveLightFeedbackWidget) aLambdaS495S0200000_22.l1).a;
        if (c0zw2 != null) {
            c0zw2.s90(true);
        }
        ((C0ZW2) aLambdaS495S0200000_22.l0).LA0();
        ((LiveLightFeedbackWidget) aLambdaS495S0200000_22.l1).e = System.currentTimeMillis();
        if (DataCenterExtensionsKt.isAnchor(((LiveLightFeedbackWidget) aLambdaS495S0200000_22.l1).dataCenter, false)) {
            PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_FEEDBACK_CARD_SHOW_TIME_FOR_ANCHOR;
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, lValueOf);
        } else {
            PluginProperty<Long> pluginProperty2 = LivePluginProperties.LIVE_FEEDBACK_CARD_SHOW_TIME;
            Long lValueOf2 = Long.valueOf(System.currentTimeMillis());
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, lValueOf2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        FeedbackCard feedbackCard = ((GetFeedbackCardResponse.Data) ((C12M5) obj).LIZJ).a;
        if (feedbackCard != null) {
            RoomLightFeedbackConfig roomLightFeedbackConfig = (RoomLightFeedbackConfig) aLambdaS495S0200000_22.l1;
            Long l = (Long) aLambdaS495S0200000_22.l0;
            FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
            monitor.LIZ = "RoomLightFeedbackConfig";
            monitor.LIZJ("获取到问卷数据，判断问卷是否走展示流程");
            monitor.LIZIZ(TuplesKt.to("roomId", Long.valueOf(roomLightFeedbackConfig.LIZIZ.LIZ)), TuplesKt.to("feedbackInfo", JsonUtil.toJSONString(feedbackCard)));
            monitor.LIZLLL();
            feedbackCard.feedbackType = feedbackCard.inflowFeedbackType;
            C0ZSC c0zscLIZ = C279640Aqt.LIZ();
            if (c0zscLIZ != null) {
                c0zscLIZ.Zk1(l.longValue(), feedbackCard);
            }
            if (roomLightFeedbackConfig.LIZLLL(l.longValue()) != null && (!FeedbackIntervalHelper.LIZIZ(r0))) {
                FeedbackMonitor.Monitor monitor2 = new FeedbackMonitor.Monitor();
                monitor2.LIZ = "RoomLightFeedbackConfig";
                monitor2.LIZJ("问卷开始走展示流程");
                monitor2.LIZLLL();
                BaseFeedbackConditionObserver baseFeedbackConditionObserver = (BaseFeedbackConditionObserver) roomLightFeedbackConfig.LIZLLL.getValue();
                if (baseFeedbackConditionObserver != null) {
                    baseFeedbackConditionObserver.startFeedbackObserve();
                }
            } else {
                FeedbackMonitor.Monitor monitor3 = new FeedbackMonitor.Monitor();
                monitor3.LIZ = "RoomLightFeedbackConfig";
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tag:");
                sb.append(roomLightFeedbackConfig.getClass().getSimpleName());
                sb.append(" 对该问卷类型不感兴趣，不展示问卷");
                monitor3.LIZJ(StringBuilderCache.release(sb));
                monitor3.LIZLLL();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$62(kotlin.jvm.internal.ALambdaS495S0200000_22 r9, java.lang.Object r10) {
        /*
            com.bytedance.livesdk.profile.model.VSProgramAlbumResponse r10 = (com.bytedance.livesdk.profile.model.VSProgramAlbumResponse) r10
            java.lang.Object r0 = r9.l1
            com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel r0 = (com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel) r0
            r10.getData()
            r0.getClass()
            java.lang.Object r2 = r9.l1
            com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel r2 = (com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel) r2
            X.0aED r0 = r10.getAlbumExtra()
            r1 = 1
            r4 = 0
            if (r0 == 0) goto L93
            boolean r0 = r0.LIZ()
            if (r0 != r1) goto L93
            r0 = 1
        L1f:
            r2.w = r0
            X.0aE7 r0 = r10.getData()
            if (r0 == 0) goto L90
            long r0 = r0.LIZ()
        L2b:
            r2.v = r0
            X.0aE7 r0 = r10.getData()
            if (r0 == 0) goto L8e
            java.util.List r0 = r0.LIZIZ()
            if (r0 == 0) goto L8e
            int r0 = r0.size()
        L3d:
            r2.y = r0
            X.0aE7 r0 = r10.getData()
            if (r0 == 0) goto L95
            java.util.List r0 = r0.LIZIZ()
            if (r0 == 0) goto L95
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r8 = r0.iterator()
            r7 = 0
        L55:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto La2
            java.lang.Object r6 = r8.next()
            int r3 = r7 + 1
            if (r7 >= 0) goto L66
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L66:
            r2 = r6
            com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem r2 = (com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem) r2
            com.bytedance.livesdk.profile.utils.VSItemType r1 = X.C930750aDe.LJ(r2)
            com.bytedance.livesdk.profile.utils.VSItemType r0 = com.bytedance.livesdk.profile.utils.VSItemType.UNKNOWN
            if (r1 == r0) goto L88
            if (r7 == 0) goto L8a
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.bytedance.livesdk.profile.utils.VSItemType r1 = X.C930750aDe.LJ(r2)
            com.bytedance.livesdk.profile.utils.VSItemType r0 = com.bytedance.livesdk.profile.utils.VSItemType.VS_LIVE
            if (r1 == r0) goto L88
            com.bytedance.livesdk.profile.utils.VSItemType r1 = X.C930750aDe.LJ(r2)
            com.bytedance.livesdk.profile.utils.VSItemType r0 = com.bytedance.livesdk.profile.utils.VSItemType.FIRST_SHOW
            if (r1 != r0) goto L8a
        L88:
            r7 = r3
            goto L55
        L8a:
            r5.add(r6)
            goto L88
        L8e:
            r0 = 0
            goto L3d
        L90:
            r0 = 0
            goto L2b
        L93:
            r0 = 0
            goto L1f
        L95:
            java.lang.Object r1 = r9.l0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.invoke(r0)
            goto Lbe
        La2:
            java.lang.Object r1 = r9.l0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Object r3 = r9.l1
            com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel r3 = (com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel) r3
            r0 = 3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.invoke(r0)
            androidx.lifecycle.MutableLiveData<X.0aE0> r2 = r3.b
            X.0aE0 r1 = new X.0aE0
            boolean r0 = r3.w
            r1.<init>(r5, r4, r0)
            r2.postValue(r1)
        Lbe:
            java.lang.Object r0 = r9.l1
            com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel r0 = (com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel) r0
            r0.x = r4
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS495S0200000_22.invoke$62(kotlin.jvm.internal.ALambdaS495S0200000_22, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        String anchorId;
        String enterFromMerge;
        String enterMethod;
        Intrinsics.checkNotNullParameter((TapEvent) obj, "<unused var>");
        ArrayList arrayList = (ArrayList) ((Function0) aLambdaS495S0200000_22.l0).invoke();
        if (arrayList != null && arrayList.size() != 0) {
            ArrayList arrayListLJIIIIZZ = C948920agx.LJIIIIZZ(arrayList, AFLambdaS483S0000000_22.get$arr$(1));
            InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS495S0200000_22.l1;
            String str = "";
            if (interfaceC948580agP == null || (anchorId = interfaceC948580agP.getAnchorId()) == null) {
                anchorId = "";
            }
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ch_infos", arrayListLJIIIIZZ), TuplesKt.to("anchor_id", anchorId), TuplesKt.to("add_topic_number", Integer.valueOf(arrayList.size())));
            Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            Map mapAsMutableMap = TypeIntrinsics.asMutableMap(mapMutableMapOf);
            InterfaceC948580agP interfaceC948580agP2 = (InterfaceC948580agP) aLambdaS495S0200000_22.l1;
            if (interfaceC948580agP2 == null || (enterFromMerge = interfaceC948580agP2.getEnterFromMerge()) == null) {
                enterFromMerge = "";
            }
            InterfaceC948580agP interfaceC948580agP3 = (InterfaceC948580agP) aLambdaS495S0200000_22.l1;
            if (interfaceC948580agP3 != null && (enterMethod = interfaceC948580agP3.getEnterMethod()) != null) {
                str = enterMethod;
            }
            String strLIZLLL = C950140aiv.LIZLLL(mapAsMutableMap);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initial_data=");
            sb.append(strLIZLLL);
            sb.append("&enter_from_merge=");
            sb.append(enterFromMerge);
            sb.append("&enter_method=");
            sb.append(str);
            sb.append("&anchor_id=");
            sb.append(anchorId);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sslocal://webcast_redirect?entry=dynamic_fans_challenge_popup&scheme_query=");
            sb2.append(C0HPG.LIZ(strRelease));
            sb2.append("&decode_query_value=1");
            Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("schema", StringBuilderCache.release(sb2)));
            Intrinsics.checkNotNull(mapMutableMapOf2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            C950330ajE.LIZ(TypeIntrinsics.asMutableMap(mapMutableMapOf2), AFLambdaS356S0000000_4.get$arr$(25));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        String strValueOf;
        ILivePlayerClient iLivePlayerClient;
        ILivePlayerClient iLivePlayerClient2;
        Map map = new HashMap();
        IStrategyService iStrategyService = (IStrategyService) aLambdaS495S0200000_22.l0;
        if (iStrategyService != null) {
            LiveData factor = iStrategyService.getFactor("preview_long_loading_info", (String) map, true, false);
            Intrinsics.checkNotNull(factor);
            Object value = factor.getValue();
            Intrinsics.checkNotNull(value);
            map = (Map) value;
        }
        String strValueOf2 = "";
        if (map.get("sdkkey") == null) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(map.get("sdkkey"));
        }
        if (map.get("mode") != null) {
            strValueOf2 = String.valueOf(map.get("mode"));
        }
        if (Intrinsics.areEqual(ProfileManager.VERSION, strValueOf2)) {
            C0ZVG c0zvg = ((PreviewAutoResolution) aLambdaS495S0200000_22.l1).LIZ;
            if (c0zvg != null && (iLivePlayerClient2 = c0zvg.c) != null) {
                iLivePlayerClient2.smoothSwitchResolution(strValueOf, 2, false);
            }
        } else {
            C0ZVG c0zvg2 = ((PreviewAutoResolution) aLambdaS495S0200000_22.l1).LIZ;
            if (c0zvg2 != null && (iLivePlayerClient = c0zvg2.c) != null) {
                iLivePlayerClient.switchResolution(strValueOf);
            }
        }
        PreviewAutoResolution previewAutoResolution = (PreviewAutoResolution) aLambdaS495S0200000_22.l1;
        previewAutoResolution.LJI++;
        Disposable disposable = previewAutoResolution.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        long id;
        if (((PreviewBottomFollowWidget) aLambdaS495S0200000_22.l1).Ai((Room) aLambdaS495S0200000_22.l0)) {
            PreviewBottomFollowWidget previewBottomFollowWidget = (PreviewBottomFollowWidget) aLambdaS495S0200000_22.l1;
            ViewGroup viewGroup = previewBottomFollowWidget.containerView;
            if (!(viewGroup instanceof ViewGroup)) {
                viewGroup = null;
            }
            if (previewBottomFollowWidget.wi(null, null, new C916610Zqq(viewGroup, C925080a4V.LIZJ))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("roomid = ");
                sb.append(((PreviewBottomFollowWidget) aLambdaS495S0200000_22.l1).f10175t);
                sb.append("   展示成功");
                C1EWF.LIZIZ(4, "PreviewFollowWidget_", StringBuilderCache.release(sb));
                PreviewBottomFollowWidget previewBottomFollowWidget2 = (PreviewBottomFollowWidget) aLambdaS495S0200000_22.l1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(previewBottomFollowWidget2.contentView, new ACListenerS35S0200000_22((Room) aLambdaS495S0200000_22.l0, previewBottomFollowWidget2, 27));
                ArrayList<Long> arrayList = PreviewBottomFollowWidget.A;
                Room room = (Room) aLambdaS495S0200000_22.l0;
                if (room != null) {
                    id = room.getId();
                } else {
                    id = 0;
                }
                arrayList.add(Long.valueOf(id));
                ((PreviewBottomFollowWidget) aLambdaS495S0200000_22.l1).Li(true);
                ((PreviewBottomFollowWidget) aLambdaS495S0200000_22.l1).Di();
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("roomid = ");
                sb2.append(((PreviewBottomFollowWidget) aLambdaS495S0200000_22.l1).f10175t);
                sb2.append("   展示失败，存在优先级更高组件");
                C1EWF.LIZIZ(4, "PreviewFollowWidget_", StringBuilderCache.release(sb2));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        C920700ZxR c920700ZxR;
        PortraitData portraitData;
        Long exhibitionPaid;
        PortraitData portraitData2;
        Long pkPaid;
        C924170a32 c924170a32;
        C922050Zzc c922050ZzcC3 = ((PreviewActivitiesPkController) aLambdaS495S0200000_22.l1).LIZLLL.C3();
        PreviewActivitiesConfigType previewActivitiesConfigTypeLIZLLL = null;
        if (c922050ZzcC3 instanceof C920700ZxR) {
            c920700ZxR = (C920700ZxR) c922050ZzcC3;
        } else {
            c920700ZxR = null;
        }
        if (c920700ZxR != null && (c924170a32 = c920700ZxR.LJIL) != null) {
            c924170a32.LIZIZ = true;
        }
        PreviewExposeData previewExposeData = ((Room) aLambdaS495S0200000_22.l0).exposeData;
        if (previewExposeData != null && (portraitData2 = previewExposeData.getPortraitData()) != null && (pkPaid = portraitData2.getPkPaid()) != null && pkPaid.longValue() == 1) {
            PreviewActivitiesPkController previewActivitiesPkController = (PreviewActivitiesPkController) aLambdaS495S0200000_22.l1;
            PreviewPromotionSyncData previewPromotionSyncData = previewActivitiesPkController.LJ;
            if (previewPromotionSyncData != null) {
                AbstractC924270a3C abstractC924270a3CWf = previewActivitiesPkController.LIZLLL.Wf(previewPromotionSyncData);
                if (abstractC924270a3CWf != null) {
                    previewActivitiesConfigTypeLIZLLL = abstractC924270a3CWf.LIZLLL();
                }
                if (previewActivitiesConfigTypeLIZLLL == PreviewActivitiesConfigType.PK) {
                    previewActivitiesPkController.LIZLLL.K4(abstractC924270a3CWf, false);
                }
            }
        } else {
            PreviewExposeData previewExposeData2 = ((Room) aLambdaS495S0200000_22.l0).exposeData;
            if (previewExposeData2 != null && (portraitData = previewExposeData2.getPortraitData()) != null && (exhibitionPaid = portraitData.getExhibitionPaid()) != null && exhibitionPaid.longValue() == 1) {
                PreviewActivitiesPkController previewActivitiesPkController2 = (PreviewActivitiesPkController) aLambdaS495S0200000_22.l1;
                Room room = (Room) aLambdaS495S0200000_22.l0;
                Disposable disposable = previewActivitiesPkController2.LJIIIIZZ;
                if (disposable != null) {
                    disposable.dispose();
                }
                PreviewRoomApi.LIZ.getClass();
                previewActivitiesPkController2.LJIIIIZZ = C925280a4p.LIZ().fetchRoomInfo(room.getId(), "preview_exposed_revenue").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS478S0200000_5(room, previewActivitiesPkController2, 46), 170), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(189), 170));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        IMessageManager privateLetterMessageManager;
        Integer numValueOf;
        IMessageManager iMessageManager;
        MutableLiveData mutableLiveData;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        LivePlayerView playerView;
        ILivePlayerClient client;
        C2249371CuC c2249371CuC;
        long roomId;
        LifecycleOwner owner = (LifecycleOwner) obj;
        Intrinsics.checkNotNullParameter(owner, "owner");
        ((ShareLiveViewHolder) aLambdaS495S0200000_22.l1).M4(owner);
        ShareLiveViewHolder shareLiveViewHolder = (ShareLiveViewHolder) aLambdaS495S0200000_22.l1;
        shareLiveViewHolder.N4();
        ILiveService liveService = TTLiveService.getLiveService();
        ILivePlayerClient livePlayerClient = null;
        long roomId2 = 0;
        if (liveService != null) {
            Room room = shareLiveViewHolder.V5;
            if (room != null) {
                roomId = room.getRoomId();
            } else {
                roomId = 0;
            }
            privateLetterMessageManager = liveService.getPrivateLetterMessageManager(roomId, shareLiveViewHolder.N5, new HashMap());
        } else {
            privateLetterMessageManager = null;
        }
        shareLiveViewHolder.c6 = privateLetterMessageManager;
        if (privateLetterMessageManager != null) {
            privateLetterMessageManager.addMessageListener(MessageType.ROOM_STATS.getWsMethod(), shareLiveViewHolder.d6);
            IMessageManager iMessageManager2 = shareLiveViewHolder.c6;
            if (iMessageManager2 != null) {
                iMessageManager2.startMessage();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init and start message manager,roomId is ");
            Room room2 = shareLiveViewHolder.V5;
            if (room2 != null) {
                roomId2 = room2.getRoomId();
            }
            sb.append(roomId2);
            StringBuilderCache.release(sb);
        }
        ShareLiveViewHolder shareLiveViewHolder2 = (ShareLiveViewHolder) aLambdaS495S0200000_22.l1;
        Room room3 = (Room) aLambdaS495S0200000_22.l0;
        HashMap<String, C2249371CuC> map = shareLiveViewHolder2.B5;
        if (map != null && (c2249371CuC = map.get(shareLiveViewHolder2.getRoomOwnerId())) != null) {
            numValueOf = Integer.valueOf(c2249371CuC.LIZJ());
        } else {
            numValueOf = null;
        }
        if ((numValueOf == null || (numValueOf.intValue() != 1 && numValueOf.intValue() != 2 && numValueOf.intValue() != 3)) && (iMessageManager = shareLiveViewHolder2.c6) != null && shareLiveViewHolder2.i6) {
            IMRevFeedViewManager iMRevFeedViewManager = shareLiveViewHolder2.h6;
            if (iMRevFeedViewManager == null) {
                InterfaceC909240Zex interfaceC909240Zex = shareLiveViewHolder2.T5;
                RoundCornerFrameLayout roundCornerFrameLayout = shareLiveViewHolder2.R4;
                Intrinsics.checkNotNull(roundCornerFrameLayout);
                IMessageManager iMessageManager3 = shareLiveViewHolder2.c6;
                Intrinsics.checkNotNull(iMessageManager3);
                IMRevFeedViewManager iMRevFeedViewManager2 = new IMRevFeedViewManager(interfaceC909240Zex, roundCornerFrameLayout, room3, iMessageManager3);
                shareLiveViewHolder2.h6 = iMRevFeedViewManager2;
                InterfaceC909240Zex interfaceC909240Zex2 = shareLiveViewHolder2.T5;
                if (interfaceC909240Zex2 != null) {
                    livePlayerClient = interfaceC909240Zex2.getLivePlayerClient();
                }
                iMRevFeedViewManager2.s = livePlayerClient;
                PlayerExtraRenderInfo playerExtraRenderInfo = new PlayerExtraRenderInfo(2);
                ILivePlayerClient iLivePlayerClient = iMRevFeedViewManager2.s;
                if (iLivePlayerClient != null && (iLivePlayerExtraRenderControllerExtraRenderController = iLivePlayerClient.extraRenderController(1)) != null) {
                    iLivePlayerExtraRenderControllerExtraRenderController.LJIILL(playerExtraRenderInfo);
                }
                IMRevFeedViewManager iMRevFeedViewManager3 = shareLiveViewHolder2.h6;
                if (iMRevFeedViewManager3 != null && (mutableLiveData = iMRevFeedViewManager3.x) != null) {
                    mutableLiveData.observeForever(new C567060M5t(new ALambdaS48S0210000_22(shareLiveViewHolder2, false, room3, 7)));
                }
            } else {
                Intrinsics.checkNotNull(iMessageManager);
                iMRevFeedViewManager.LJIIJJI(iMessageManager, room3);
            }
            IMRevFeedViewManager iMRevFeedViewManager4 = shareLiveViewHolder2.h6;
            if (iMRevFeedViewManager4 != null) {
                iMRevFeedViewManager4.LJIIIIZZ();
            }
        }
        InterfaceC909240Zex interfaceC909240Zex3 = ((ShareLiveViewHolder) aLambdaS495S0200000_22.l1).T5;
        if (interfaceC909240Zex3 != null && (playerView = interfaceC909240Zex3.getPlayerView()) != null && (client = playerView.getClient()) != null) {
            ((ShareLiveViewHolder) aLambdaS495S0200000_22.l1).G4(client);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$119(kotlin.jvm.internal.ALambdaS495S0200000_22 r16, java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS495S0200000_22.invoke$119(kotlin.jvm.internal.ALambdaS495S0200000_22, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        FollowInfo followInfo;
        String str;
        EndingPageAnchorInfo anchorInfo;
        Room room;
        com.bytedance.android.live.base.model.user.User owner;
        LiveEndInfo liveEndInfo;
        EndingPageAnchorInfo anchorInfo2;
        Room room2;
        com.bytedance.android.live.base.model.user.User owner2;
        long id;
        Room room3;
        EndingPageAnchorInfo anchorInfo3;
        Room room4;
        C941030aUE c941030aUE = (C941030aUE) obj;
        ((LiveAudienceEndFragment) aLambdaS495S0200000_22.l1).c.LJI();
        String idStr = null;
        if (((LiveAudienceEndFragment) aLambdaS495S0200000_22.l1).isViewValid() && c941030aUE != null && c941030aUE.data != 0) {
            LiveAudienceEndFragment liveAudienceEndFragment = (LiveAudienceEndFragment) aLambdaS495S0200000_22.l1;
            if (liveAudienceEndFragment.o) {
                Long nextWaitSeconds = null;
                RecommendedRooms recommendedRooms = null;
                EndingPageAnchorInfo endingPageAnchorInfo = new EndingPageAnchorInfo((Room) aLambdaS495S0200000_22.l0, 0L, 0L, null, null, null, null);
                LiveEndInfo liveEndInfo2 = (LiveEndInfo) c941030aUE.data;
                if (liveEndInfo2 != null) {
                    nextWaitSeconds = liveEndInfo2.getNextWaitSeconds();
                }
                LiveEndInfo liveEndInfo3 = (LiveEndInfo) c941030aUE.data;
                if (liveEndInfo3 != null) {
                    recommendedRooms = liveEndInfo3.getRecommendedRooms();
                }
                LiveEndInfo liveEndInfo4 = new LiveEndInfo(endingPageAnchorInfo, nextWaitSeconds, recommendedRooms, ((LiveEndInfo) c941030aUE.data).getAppointmentList(), null, null, null, null, null, null);
                ((LiveAudienceEndFragment) aLambdaS495S0200000_22.l1).h = Long.valueOf(((Room) aLambdaS495S0200000_22.l0).getRoomId());
                Map<Long, C947000adr> map = C0B29.LIZ;
                Long l = ((LiveAudienceEndFragment) aLambdaS495S0200000_22.l1).h;
                Intrinsics.checkNotNull(l);
                map.put(l, ((LiveAudienceEndFragment) aLambdaS495S0200000_22.l1).c);
                DataCenter dataCenter = ((LiveAudienceEndFragment) aLambdaS495S0200000_22.l1).j;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("data_live_end_info", liveEndInfo4);
                }
            } else {
                EndingPageAnchorInfo anchorInfo4 = ((LiveEndInfo) c941030aUE.data).getAnchorInfo();
                if (anchorInfo4 != null && (room3 = anchorInfo4.getRoom()) != null) {
                    id = room3.getId();
                } else {
                    id = 0;
                }
                liveAudienceEndFragment.h = Long.valueOf(id);
                Map<Long, C947000adr> map2 = C0B29.LIZ;
                Long l2 = ((LiveAudienceEndFragment) aLambdaS495S0200000_22.l1).h;
                Intrinsics.checkNotNull(l2);
                map2.put(l2, ((LiveAudienceEndFragment) aLambdaS495S0200000_22.l1).c);
                DataCenter dataCenter2 = ((LiveAudienceEndFragment) aLambdaS495S0200000_22.l1).j;
                if (dataCenter2 != null) {
                    dataCenter2.lambda$put$1("data_live_end_info", c941030aUE.data);
                }
            }
            LiveEndInfo liveEndInfo5 = (LiveEndInfo) c941030aUE.data;
            if (liveEndInfo5 != null && (anchorInfo3 = liveEndInfo5.getAnchorInfo()) != null && (room4 = anchorInfo3.getRoom()) != null) {
                LiveAudienceEndFragment liveAudienceEndFragment2 = (LiveAudienceEndFragment) aLambdaS495S0200000_22.l1;
                com.bytedance.android.live.base.model.user.User owner3 = room4.getOwner();
                if (owner3 != null) {
                    ImageLoader.LJIIIZ((HSImageView) liveAudienceEndFragment2._$_findCachedViewById(R.id.o4__res_0x7f0a64b3), owner3.getAvatarLarge(), new LiveBlurProcessor(5, 1.0f, null));
                }
            }
        }
        LiveAudienceEndFragment liveAudienceEndFragment3 = (LiveAudienceEndFragment) aLambdaS495S0200000_22.l1;
        if (c941030aUE != null && (liveEndInfo = (LiveEndInfo) c941030aUE.data) != null && (anchorInfo2 = liveEndInfo.getAnchorInfo()) != null && (room2 = anchorInfo2.getRoom()) != null && (owner2 = room2.getOwner()) != null) {
            followInfo = owner2.getFollowInfo();
        } else {
            followInfo = null;
            if (c941030aUE == null) {
                str = null;
            }
            liveAudienceEndFragment3.getClass();
            LiveAudienceEndFragment.uV(followInfo, str, idStr);
            return Unit.INSTANCE;
        }
        str = c941030aUE.logId;
        LiveEndInfo liveEndInfo6 = (LiveEndInfo) c941030aUE.data;
        if (liveEndInfo6 != null && (anchorInfo = liveEndInfo6.getAnchorInfo()) != null && (room = anchorInfo.getRoom()) != null && (owner = room.getOwner()) != null) {
            idStr = owner.getIdStr();
        }
        liveAudienceEndFragment3.getClass();
        LiveAudienceEndFragment.uV(followInfo, str, idStr);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        FollowInfo followInfo;
        EndingPageAnchorInfo anchorInfo;
        Room room;
        com.bytedance.android.live.base.model.user.User owner;
        EndingPageAnchorInfo anchorInfo2;
        Room room2;
        com.bytedance.android.live.base.model.user.User owner2;
        Room room3;
        long id;
        LiveEndInfo liveEndInfo;
        List<String> hideViews;
        EndingPageGuideCardInfo guideCardInfo;
        Long cardType;
        C941030aUE c941030aUE = (C941030aUE) obj;
        ((RTSLiveEndFetchService) aLambdaS495S0200000_22.l1).LIZLLL.LJI();
        EndingPageAnchorInfo anchorInfo3 = ((LiveEndInfo) c941030aUE.data).getAnchorInfo();
        if (anchorInfo3 != null && (room3 = anchorInfo3.getRoom()) != null) {
            C947050adw c947050adw = (C947050adw) aLambdaS495S0200000_22.l0;
            RTSLiveEndFetchService rTSLiveEndFetchService = (RTSLiveEndFetchService) aLambdaS495S0200000_22.l1;
            if (c947050adw.LIZ) {
                id = c947050adw.LIZIZ;
            } else {
                id = room3.getId();
            }
            rTSLiveEndFetchService.LJ = Long.valueOf(id);
            ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(new String[0]);
            if (((LiveEndInfo) c941030aUE.data).getGuideCardInfo() != null && ((liveEndInfo = (LiveEndInfo) c941030aUE.data) == null || (guideCardInfo = liveEndInfo.getGuideCardInfo()) == null || (cardType = guideCardInfo.getCardType()) == null || cardType.longValue() != WindowCardType.NO_COMPONENT.getType())) {
                EndingPageGuideCardInfo guideCardInfo2 = ((LiveEndInfo) c941030aUE.data).getGuideCardInfo();
                Intrinsics.checkNotNull(guideCardInfo2);
                T data = c941030aUE.data;
                Intrinsics.checkNotNullExpressionValue(data, "data");
                LiveEndPageData liveEndPageDataLIZJ = rTSLiveEndFetchService.LIZJ(guideCardInfo2, (LiveEndInfo) data);
                if (liveEndPageDataLIZJ != null && (hideViews = liveEndPageDataLIZJ.getHideViews()) != null) {
                    arrayListLJIIJJI = new ArrayList(hideViews);
                }
            }
            if (((LiveEndInfo) c941030aUE.data).getTabliveGuideData() != null) {
                C947040adv.LIZ.put(Long.valueOf(id), ((LiveEndInfo) c941030aUE.data).getTabliveGuideData());
            }
            C0B29.LIZ.put(Long.valueOf(id), rTSLiveEndFetchService.LIZLLL);
            DataCenter dataCenter = rTSLiveEndFetchService.LIZ;
            if (dataCenter != null) {
                T data2 = c941030aUE.data;
                Intrinsics.checkNotNullExpressionValue(data2, "data");
                dataCenter.lambda$put$1("data_live_end_info", new C947200aeB((LiveEndInfo) data2, room3, ((LiveEndInfo) c941030aUE.data).getTabliveGuideData(), arrayListLJIIJJI));
            }
        }
        RTSLiveEndFetchService rTSLiveEndFetchService2 = (RTSLiveEndFetchService) aLambdaS495S0200000_22.l1;
        LiveEndInfo liveEndInfo2 = (LiveEndInfo) c941030aUE.data;
        String idStr = null;
        if (liveEndInfo2 != null && (anchorInfo2 = liveEndInfo2.getAnchorInfo()) != null && (room2 = anchorInfo2.getRoom()) != null && (owner2 = room2.getOwner()) != null) {
            followInfo = owner2.getFollowInfo();
        } else {
            followInfo = null;
        }
        String str = c941030aUE.logId;
        LiveEndInfo liveEndInfo3 = (LiveEndInfo) c941030aUE.data;
        if (liveEndInfo3 != null && (anchorInfo = liveEndInfo3.getAnchorInfo()) != null && (room = anchorInfo.getRoom()) != null && (owner = room.getOwner()) != null) {
            idStr = owner.getIdStr();
        }
        rTSLiveEndFetchService2.getClass();
        RTSLiveEndFetchService.LIZIZ(followInfo, str, idStr);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        Object objCreateFailure4;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        C18485075s c18485075s = (C18485075s) obj;
        try {
            Map<String, Object> map = c18485075s.LIZIZ;
            if (map != null) {
                obj5 = map.get("status");
            } else {
                obj5 = null;
            }
            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Int");
            objCreateFailure = Integer.valueOf(((Integer) obj5).intValue());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.gamestickerv2.componentv2.GameStickerLynxComponentV2$registerJsEvent$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = -1;
        }
        int iIntValue = ((Number) objCreateFailure).intValue();
        try {
            Map<String, Object> map2 = c18485075s.LIZIZ;
            if (map2 != null) {
                obj4 = map2.get("roomId");
            } else {
                obj4 = null;
            }
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
            objCreateFailure2 = (String) obj4;
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.li.ch.gamestickerv2.componentv2.GameStickerLynxComponentV2$registerJsEvent$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (Result.m1872isFailureimpl(objCreateFailure2)) {
            objCreateFailure2 = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        String str = (String) objCreateFailure2;
        try {
            Map<String, Object> map3 = c18485075s.LIZIZ;
            if (map3 != null) {
                obj3 = map3.get("errorMsg");
            } else {
                obj3 = null;
            }
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
            objCreateFailure3 = (String) obj3;
            Result.m1866constructorimpl(objCreateFailure3);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.a.li.ch.gamestickerv2.componentv2.GameStickerLynxComponentV2$registerJsEvent$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure3 = ResultKt.createFailure(th3);
            Result.m1866constructorimpl(objCreateFailure3);
        }
        if (Result.m1872isFailureimpl(objCreateFailure3)) {
            objCreateFailure3 = "";
        }
        try {
            Map<String, Object> map4 = c18485075s.LIZIZ;
            if (map4 != null) {
                obj2 = map4.get("errorCode");
            } else {
                obj2 = null;
            }
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
            objCreateFailure4 = Integer.valueOf(((Integer) obj2).intValue());
            Result.m1866constructorimpl(objCreateFailure4);
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.b.a.li.ch.gamestickerv2.componentv2.GameStickerLynxComponentV2$registerJsEvent$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure4 = ResultKt.createFailure(th4);
            Result.m1866constructorimpl(objCreateFailure4);
        }
        if (Result.m1872isFailureimpl(objCreateFailure4)) {
            objCreateFailure4 = 0;
        }
        int iIntValue2 = ((Number) objCreateFailure4).intValue();
        GameStickerLynxComponentV2 gameStickerLynxComponentV2 = (GameStickerLynxComponentV2) aLambdaS495S0200000_22.l1;
        HybridCard hybridCard = gameStickerLynxComponentV2.LJII;
        if (Intrinsics.areEqual(str, gameStickerLynxComponentV2.LIZIZ) || str.length() <= 0) {
            GameStickerLynxComponentV2 gameStickerLynxComponentV22 = (GameStickerLynxComponentV2) aLambdaS495S0200000_22.l1;
            Disposable disposable = gameStickerLynxComponentV22.LJFF;
            if (disposable != null) {
                disposable.dispose();
            }
            gameStickerLynxComponentV22.LJFF = null;
            ((Function5) aLambdaS495S0200000_22.l0).invoke(str, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), objCreateFailure3, hybridCard);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) {
        String idStr;
        String secUid;
        C947180ae9 c947180ae9;
        Object obj2;
        EndingPageAnchorInfo anchorInfo;
        Room room;
        String idStr2;
        TapEvent e = (TapEvent) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        Pair[] pairArr = new Pair[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://user/profile/");
        com.bytedance.android.live.base.model.user.User userInvoke = ((C947380aeT) aLambdaS495S0200000_22.l0).LIZJ.invoke();
        String str = "";
        if (userInvoke == null || (idStr = userInvoke.getIdStr()) == null) {
            idStr = "";
        }
        sb.append(idStr);
        sb.append("?sec_user_id=");
        com.bytedance.android.live.base.model.user.User userInvoke2 = ((C947380aeT) aLambdaS495S0200000_22.l0).LIZJ.invoke();
        if (userInvoke2 == null || (secUid = userInvoke2.getSecUid()) == null) {
            secUid = "";
        }
        sb.append(secUid);
        pairArr[0] = TuplesKt.to("schema", StringBuilderCache.release(sb));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        Map mapAsMutableMap = TypeIntrinsics.asMutableMap(mapMutableMapOf);
        C950140aiv.LJ(mapAsMutableMap);
        C950330ajE.LIZ(mapAsMutableMap, AFLambdaS362S0000000_9.get$arr$(44));
        C947380aeT c947380aeT = (C947380aeT) ((WeakReference) aLambdaS495S0200000_22.l1).get();
        if (c947380aeT != null && (c947180ae9 = c947380aeT.LIZLLL) != null) {
            InterfaceC947210aeC interfaceC947210aeCLIZJ = c947180ae9.LIZJ();
            InterfaceC947330aeO userInfo = interfaceC947210aeCLIZJ.getUserInfo();
            InterfaceC947170ae8 appInfo = interfaceC947210aeCLIZJ.getAppInfo();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LiveEndInfo liveEndInfo = c947180ae9.LJ;
            if (liveEndInfo != null && (anchorInfo = liveEndInfo.getAnchorInfo()) != null && (room = anchorInfo.getRoom()) != null && (idStr2 = room.getIdStr()) != null) {
                str = idStr2;
            }
            linkedHashMap.put("room_id", str);
            linkedHashMap.put("anchor_id", c947180ae9.LIZIZ());
            String str2 = ProfileManager.VERSION;
            linkedHashMap.put("is_live_end", ProfileManager.VERSION);
            linkedHashMap.put("enter_method", "live_end");
            linkedHashMap.put("enter_from_merge", "live_end");
            if (!userInfo.LIZ()) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_line", obj2);
            if (!appInfo.LJI()) {
                str2 = "0";
            }
            linkedHashMap.put("if_clear_mode", str2);
            c947180ae9.LIZLLL().LJIIJJI(linkedHashMap);
            c947180ae9.LIZLLL().LJIIIIZZ(linkedHashMap);
            c947180ae9.LIZLLL().LJIIJ("livesdk_enter_personal_detail", linkedHashMap, null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS495S0200000_22 aLambdaS495S0200000_22, Object obj) throws JSONException {
        boolean z;
        boolean booleanValue;
        boolean z2;
        EpisodePremierePlay episodePremierePlay;
        List<EpisodeHighLight> list;
        AbstractC923030a1C curExtendView;
        PreviewExtendArea it = (PreviewExtendArea) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ExtendAreaWidget extendAreaWidget = (ExtendAreaWidget) aLambdaS495S0200000_22.l1;
        boolean z3 = false;
        if (!Intrinsics.areEqual(extendAreaWidget.z, extendAreaWidget.f10140t) && ((ExtendAreaWidget) aLambdaS495S0200000_22.l1).z.LIZ.invoke(it).booleanValue()) {
            ExtendViewFlipper extendViewFlipper = ((ExtendAreaWidget) aLambdaS495S0200000_22.l1).x;
            if (extendViewFlipper != null && (curExtendView = extendViewFlipper.getCurExtendView()) != null && curExtendView.LIZIZ(it)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                C1EWD.LIZJ(4, "ExtendAreaWidget_", "数据无变化");
                return Boolean.FALSE;
            }
            if (((Room) aLambdaS495S0200000_22.l0).isMergeVSRoom()) {
                EpisodeExtraInfo episodeExtraInfo = ((Room) aLambdaS495S0200000_22.l0).episodeExtra;
                if (episodeExtraInfo != null && (episodePremierePlay = episodeExtraInfo.firstShowPlayControl) != null && (list = episodePremierePlay.highlights) != null && (!list.isEmpty())) {
                    z3 = true;
                }
                if (z3 && (it.getExtendType() == 12 || it.getExtendType() == 13)) {
                    C1EWD.LIZJ(4, "ExtendAreaWidget_", "vs preview play highlight ignore update");
                    return Boolean.FALSE;
                }
            }
            C1EWD.LIZJ(4, "ExtendAreaWidget_", "onDataUpdata");
            InterfaceC923930a2e interfaceC923930a2e = ((ExtendAreaWidget) aLambdaS495S0200000_22.l1).w;
            if (interfaceC923930a2e != null) {
                interfaceC923930a2e.LJI(it);
            }
            ((ExtendAreaWidget) aLambdaS495S0200000_22.l1).Ci(2);
            return Boolean.TRUE;
        }
        ExtendAreaWidget extendAreaWidget2 = (ExtendAreaWidget) aLambdaS495S0200000_22.l1;
        Room room = (Room) aLambdaS495S0200000_22.l0;
        extendAreaWidget2.getClass();
        if (room != null && room.isLocalLifeRoom()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "live_local_life_expand_tracker", 31744, true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.set1.LivePreviewLocalLifeSetting", "ena", "java/lang/Throwable", ProfileManager.VERSION);
                booleanValue = false;
            }
            if (booleanValue) {
                z3 = true;
            }
        }
        if (z3) {
            PreviewExposeData previewExposeData = ((Room) aLambdaS495S0200000_22.l0).exposeData;
            if (previewExposeData != null) {
                previewExposeData.setPreviewExtend(it);
            }
            ExtendAreaWidget extendAreaWidget3 = (ExtendAreaWidget) aLambdaS495S0200000_22.l1;
            extendAreaWidget3.zi(extendAreaWidget3.u, it, true);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mExtendConfig == ");
        sb.append(((ExtendAreaWidget) aLambdaS495S0200000_22.l1).z.LJFF);
        sb.append(" || ");
        sb.append(!((ExtendAreaWidget) aLambdaS495S0200000_22.l1).z.LIZ.invoke(it).booleanValue());
        C1EWD.LIZJ(4, "ExtendAreaWidget_", StringBuilderCache.release(sb));
        return Boolean.FALSE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(C947810afA c947810afA, InterfaceC948580agP interfaceC948580agP, int i) {
        super(1);
        this.$t = i;
        this.l1 = c947810afA;
        this.l0 = interfaceC948580agP;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS495S0200000_22(kotlin.jvm.functions.Function1 r3, kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r4, kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r5) {
        /*
            r2 = this;
            r2.$t = r5
            int r5 = 12 - r5
            if (r5 == 0) goto L10
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 1
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS495S0200000_22.<init>(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS495S0200000_22(kotlin.jvm.functions.Function0 r3, kotlin.jvm.functions.Function0<com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer> r4, kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function1<? super com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer, com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer>, kotlin.Unit> r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 11: goto Lf;
                case 17: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 1
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS495S0200000_22.<init>(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS495S0200000_22(X.InterfaceC948580agP r3, X.InterfaceC948580agP r4, kotlin.jvm.functions.Function0<com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData> r5) {
        /*
            r2 = this;
            r2.$t = r5
            if (r5 == 0) goto Le
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 1
        La:
            r1.<init>(r0)
            return
        Le:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 1
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS495S0200000_22.<init>(X.0agP, kotlin.jvm.functions.Function0, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(DetailLivePreviewContainer detailLivePreviewContainer, Room room, int i) {
        super(1);
        this.$t = i;
        this.l1 = detailLivePreviewContainer;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(ProfileGroupLiveMemberComponent profileGroupLiveMemberComponent, ProfileGroupLiveMemberComponent profileGroupLiveMemberComponent2, List<C0BJ6> list) {
        super(1);
        this.$t = list;
        this.l1 = profileGroupLiveMemberComponent;
        this.l0 = profileGroupLiveMemberComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS495S0200000_22(LiveAudienceEndFragment liveAudienceEndFragment, Room room, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveAudienceEndFragment;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS495S0200000_22(Map map, Map<String, String> map2, Map<String, String> map3) {
        super(1);
        this.$t = map3;
        this.l1 = map;
        this.l0 = map2;
    }
}
