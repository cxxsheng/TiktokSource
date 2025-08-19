package kotlin.jvm.internal;

import X.AbstractC934650aJw;
import X.AbstractC934800aKB;
import X.AbstractC939620aRx;
import X.BinderC280170Ark;
import X.C0A26;
import X.C0APH;
import X.C0RK7;
import X.C0ZP7;
import X.C0ZPO;
import X.C0ZUV;
import X.C0ZYA;
import X.C0ZYB;
import X.C0ZYG;
import X.C146D;
import X.C16EO;
import X.C1952207e1;
import X.C1EWD;
import X.C2226331By8;
import X.C2226341By9;
import X.C2323691Fqm;
import X.C274780Aj3;
import X.C445490HSe;
import X.C459601jr;
import X.C499840JcB;
import X.C780790UdG;
import X.C781050Udg;
import X.C902940ZNp;
import X.C903530ZPw;
import X.C905480ZXj;
import X.C907040ZbP;
import X.C916490Zqe;
import X.C917800Zsl;
import X.C920700ZxR;
import X.C922050Zzc;
import X.C925390a50;
import X.C928410a9s;
import X.C931970aFc;
import X.C932210aG0;
import X.C932320aGB;
import X.C932530aGW;
import X.C933160aHX;
import X.C933440aHz;
import X.C936250aMW;
import X.C936260aMX;
import X.C938500aQ9;
import X.C947000adr;
import X.C947180ae9;
import X.C947190aeA;
import X.C947280aeJ;
import X.C947290aeK;
import X.C947300aeL;
import X.C947310aeM;
import X.C947380aeT;
import X.C947410aeW;
import X.C947450aea;
import X.C947490aee;
import X.C947630aes;
import X.C947640aet;
import X.C947680aex;
import X.C947690aey;
import X.C947730af2;
import X.C947740af3;
import X.C947760af5;
import X.C947810afA;
import X.C947820afB;
import X.C947860afF;
import X.C947890afI;
import X.C947900afJ;
import X.C947910afK;
import X.C947920afL;
import X.C947930afM;
import X.C947970afQ;
import X.C948120aff;
import X.C948130afg;
import X.C948250afs;
import X.C948290afw;
import X.C948320afz;
import X.C948380ag5;
import X.C948400ag7;
import X.C948440agB;
import X.C948460agD;
import X.C948470agE;
import X.C948490agG;
import X.C948570agO;
import X.C948600agR;
import X.C948740agf;
import X.C948760agh;
import X.C948770agi;
import X.C948820agn;
import X.C948840agp;
import X.C948860agr;
import X.C948870ags;
import X.C948900agv;
import X.C948920agx;
import X.C948930agy;
import X.C948980ah3;
import X.C949050ahA;
import X.C949100ahF;
import X.C949120ahH;
import X.C949160ahL;
import X.C949190ahO;
import X.C949210ahQ;
import X.C949360ahf;
import X.C949370ahg;
import X.C949440ahn;
import X.C949490ahs;
import X.C950220aj3;
import X.C950360ajH;
import X.C950790ajy;
import X.C952350amU;
import X.C955330arI;
import X.C956400at1;
import X.InterfaceC1659530tB6;
import X.InterfaceC20106713f4;
import X.InterfaceC500170Jci;
import X.InterfaceC905600ZXv;
import X.InterfaceC909170Zeq;
import X.InterfaceC915280Zoh;
import X.InterfaceC915360Zop;
import X.InterfaceC936330aMe;
import X.InterfaceC947210aeC;
import X.InterfaceC947220aeD;
import X.InterfaceC947230aeE;
import X.InterfaceC948580agP;
import X.InterfaceC948630agU;
import X.InterfaceC949680aiB;
import X.InterfaceC949780aiL;
import X.InterfaceC949960aid;
import X.InterfaceC950260aj7;
import X.InterfaceC955240ar9;
import X.InterfaceC956240asl;
import X.InterfaceC956410at2;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ad.common.trace.impl.common.CommonTraceImpl;
import com.bytedance.android.dynamic.ComponentsImageViewLiveImageViewKt;
import com.bytedance.android.dynamic.LiveDynamicPageFetchType;
import com.bytedance.android.dynamic.TabItemKey;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAudienceData;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileSetting;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.activity.ActivityMonitor;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.live.platformplayer.room.PullStreamTask;
import com.bytedance.android.live.platformplayer.utils.RoomBaseSessionExtKt;
import com.bytedance.android.live.profile.ui.base.BaseUiBehavior;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.v2.StrategyEngine;
import com.bytedance.android.live.v2.StrategyTracker;
import com.bytedance.android.live.v2.TriggerCalculateSource;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_MODEL_RATE_AUDIENCE;
import com.bytedance.android.livesdk.chatroom.helper.LiveRoomEnvProvider;
import com.bytedance.android.livesdk.chatroom.model.EndingPageReservation;
import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.android.livesdk.chatroom.model.LiveEndingReplayInfo;
import com.bytedance.android.livesdk.chatroom.model.RecommendedRooms;
import com.bytedance.android.livesdk.chatroom.monitor.ActivityBaseTimeMonitor;
import com.bytedance.android.livesdk.chatroom.room.apm.BlackScreenMonitor;
import com.bytedance.android.livesdk.dsl.api.IDSLManagerService;
import com.bytedance.android.livesdk.dsl.recyclerview.SingleDSLViewHolder;
import com.bytedance.android.livesdk.feedback.view.preview.LargeCardReplaceViewGroup;
import com.bytedance.android.livesdk.feedback.view.preview.SmallCardReplaceViewGroup;
import com.bytedance.android.livesdk.headset.HeadsetServiceImpl;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.notification.AudioLiveService;
import com.bytedance.android.livesdk.paas.HostInfoPresenter;
import com.bytedance.android.livesdk.performance.HotRoomCollectLogService;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.PlayerEventHub;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdk.player.extrarender.gamev2.GameExtraPlayerController;
import com.bytedance.android.livesdk.player.extrarender.gamev2.GameRenderInfoHandler;
import com.bytedance.android.livesdk.player.monitor.LivePlayerExceptionLogger;
import com.bytedance.android.livesdk.player.roisr.RoiSrServiceImpl;
import com.bytedance.android.livesdk.player.statehandler.BackgroundStateHandler;
import com.bytedance.android.livesdk.player.statehandler.PreparingStateHandler;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.FloatWindowBusinessLine;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.performance.Performance;
import com.bytedance.android.livesdkapi.roomplayer.IFrameCallback;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.SwitchResolutionResult;
import com.bytedance.android.livesdkapi.service.HeadsetType;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.lynx.service.BulletContextService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.aweme.hunter.component.live.HunterLiveContainer;
import com.bytedance.keva.Keva;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightEnvironment;
import com.bytedance.kmp.live.ug.livetab.skylight.environment.ISkylightViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.model.KMPTabUIInfo;
import com.bytedance.livesdk.preview.AbsPreviewDelegateViewHolder;
import com.bytedance.livesdk.preview.event.VHEvent;
import com.bytedance.livesdk.preview.merge.AbsMergeWidget;
import com.bytedance.livesdk.preview.widgets.AbsPlayerWidget;
import com.bytedance.locallife.live.view.LiveLifeAtmosphereAnimView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.endlive.ComponentsButtonKt;
import com.bytedance.salamander.endlive.ComponentsLiveCoverPlayerKt;
import com.bytedance.salamander.endlive.EndLiveDynamicTag;
import com.bytedance.salamander.endlive.LogClass;
import com.bytedance.salamander.endlive.REPLAY_STATUS;
import com.bytedance.salamander.endlive.ShowRecommendHeight;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.relax.relaxframework.AlignItems;
import com.relax.relaxframework.AttributeNumberValuePattern;
import com.relax.relaxframework.CSSModifierProperty;
import com.relax.relaxframework.ElementAttribute;
import com.relax.relaxframework.FlexAlignType;
import com.relax.relaxframework.FlexDirection;
import com.relax.relaxframework.JustifyContent;
import com.relax.relaxframework.JustifyContentType;
import com.relax.relaxframework.LinearCrossGravity;
import com.relax.relaxframework.LinearGravity;
import com.relax.relaxframework.LinearOrientation;
import com.relax.relaxframework.ModifierEngine;
import com.relax.relaxframework.ModifierValuePattern;
import com.relax.relaxframework.ModifierValue_BorderStyle;
import com.relax.relaxframework.ModifierValue_BoxSizing;
import com.relax.relaxframework.ModifierValue_FontStyle;
import com.relax.relaxframework.ModifierValue_FontWeight;
import com.relax.relaxframework.ModifierValue_Overflow;
import com.relax.relaxframework.ModifierValue_TextAlign;
import com.relax.relaxframework.ModifierValue_TextDecorationLine;
import com.relax.relaxframework.ModifierValue_TextOverflow;
import com.relax.relaxframework.ModifierValue_WhiteSpace;
import com.relax.relaxframework.OwnerImpl;
import com.relax.relaxframework.ReactiveRuntime;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.relaxframework.RelaxInstance;
import com.relax.relaxframework.RxElementImpl;
import com.relax.relaxframework.RxTextImpl;
import com.relax.relaxframework.ScrollOrientation;
import com.relax.relaxframework.TapEvent;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.component.show.ComponentShowManager;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.widget.numindicator.NearbyUgcDetailNumIndicatorLayoutManager;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.widget.numindicator.NearbyUgcDetailNumIndicatorRecyclerView;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.widget.numindicator.NearbyUgcDetailNumIndicatorView;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LiveCachePoolOpt;
import com.ss.android.ugc.aweme.experiment.LiveTabHotUpdateOpt;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.component.LiveComponent;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewEndLiveCardExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.BottomBarShowStrategy;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.notintersting.NotInterestingLiveReasonAction;
import com.ss.android.ugc.aweme.feed.viewholder.FormatLivePlayerViewHolder;
import com.ss.android.ugc.aweme.feed.widget.backCard.LivePreviewRoomBackCardWidget;
import com.ss.android.ugc.aweme.feed.widget.backCard.model.LiveRoomBackPreviewShowKeva;
import com.ss.android.ugc.aweme.feed.widget.enterguidearea.CleanScreenExtraGuideViewFactory;
import com.ss.android.ugc.aweme.feed.widget.enterguidearea.LandScapeExtraGuideViewFactory;
import com.ss.android.ugc.aweme.feed.widget.enterguidearea.view.LiveExtraLandscapeAndCleanScreenGuideView;
import com.ss.android.ugc.aweme.hotspot.ui.indicator.HotSpotVideoNumIndicatorLayoutManager;
import com.ss.android.ugc.aweme.hotspot.ui.indicator.HotSpotVideoNumIndicatorRecyclerView;
import com.ss.android.ugc.aweme.hotspot.ui.indicator.HotSpotVideoNumIndicatorView;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.live.InteractFeedViewManager;
import com.ss.android.ugc.aweme.live.cache.LiveCacheManager;
import com.ss.android.ugc.aweme.live.feedpage.CheckLiveStatusComponentV2;
import com.ss.android.ugc.aweme.live.feedpage.LiveTabHotUpdateHelper;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.music.template.MusicDetailTemplateViewHolder;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.teen.detailfeed.ui.indicator.TeenHotSpotVideoNumIndicatorLayoutManager;
import com.ss.android.ugc.aweme.teen.detailfeed.ui.indicator.TeenHotSpotVideoNumIndicatorRecyclerView;
import com.ss.android.ugc.aweme.teen.detailfeed.ui.indicator.TeenHotSpotVideoNumIndicatorView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.xtab.newtab.component.KMPRevisitComponent;
import com.ss.android.ugc.aweme.xtab.newtab.component.LiveMultiTabComponent;
import com.ss.android.ugc.aweme.xtab.newtab.preload.viewholder.AbsLiveTabViewHolderPreloadProvider;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.ui.LiveTabCommonRecyclerView;
import com.ss.android.ugc.aweme.xtab.newtab.view.LiveChannelMultiTabView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.ttm.player.MediaPlayer;
import com.ss.videoarch.liveplayer.w;
import com.xiaomi.camera.sdk.BuildConfig;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ALambdaS547S0200000_22 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(C499840JcB c499840JcB, C499840JcB c499840JcB2, WeakReference<C499840JcB> weakReference) {
        super(0);
        this.$t = weakReference;
        this.l0 = c499840JcB;
        this.l1 = c499840JcB2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(C0ZPO c0zpo, GameRenderInfoHandler gameRenderInfoHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0zpo;
        this.l1 = gameRenderInfoHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(C905480ZXj c905480ZXj, C0ZYG c0zyg, int i) {
        super(0);
        this.$t = i;
        this.l1 = c905480ZXj;
        this.l0 = c0zyg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(InterfaceC909170Zeq interfaceC909170Zeq, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC909170Zeq;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(C917800Zsl c917800Zsl, LivePreviewRoomBackCardWidget livePreviewRoomBackCardWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = c917800Zsl;
        this.l1 = livePreviewRoomBackCardWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(C932320aGB c932320aGB, AbsLiveTabViewHolderPreloadProvider absLiveTabViewHolderPreloadProvider, int i) {
        super(0);
        this.$t = i;
        this.l0 = c932320aGB;
        this.l1 = absLiveTabViewHolderPreloadProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(C933160aHX c933160aHX, KMPRevisitComponent kMPRevisitComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = c933160aHX;
        this.l1 = kMPRevisitComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(C933160aHX c933160aHX, LiveMultiTabComponent liveMultiTabComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = c933160aHX;
        this.l1 = liveMultiTabComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(C947190aeA c947190aeA, C947180ae9 c947180ae9, int i) {
        super(0);
        this.$t = i;
        this.l1 = c947190aeA;
        this.l0 = c947180ae9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(C947190aeA c947190aeA, C947190aeA c947190aeA2, Function0<Boolean> function0) {
        super(0);
        this.$t = function0;
        this.l1 = c947190aeA;
        this.l0 = c947190aeA2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(C947280aeJ c947280aeJ, C947280aeJ c947280aeJ2, Function1<? super Function1<? super Boolean, Boolean>, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l0 = c947280aeJ;
        this.l1 = c947280aeJ2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(C947380aeT c947380aeT, C947380aeT c947380aeT2, Function1<? super Function1<? super Boolean, Boolean>, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l0 = c947380aeT;
        this.l1 = c947380aeT2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(C947450aea c947450aea, C947450aea c947450aea2, Function0<String> function0) {
        super(0);
        this.$t = function0;
        this.l1 = c947450aea;
        this.l0 = c947450aea2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(C947490aee c947490aee, C947490aee c947490aee2, Function0<? extends ArrayList<Room>> function0) {
        super(0);
        this.$t = function0;
        this.l0 = c947490aee;
        this.l1 = c947490aee2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(C947490aee c947490aee, C947490aee c947490aee2, Function1<? super Function1<? super Integer, Integer>, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l0 = c947490aee;
        this.l1 = c947490aee2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(C947640aet c947640aet, C947640aet c947640aet2, Function0<String> function0) {
        super(0);
        this.$t = function0;
        this.l0 = c947640aet;
        this.l1 = c947640aet2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(C947730af2 c947730af2, C947730af2 c947730af22, WeakReference<C947730af2> weakReference) {
        super(0);
        this.$t = weakReference;
        this.l0 = c947730af2;
        this.l1 = c947730af22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(C947740af3 c947740af3, C947740af3 c947740af32, WeakReference<C947740af3> weakReference) {
        super(0);
        this.$t = weakReference;
        this.l0 = c947740af3;
        this.l1 = c947740af32;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(C947810afA c947810afA, C947810afA c947810afA2, Function0<String> function0) {
        super(0);
        this.$t = function0;
        this.l1 = c947810afA;
        this.l0 = c947810afA2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(C947860afF c947860afF, C947860afF c947860afF2, Function0<Boolean> function0) {
        super(0);
        this.$t = function0;
        this.l1 = c947860afF;
        this.l0 = c947860afF2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(C947900afJ c947900afJ, C947900afJ c947900afJ2, Function0<String> function0) {
        super(0);
        this.$t = function0;
        this.l1 = c947900afJ;
        this.l0 = c947900afJ2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(C947910afK c947910afK, C947910afK c947910afK2, Function0<String> function0) {
        super(0);
        this.$t = function0;
        this.l1 = c947910afK;
        this.l0 = c947910afK2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(C948120aff c948120aff, C948120aff c948120aff2, Function1<? super TapEvent, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = c948120aff;
        this.l0 = c948120aff2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(C948130afg c948130afg, C948130afg c948130afg2, Function0<String> function0) {
        super(0);
        this.$t = function0;
        this.l0 = c948130afg;
        this.l1 = c948130afg2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(C948380ag5 c948380ag5, C948380ag5 c948380ag52, Function1<? super Long, String> function1) {
        super(0);
        this.$t = function1;
        this.l1 = c948380ag5;
        this.l0 = c948380ag52;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS547S0200000_22(X.C948440agB r3, X.C948440agB r4, kotlin.jvm.functions.Function0<java.lang.String> r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 66: goto Lf;
                case 67: goto Lf;
                case 68: goto Lf;
                case 69: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 0
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS547S0200000_22.<init>(X.0agB, kotlin.jvm.functions.Function0, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(InterfaceC948580agP interfaceC948580agP, C947730af2 c947730af2, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC948580agP;
        this.l1 = c947730af2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(C948740agf c948740agf, C948740agf c948740agf2, Function1<? super TapEvent, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l0 = c948740agf;
        this.l1 = c948740agf2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(C948840agp c948840agp, C948840agp<Object> c948840agp2, C948820agn<Object> c948820agn) {
        super(0);
        this.$t = c948820agn;
        this.l0 = c948840agp;
        this.l1 = c948840agp2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(InterfaceC949680aiB interfaceC949680aiB, InterfaceC949680aiB interfaceC949680aiB2, Function0<Long> function0) {
        super(0);
        this.$t = function0;
        this.l0 = interfaceC949680aiB;
        this.l1 = interfaceC949680aiB2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(InterfaceC955240ar9 interfaceC955240ar9, NewProfileUser newProfileUser, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC955240ar9;
        this.l1 = newProfileUser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(C146D c146d, BaseAdFeedComponent baseAdFeedComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = c146d;
        this.l1 = baseAdFeedComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(Activity activity, Uri uri, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(Activity activity, SchemaInfo schemaInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = schemaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(Context context, DataCenter dataCenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(Context context, HunterLiveContainer hunterLiveContainer, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = hunterLiveContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(Context context, NearbyUgcDetailNumIndicatorView nearbyUgcDetailNumIndicatorView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = nearbyUgcDetailNumIndicatorView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(Context context, CleanScreenExtraGuideViewFactory cleanScreenExtraGuideViewFactory, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = cleanScreenExtraGuideViewFactory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(Context context, LandScapeExtraGuideViewFactory landScapeExtraGuideViewFactory, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = landScapeExtraGuideViewFactory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(Context context, HotSpotVideoNumIndicatorView hotSpotVideoNumIndicatorView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = hotSpotVideoNumIndicatorView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(Context context, TeenHotSpotVideoNumIndicatorView teenHotSpotVideoNumIndicatorView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = teenHotSpotVideoNumIndicatorView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(ViewGroup viewGroup, Ref.IntRef intRef, int i) {
        super(0);
        this.$t = i;
        this.l0 = viewGroup;
        this.l1 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(MutableLiveData mutableLiveData, MutableLiveData<Boolean> mutableLiveData2, AudioLiveService audioLiveService) {
        super(0);
        this.$t = audioLiveService;
        this.l0 = mutableLiveData;
        this.l1 = mutableLiveData2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(NewProfileUser newProfileUser, C955330arI c955330arI, int i) {
        super(0);
        this.$t = i;
        this.l0 = newProfileUser;
        this.l1 = c955330arI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(NewProfileUser newProfileUser, BaseUiBehavior baseUiBehavior, int i) {
        super(0);
        this.$t = i;
        this.l0 = newProfileUser;
        this.l1 = baseUiBehavior;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(PullStreamTask pullStreamTask, C0ZUV c0zuv, int i) {
        super(0);
        this.$t = i;
        this.l1 = pullStreamTask;
        this.l0 = c0zuv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(StrategyEngine strategyEngine, StrategyEngine strategyEngine2, ArrayList<String> arrayList) {
        super(0);
        this.$t = arrayList;
        this.l1 = strategyEngine;
        this.l0 = strategyEngine2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(ActivityBaseTimeMonitor activityBaseTimeMonitor, ActivityBaseTimeMonitor activityBaseTimeMonitor2, LinkedHashMap<String, Long> linkedHashMap) {
        super(0);
        this.$t = linkedHashMap;
        this.l1 = activityBaseTimeMonitor;
        this.l0 = activityBaseTimeMonitor2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(BlackScreenMonitor blackScreenMonitor, ILivePlayerClient iLivePlayerClient, int i) {
        super(0);
        this.$t = i;
        this.l1 = blackScreenMonitor;
        this.l0 = iLivePlayerClient;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(SingleDSLViewHolder singleDSLViewHolder, InterfaceC956240asl interfaceC956240asl, int i) {
        super(0);
        this.$t = i;
        this.l1 = singleDSLViewHolder;
        this.l0 = interfaceC956240asl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(LargeCardReplaceViewGroup largeCardReplaceViewGroup, InterfaceC915280Zoh interfaceC915280Zoh, int i) {
        super(0);
        this.$t = i;
        this.l1 = largeCardReplaceViewGroup;
        this.l0 = interfaceC915280Zoh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(SmallCardReplaceViewGroup smallCardReplaceViewGroup, InterfaceC915360Zop interfaceC915360Zop, int i) {
        super(0);
        this.$t = i;
        this.l1 = smallCardReplaceViewGroup;
        this.l0 = interfaceC915360Zop;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(HeadsetServiceImpl headsetServiceImpl, HeadsetType headsetType, int i) {
        super(0);
        this.$t = i;
        this.l1 = headsetServiceImpl;
        this.l0 = headsetType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(LivePlayerClient livePlayerClient, Surface surface, int i) {
        super(0);
        this.$t = i;
        this.l1 = livePlayerClient;
        this.l0 = surface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(LivePlayerExceptionLogger livePlayerExceptionLogger, LivePlayerExceptionLogger livePlayerExceptionLogger2, HashMap<String, String> map) {
        super(0);
        this.$t = map;
        this.l1 = livePlayerExceptionLogger;
        this.l0 = livePlayerExceptionLogger2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(RoiSrServiceImpl roiSrServiceImpl, ILivePlayerClient iLivePlayerClient, int i) {
        super(0);
        this.$t = i;
        this.l1 = roiSrServiceImpl;
        this.l0 = iLivePlayerClient;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(PreparingStateHandler preparingStateHandler, PreparingStateHandler preparingStateHandler2, Pair<Integer, Integer> pair) {
        super(0);
        this.$t = pair;
        this.l1 = preparingStateHandler;
        this.l0 = preparingStateHandler2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(IRoomLifecycleObserver iRoomLifecycleObserver, Room room, int i) {
        super(0);
        this.$t = i;
        this.l0 = iRoomLifecycleObserver;
        this.l1 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(AbsMergeWidget absMergeWidget, VHEvent vHEvent, int i) {
        super(0);
        this.$t = i;
        this.l1 = absMergeWidget;
        this.l0 = vHEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(LiveLifeAtmosphereAnimView liveLifeAtmosphereAnimView, AnimatedDrawable2 animatedDrawable2, int i) {
        super(0);
        this.$t = i;
        this.l1 = liveLifeAtmosphereAnimView;
        this.l0 = animatedDrawable2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(OwnerImpl ownerImpl, OwnerImpl ownerImpl2, ArrayList<Function0<Unit>> arrayList) {
        super(0);
        this.$t = arrayList;
        this.l1 = ownerImpl;
        this.l0 = ownerImpl2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(ReactiveRuntime reactiveRuntime, RelaxInstance relaxInstance, int i) {
        super(0);
        this.$t = i;
        this.l0 = reactiveRuntime;
        this.l1 = relaxInstance;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(LiveComponent liveComponent, InterfaceC1659530tB6 interfaceC1659530tB6, int i) {
        super(0);
        this.$t = i;
        this.l1 = liveComponent;
        this.l0 = interfaceC1659530tB6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams, int i) {
        super(0);
        this.$t = i;
        this.l0 = bottomBarInfo;
        this.l1 = videoItemParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(NotInterestingLiveReasonAction notInterestingLiveReasonAction, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = notInterestingLiveReasonAction;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(FormatLivePlayerViewHolder formatLivePlayerViewHolder, C928410a9s c928410a9s, int i) {
        super(0);
        this.$t = i;
        this.l1 = formatLivePlayerViewHolder;
        this.l0 = c928410a9s;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(InteractFeedViewManager interactFeedViewManager, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = interactFeedViewManager;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(CheckLiveStatusComponentV2 checkLiveStatusComponentV2, InterfaceC1659530tB6 interfaceC1659530tB6, int i) {
        super(0);
        this.$t = i;
        this.l1 = checkLiveStatusComponentV2;
        this.l0 = interfaceC1659530tB6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(com.ss.android.ugc.aweme.live.view.LiveLifeAtmosphereAnimView liveLifeAtmosphereAnimView, AnimatedDrawable2 animatedDrawable2, int i) {
        super(0);
        this.$t = i;
        this.l1 = liveLifeAtmosphereAnimView;
        this.l0 = animatedDrawable2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(MusicDetailTemplateViewHolder musicDetailTemplateViewHolder, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = musicDetailTemplateViewHolder;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(w wVar, LivePlayerClient livePlayerClient, int i) {
        super(0);
        this.$t = i;
        this.l0 = wVar;
        this.l1 = livePlayerClient;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(WeakReference weakReference, WeakReference<C947280aeJ> weakReference2, Function0<Boolean> function0) {
        super(0);
        this.$t = function0;
        this.l1 = weakReference;
        this.l0 = weakReference2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(ArrayList arrayList, ArrayList<T> arrayList2, Function2<? super T, ? super Integer, ? extends InterfaceC500170Jci> function2) {
        super(0);
        this.$t = function2;
        this.l0 = arrayList;
        this.l1 = arrayList2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(List list, List<String> list2, Function2<? super List<? extends Aweme>, ? super Integer, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l0 = list;
        this.l1 = list2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS547S0200000_22(kotlin.jvm.functions.Function0 r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4, X.C947290aeK r5) {
        /*
            r2 = this;
            r2.$t = r5
            int r5 = 122 - r5
            if (r5 == 0) goto L10
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 0
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 0
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS547S0200000_22.<init>(kotlin.jvm.functions.Function0, X.0aeK, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(Function0 function0, Function0<Boolean> function02, C947300aeL c947300aeL) {
        super(0);
        this.$t = c947300aeL;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(Function0 function0, Function0<Boolean> function02, C947410aeW c947410aeW) {
        super(0);
        this.$t = c947410aeW;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(Function0 function0, Function0<Boolean> function02, C947450aea c947450aea) {
        super(0);
        this.$t = c947450aea;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(Function0 function0, Function0<? extends ArrayList<Room>> function02, C947490aee c947490aee) {
        super(0);
        this.$t = c947490aee;
        this.l1 = function0;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(Function0 function0, Function0<Integer> function02, C948490agG c948490agG) {
        super(0);
        this.$t = c948490agG;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(Function0 function0, Function0<C948570agO> function02, InterfaceC948580agP interfaceC948580agP) {
        super(0);
        this.$t = interfaceC948580agP;
        this.l1 = function0;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(Function0 function0, Function0<? extends TabItemKey> function02, C948600agR c948600agR) {
        super(0);
        this.$t = c948600agR;
        this.l1 = function0;
        this.l0 = function02;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS547S0200000_22(kotlin.jvm.functions.Function0 r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4, X.C948820agn<java.lang.Integer> r5) {
        /*
            r2 = this;
            r2.$t = r5
            int r5 = 32 - r5
            if (r5 == 0) goto L10
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 0
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 0
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS547S0200000_22.<init>(kotlin.jvm.functions.Function0, X.0agn, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(Function0 function0, Function0<Boolean> function02, C949190ahO c949190ahO) {
        super(0);
        this.$t = c949190ahO;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(Function0 function0, Function0<Boolean> function02, InterfaceC949680aiB interfaceC949680aiB) {
        super(0);
        this.$t = interfaceC949680aiB;
        this.l1 = function0;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(Function0 function0, Function0<? extends User> function02, WeakReference<C947190aeA> weakReference) {
        super(0);
        this.$t = weakReference;
        this.l0 = function0;
        this.l1 = function02;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS547S0200000_22(kotlin.jvm.functions.Function0 r3, kotlin.jvm.functions.Function0<com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData> r4, kotlin.jvm.functions.Function0<com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAudienceData> r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 9: goto Lf;
                case 10: goto Lf;
                case 16: goto Lf;
                case 17: goto Lf;
                case 25: goto Lf;
                case 26: goto Lf;
                case 35: goto Lf;
                case 38: goto Lf;
                case 46: goto Lf;
                case 61: goto Lf;
                case 62: goto Lf;
                case 76: goto Lf;
                case 77: goto Lf;
                case 79: goto Lf;
                case 149: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 0
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS547S0200000_22.<init>(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS547S0200000_22(kotlin.jvm.functions.Function0 r3, kotlin.jvm.functions.Function0<com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData> r4, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 4: goto Lf;
                case 14: goto Lf;
                case 15: goto Lf;
                case 22: goto Lf;
                case 23: goto Lf;
                case 27: goto Lf;
                case 80: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 0
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS547S0200000_22.<init>(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(Function0 function0, Function0<String> function02, Function2<? super Boolean, ? super String, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l0 = function0;
        this.l1 = function02;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS547S0200000_22(kotlin.jvm.functions.Function0 r3, kotlin.jvm.functions.Function0<java.lang.Integer> r4, kotlin.jvm.internal.Ref.ObjectRef<X.InterfaceC948610agS> r5) {
        /*
            r2 = this;
            r2.$t = r5
            int r5 = 78 - r5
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
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS547S0200000_22.<init>(kotlin.jvm.functions.Function0, kotlin.jvm.internal.Ref$ObjectRef, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(Function1 function1, Function1<? super TapEvent, Unit> function12, C948120aff c948120aff) {
        super(0);
        this.$t = c948120aff;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(Function1 function1, Function1<? super InterfaceC949780aiL, Object> function12, OwnerImpl ownerImpl) {
        super(0);
        this.$t = ownerImpl;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(Function1 function1, Function1<? super T, Unit> function12, RxElementImpl rxElementImpl) {
        super(0);
        this.$t = rxElementImpl;
        this.l0 = function1;
        this.l1 = function12;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS547S0200000_22(kotlin.jvm.functions.Function1 r3, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r4, kotlin.jvm.functions.Function0<com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData> r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 3: goto Lf;
                case 5: goto Lf;
                case 6: goto Lf;
                case 7: goto Lf;
                case 8: goto Lf;
                case 59: goto Lf;
                case 128: goto Lf;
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
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS547S0200000_22.<init>(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(Function1 function1, Function1<? super TapEvent, Unit> function12, Function1<? super TapEvent, Unit> function13) {
        super(0);
        this.$t = function13;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(Function1 function1, Function1<? super Function1<? super C781050Udg, C781050Udg>, Unit> function12, Function2<? super LiveDynamicPageFetchType, ? super Function0<Unit>, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(Function2 function2, Function2<? super Long, ? super Long, Object[]> function22, C948120aff c948120aff) {
        super(0);
        this.$t = c948120aff;
        this.l0 = function2;
        this.l1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.ObjectRef<C947290aeK> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l0 = booleanRef;
        this.l1 = booleanRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(Ref.LongRef longRef, AbsPlayerWidget absPlayerWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = longRef;
        this.l1 = absPlayerWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(Ref.ObjectRef objectRef, Ref.ObjectRef<ArrayList<C949100ahF<C948860agr<Object>>>> objectRef2, C948930agy<Object> c948930agy) {
        super(0);
        this.$t = c948930agy;
        this.l1 = objectRef;
        this.l0 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(Ref.ObjectRef objectRef, Ref.ObjectRef<WeakReference<C947300aeL>> objectRef2, Function1<? super Function1<? super Integer, Integer>, Unit> function1) {
        super(0);
        this.$t = function1;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ((RoiSrServiceImpl) aLambdaS547S0200000_22.l1).registerPlayerEvent((ILivePlayerClient) aLambdaS547S0200000_22.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ((AbsMergeWidget) aLambdaS547S0200000_22.l1).handleLifeEvent((VHEvent) aLambdaS547S0200000_22.l0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$159(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        return ((Function1) aLambdaS547S0200000_22.l0).invoke((OwnerImpl) aLambdaS547S0200000_22.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        final LiveComponent liveComponent = (LiveComponent) aLambdaS547S0200000_22.l1;
        final InterfaceC1659530tB6 interfaceC1659530tB6 = (InterfaceC1659530tB6) aLambdaS547S0200000_22.l0;
        return new InterfaceC20106713f4() { // from class: X.0aA9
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
            public final String LJIILL(Aweme aweme, String str) {
                return null;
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
                return "LiveComponent";
            }

            @Override // X.InterfaceC20106713f4
            public final boolean t6() {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final int LJJIJIIJI(Aweme aweme, String str, String enterMethod) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                return -1;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJIZ(IFeedViewHolder iFeedViewHolder, Aweme aweme, String enterMethod) {
                IFeedPlayerView feedPlayerView;
                IFeedPlayerView feedPlayerView2;
                IFeedPlayerView feedPlayerView3;
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                int iHashCode = enterMethod.hashCode();
                IFeedPlayerView feedPlayerView4 = null;
                if (iHashCode != -2129411402) {
                    if (iHashCode != -557192959) {
                        if (iHashCode == 464806894 && enterMethod.equals("textureAvailable") && aweme != null && aweme.isLive()) {
                            liveComponent.LJLIL(iFeedViewHolder, aweme);
                        }
                    } else if (enterMethod.equals("resumePlay")) {
                        LiveComponent liveComponent2 = liveComponent;
                        if (iFeedViewHolder != null) {
                            feedPlayerView4 = iFeedViewHolder.getFeedPlayerView();
                        }
                        liveComponent2.getClass();
                        if (feedPlayerView4 != null && feedPlayerView4.getContentType() == 2) {
                            interfaceC1659530tB6.feedPlayerContext().LJJIII();
                            if (iFeedViewHolder != null && (feedPlayerView3 = iFeedViewHolder.getFeedPlayerView()) != null) {
                                ILiveService liveService = TTLiveService.getLiveService();
                                if (liveService != null && Intrinsics.areEqual(liveService.getLiveSettingValue("vs_preview_stream_prerender_setting", Boolean.FALSE), Boolean.TRUE)) {
                                    feedPlayerView3.setResumePlay(true);
                                }
                                feedPlayerView3.resumeFeedPlay(aweme);
                            }
                            ALog.i("LiveComponent", "resumePlay: aweme is live, do play live");
                            return true;
                        }
                    }
                } else if (enterMethod.equals("startPlay")) {
                    LiveComponent liveComponent3 = liveComponent;
                    if (iFeedViewHolder != null) {
                        feedPlayerView = iFeedViewHolder.getFeedPlayerView();
                    } else {
                        feedPlayerView = null;
                    }
                    liveComponent3.getClass();
                    if (feedPlayerView != null && feedPlayerView.getContentType() == 2) {
                        liveComponent.LJLIL(iFeedViewHolder, aweme);
                        ALog.i("LiveComponent", "tryPlay: aweme is live, do play live");
                        return true;
                    }
                    LiveComponent liveComponent4 = liveComponent;
                    if (iFeedViewHolder != null) {
                        feedPlayerView4 = iFeedViewHolder.getFeedPlayerView();
                    }
                    liveComponent4.getClass();
                    if (feedPlayerView4 != null && feedPlayerView4.getContentType() == 4) {
                        liveComponent.getClass();
                        if (iFeedViewHolder != null && aweme != null && (feedPlayerView2 = iFeedViewHolder.getFeedPlayerView()) != null) {
                            feedPlayerView2.resumeFeedPlay(aweme);
                        }
                        ALog.i("LiveComponent", "tryPlay: aweme is replay, do play replay content");
                        return true;
                    }
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        return new C916490Zqe((Context) aLambdaS547S0200000_22.l0, ((CleanScreenExtraGuideViewFactory) aLambdaS547S0200000_22.l1).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        return new LiveExtraLandscapeAndCleanScreenGuideView((Context) aLambdaS547S0200000_22.l0, ((LandScapeExtraGuideViewFactory) aLambdaS547S0200000_22.l1).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ((InterfaceC955240ar9) aLambdaS547S0200000_22.l0).LIZLLL((NewProfileUser) aLambdaS547S0200000_22.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ((InterfaceC955240ar9) aLambdaS547S0200000_22.l0).LIZLLL((NewProfileUser) aLambdaS547S0200000_22.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ((InterfaceC955240ar9) aLambdaS547S0200000_22.l0).LJII(((NewProfileUser) aLambdaS547S0200000_22.l1).mProfileSkin);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ((InterfaceC955240ar9) aLambdaS547S0200000_22.l0).LJFF((NewProfileUser) aLambdaS547S0200000_22.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ((IRoomLifecycleObserver) aLambdaS547S0200000_22.l0).onRoomPreloadV2((Room) aLambdaS547S0200000_22.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        IFrameCallback iFrameCallback = ((LivePlayerClient) aLambdaS547S0200000_22.l1).mFrameCallback;
        if (iFrameCallback != null) {
            iFrameCallback.onFrame((Surface) aLambdaS547S0200000_22.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ((BackgroundStateHandler) aLambdaS547S0200000_22.l1).LIZ.f.LJIILL.setValue(Boolean.valueOf(((C0ZYA) ((C0ZYG) aLambdaS547S0200000_22.l0)).LIZIZ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ((C905480ZXj) aLambdaS547S0200000_22.l1).f.LJIILL.setValue(Boolean.valueOf(((C0ZYB) ((C0ZYG) aLambdaS547S0200000_22.l0)).LIZIZ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C948740agf c948740agf;
        Function1<? super C948740agf, Unit> function1 = ((C947740af3) aLambdaS547S0200000_22.l0).LIZIZ;
        C947740af3 c947740af3 = (C947740af3) ((WeakReference) aLambdaS547S0200000_22.l1).get();
        if (c947740af3 != null) {
            c948740agf = c947740af3.LIZ;
        } else {
            c948740agf = null;
        }
        function1.invoke(c948740agf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        AbsMergeWidget absMergeWidget = (AbsMergeWidget) aLambdaS547S0200000_22.l1;
        VHEvent vHEvent = (VHEvent) aLambdaS547S0200000_22.l0;
        Intrinsics.checkNotNull(vHEvent);
        absMergeWidget.handleLifeEvent(vHEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        AbsMergeWidget absMergeWidget = (AbsMergeWidget) aLambdaS547S0200000_22.l1;
        VHEvent vHEvent = (VHEvent) aLambdaS547S0200000_22.l0;
        Intrinsics.checkNotNull(vHEvent);
        absMergeWidget.handleLifeEvent(vHEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ((Ref.BooleanRef) aLambdaS547S0200000_22.l0).element = true;
        T t2 = ((Ref.ObjectRef) aLambdaS547S0200000_22.l1).element;
        Intrinsics.checkNotNull(t2);
        ((C947290aeK) t2).LJI.LIZIZ("礼物激励成功");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        if (((C947300aeL) aLambdaS547S0200000_22.l1).LIZ.invoke() != null) {
            ((Function0) aLambdaS547S0200000_22.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ((C948840agp) aLambdaS547S0200000_22.l0).LJ.invoke(((C948820agn) aLambdaS547S0200000_22.l1).LJ.invoke());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ((Function1) aLambdaS547S0200000_22.l0).invoke(null);
        ((RxElementImpl) aLambdaS547S0200000_22.l1).LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C146D c146d = (C146D) aLambdaS547S0200000_22.l0;
        BaseAdFeedComponent baseAdFeedComponent = (BaseAdFeedComponent) aLambdaS547S0200000_22.l1;
        return new ComponentShowManager(c146d, baseAdFeedComponent, baseAdFeedComponent.LJJL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        XrtcProxyServiceImpl.LJJIJ().LJI((Activity) aLambdaS547S0200000_22.l0, (Uri) aLambdaS547S0200000_22.l1, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        XrtcProxyServiceImpl.LJJIJ().LJI((Activity) aLambdaS547S0200000_22.l0, (Uri) aLambdaS547S0200000_22.l1, true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0aK2] */
    public static /* bridge */ /* synthetic */ Object invoke$168(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        Context context = (Context) aLambdaS547S0200000_22.l0;
        final NearbyUgcDetailNumIndicatorView nearbyUgcDetailNumIndicatorView = (NearbyUgcDetailNumIndicatorView) aLambdaS547S0200000_22.l1;
        return new NearbyUgcDetailNumIndicatorLayoutManager(context, new AbstractC934800aKB() { // from class: X.0aK2
            public float LIZ;

            @Override // X.AbstractC934800aKB
            public final void LIZ(View view, NearbyUgcDetailNumIndicatorRecyclerView nearbyUgcDetailNumIndicatorRecyclerView) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                int position;
                if (nearbyUgcDetailNumIndicatorRecyclerView == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gax)) == null) {
                    return;
                }
                RecyclerView.LayoutManager layoutManager = nearbyUgcDetailNumIndicatorRecyclerView.getLayoutManager();
                if (layoutManager != null) {
                    position = layoutManager.getPosition(view);
                } else {
                    position = -1;
                }
                NearbyUgcDetailNumIndicatorView nearbyUgcDetailNumIndicatorView2 = nearbyUgcDetailNumIndicatorView;
                if (position == nearbyUgcDetailNumIndicatorView2.g) {
                    nearbyUgcDetailNumIndicatorView2.setScaleX(1.0f);
                    nearbyUgcDetailNumIndicatorView.setScaleY(1.0f);
                    return;
                }
                float fAbs = Math.abs(0.5f - ((view.getY() / nearbyUgcDetailNumIndicatorRecyclerView.getHeight()) + ((view.getHeight() / 2.0f) / nearbyUgcDetailNumIndicatorRecyclerView.getHeight())));
                this.LIZ = fAbs;
                this.LIZ = Math.min(fAbs, 0.65f);
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                float f = this.LIZ;
                float f2 = nearbyUgcDetailNumIndicatorView2.d;
                if (f < f2) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    return;
                }
                float fMax = Math.max((f - 0.65f) / (f2 - 0.65f), 0.0f);
                int i = nearbyUgcDetailNumIndicatorView2.e;
                layoutParams.width = i;
                layoutParams.height = i;
                if (Float.isInfinite(fMax) || Float.isNaN(fMax)) {
                    return;
                }
                view.setScaleX(fMax);
                view.setScaleY(fMax);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ((ViewGroup) aLambdaS547S0200000_22.l0).setPadding(0, 0, 0, ((Ref.IntRef) aLambdaS547S0200000_22.l1).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ((ViewGroup) aLambdaS547S0200000_22.l0).setPadding(0, 0, 0, ((Ref.IntRef) aLambdaS547S0200000_22.l1).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        FormatLivePlayerViewHolder formatLivePlayerViewHolder = (FormatLivePlayerViewHolder) aLambdaS547S0200000_22.l1;
        int i = ((C928410a9s) aLambdaS547S0200000_22.l0).LIZIZ;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        AnimationImageView animationImageView = formatLivePlayerViewHolder.j;
        Intrinsics.checkNotNullExpressionValue(animationImageView, "access$getFollowBtn$p(...)");
        formatLivePlayerViewHolder.LJ(z, animationImageView);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C948740agf c948740agf;
        Function1<? super C948740agf, Unit> function1 = ((C947730af2) aLambdaS547S0200000_22.l0).LIZIZ;
        C947730af2 c947730af2 = (C947730af2) ((WeakReference) aLambdaS547S0200000_22.l1).get();
        if (c947730af2 != null) {
            c948740agf = c947730af2.LIZ;
        } else {
            c948740agf = null;
        }
        function1.invoke(c948740agf);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0aJv] */
    public static /* bridge */ /* synthetic */ Object invoke$182(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        Context context = (Context) aLambdaS547S0200000_22.l0;
        final HotSpotVideoNumIndicatorView hotSpotVideoNumIndicatorView = (HotSpotVideoNumIndicatorView) aLambdaS547S0200000_22.l1;
        return new HotSpotVideoNumIndicatorLayoutManager(context, new AbstractC934650aJw() { // from class: X.0aJv
            public float LIZ;

            @Override // X.AbstractC934650aJw
            public final void LIZ(View view, HotSpotVideoNumIndicatorRecyclerView hotSpotVideoNumIndicatorRecyclerView) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                int position;
                if (hotSpotVideoNumIndicatorRecyclerView == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gax)) == null) {
                    return;
                }
                RecyclerView.LayoutManager layoutManager = hotSpotVideoNumIndicatorRecyclerView.getLayoutManager();
                if (layoutManager != null) {
                    position = layoutManager.getPosition(view);
                } else {
                    position = -1;
                }
                HotSpotVideoNumIndicatorView hotSpotVideoNumIndicatorView2 = hotSpotVideoNumIndicatorView;
                if (position == hotSpotVideoNumIndicatorView2.g) {
                    hotSpotVideoNumIndicatorView2.setScaleX(1.0f);
                    hotSpotVideoNumIndicatorView.setScaleY(1.0f);
                    return;
                }
                float fAbs = Math.abs(0.5f - ((view.getY() / hotSpotVideoNumIndicatorRecyclerView.getHeight()) + ((view.getHeight() / 2.0f) / hotSpotVideoNumIndicatorRecyclerView.getHeight())));
                this.LIZ = fAbs;
                this.LIZ = Math.min(fAbs, 0.65f);
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                float f = this.LIZ;
                float f2 = hotSpotVideoNumIndicatorView2.d;
                if (f < f2) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    return;
                }
                float fMax = Math.max((f - 0.65f) / (f2 - 0.65f), 0.0f);
                int i = hotSpotVideoNumIndicatorView2.e;
                layoutParams.width = i;
                layoutParams.height = i;
                if (Float.isInfinite(fMax) || Float.isNaN(fMax)) {
                    return;
                }
                view.setScaleX(fMax);
                view.setScaleY(fMax);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ((ViewGroup) aLambdaS547S0200000_22.l0).setPadding(0, 0, 0, ((Ref.IntRef) aLambdaS547S0200000_22.l1).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ((ViewGroup) aLambdaS547S0200000_22.l0).setPadding(0, 0, 0, ((Ref.IntRef) aLambdaS547S0200000_22.l1).element);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0aRo] */
    public static /* bridge */ /* synthetic */ Object invoke$196(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        Context context = (Context) aLambdaS547S0200000_22.l0;
        final TeenHotSpotVideoNumIndicatorView teenHotSpotVideoNumIndicatorView = (TeenHotSpotVideoNumIndicatorView) aLambdaS547S0200000_22.l1;
        return new TeenHotSpotVideoNumIndicatorLayoutManager(context, new AbstractC939620aRx() { // from class: X.0aRo
            public float LIZ;

            @Override // X.AbstractC939620aRx
            public final void LIZ(View view, TeenHotSpotVideoNumIndicatorRecyclerView teenHotSpotVideoNumIndicatorRecyclerView) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                int position;
                if (teenHotSpotVideoNumIndicatorRecyclerView == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gax)) == null) {
                    return;
                }
                RecyclerView.LayoutManager layoutManager = teenHotSpotVideoNumIndicatorRecyclerView.getLayoutManager();
                if (layoutManager != null) {
                    position = layoutManager.getPosition(view);
                } else {
                    position = -1;
                }
                TeenHotSpotVideoNumIndicatorView teenHotSpotVideoNumIndicatorView2 = teenHotSpotVideoNumIndicatorView;
                if (position == teenHotSpotVideoNumIndicatorView2.g) {
                    teenHotSpotVideoNumIndicatorView2.setScaleX(1.0f);
                    teenHotSpotVideoNumIndicatorView.setScaleY(1.0f);
                    return;
                }
                float fAbs = Math.abs(0.5f - ((view.getY() / teenHotSpotVideoNumIndicatorRecyclerView.getHeight()) + ((view.getHeight() / 2.0f) / teenHotSpotVideoNumIndicatorRecyclerView.getHeight())));
                this.LIZ = fAbs;
                this.LIZ = Math.min(fAbs, 0.65f);
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                float f = this.LIZ;
                float f2 = teenHotSpotVideoNumIndicatorView2.d;
                if (f < f2) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    return;
                }
                float fMax = Math.max((f - 0.65f) / (f2 - 0.65f), 0.0f);
                int i = teenHotSpotVideoNumIndicatorView2.e;
                layoutParams.width = i;
                layoutParams.height = i;
                if (Float.isInfinite(fMax) || Float.isNaN(fMax)) {
                    return;
                }
                view.setScaleX(fMax);
                view.setScaleY(fMax);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        if (((Boolean) ((Function0) aLambdaS547S0200000_22.l1).invoke()).booleanValue()) {
            return (InterfaceC949680aiB) aLambdaS547S0200000_22.l0;
        }
        C947930afM c947930afM = new C947930afM();
        c947930afM.LJI();
        return c947930afM;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        boolean z;
        if (((Function0) aLambdaS547S0200000_22.l0).invoke() == null && ((Function0) aLambdaS547S0200000_22.l1).invoke() == null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        int iIntValue = ((Number) ((Function0) aLambdaS547S0200000_22.l0).invoke()).intValue();
        InterfaceC948630agU interfaceC948630agU = (InterfaceC948630agU) ((Ref.ObjectRef) aLambdaS547S0200000_22.l1).element;
        if (interfaceC948630agU != null) {
            interfaceC948630agU.LIZIZ(iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        boolean z;
        if (((Function0) aLambdaS547S0200000_22.l0).invoke() == null && ((Function0) aLambdaS547S0200000_22.l1).invoke() == null) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        InterfaceC956240asl interfaceC956240asl;
        if (((SingleDSLViewHolder) aLambdaS547S0200000_22.l1).a != null && (interfaceC956240asl = (InterfaceC956240asl) aLambdaS547S0200000_22.l0) != null) {
            interfaceC956240asl.LIZIZ(C2323691Fqm.LIZIZ, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        Iterator<InterfaceC936330aMe> it = ((HeadsetServiceImpl) aLambdaS547S0200000_22.l1).getListenerList().iterator();
        while (it.hasNext()) {
            it.next().onChange();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ((MutableLiveData) aLambdaS547S0200000_22.l0).observeForever((Observer) ((AudioLiveService) aLambdaS547S0200000_22.l1).i.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ((MutableLiveData) aLambdaS547S0200000_22.l0).removeObserver((Observer) ((AudioLiveService) aLambdaS547S0200000_22.l1).i.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        String anchorNickName;
        String anchorNickName2;
        HTSLiveLiveDynamicDetailsForAnchorData hTSLiveLiveDynamicDetailsForAnchorData = (HTSLiveLiveDynamicDetailsForAnchorData) ((Function0) aLambdaS547S0200000_22.l0).invoke();
        if (hTSLiveLiveDynamicDetailsForAnchorData == null || (anchorNickName2 = hTSLiveLiveDynamicDetailsForAnchorData.getAnchorNickName()) == null) {
            HTSLiveLiveDynamicDetailsForAudienceData hTSLiveLiveDynamicDetailsForAudienceData = (HTSLiveLiveDynamicDetailsForAudienceData) ((Function0) aLambdaS547S0200000_22.l1).invoke();
            if (hTSLiveLiveDynamicDetailsForAudienceData == null || (anchorNickName = hTSLiveLiveDynamicDetailsForAudienceData.getAnchorNickName()) == null) {
                return "";
            }
            return anchorNickName;
        }
        return anchorNickName2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        w wVar = (w) aLambdaS547S0200000_22.l0;
        if (wVar != null && wVar.LIZ == 0) {
            ((LivePlayerClient) aLambdaS547S0200000_22.l1).getPlayerContext().f.LJJIJ.setValue(new SwitchResolutionResult(true));
        } else {
            ((LivePlayerClient) aLambdaS547S0200000_22.l1).getPlayerContext().f.LJJIJ.setValue(new SwitchResolutionResult(false));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        PlayerEventHub playerEventHub;
        C907040ZbP<Map<String, String>> c907040ZbP;
        IRoomEventHub eventHub = ((LivePlayerExceptionLogger) aLambdaS547S0200000_22.l1).LIZ().getEventHub();
        if ((eventHub instanceof PlayerEventHub) && (playerEventHub = (PlayerEventHub) eventHub) != null && (c907040ZbP = playerEventHub.LJJJZ) != null) {
            c907040ZbP.setValue((HashMap) aLambdaS547S0200000_22.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        IRenderView renderView = ((PreparingStateHandler) aLambdaS547S0200000_22.l1).LIZ.g.getRenderView();
        if (renderView != null) {
            renderView.setVideoSize(((Number) ((Pair) aLambdaS547S0200000_22.l0).getFirst()).intValue(), ((Number) ((Pair) aLambdaS547S0200000_22.l0).getSecond()).intValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        FrameLayout frameLayout = new FrameLayout((Context) aLambdaS547S0200000_22.l0);
        ((HunterLiveContainer) aLambdaS547S0200000_22.l1).addView(frameLayout, -1, -1);
        HunterLiveContainer hunterLiveContainer = (HunterLiveContainer) aLambdaS547S0200000_22.l1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(hunterLiveContainer, hunterLiveContainer.b);
        HunterLiveContainer hunterLiveContainer2 = (HunterLiveContainer) aLambdaS547S0200000_22.l1;
        hunterLiveContainer2.addView(hunterLiveContainer2.b, -1, -1);
        return new InteractFeedViewManager(9, null, frameLayout);
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        AbsPreviewDelegateViewHolder absPreviewDelegateViewHolder = (AbsPreviewDelegateViewHolder) aLambdaS547S0200000_22.l1;
        absPreviewDelegateViewHolder.LJIIZILJ.G = (Room) aLambdaS547S0200000_22.l0;
        String str = absPreviewDelegateViewHolder.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        ((AbsPreviewDelegateViewHolder) aLambdaS547S0200000_22.l1).LJI();
        sb.append("RecommendDelegate");
        sb.append(".onBind");
        absPreviewDelegateViewHolder.LJJIII(str, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS547S0200000_22 aLambdaS547S0200000_22) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delay duration = ");
        sb.append(((Ref.LongRef) aLambdaS547S0200000_22.l0).element);
        ALog.i("PullStreamDelay", StringBuilderCache.release(sb));
        ((AbsPlayerWidget) aLambdaS547S0200000_22.l1).rj();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        LiveLifeAtmosphereAnimView liveLifeAtmosphereAnimView = (LiveLifeAtmosphereAnimView) aLambdaS547S0200000_22.l1;
        if (liveLifeAtmosphereAnimView.animType == 1) {
            if (liveLifeAtmosphereAnimView.smallBellRunnable == null) {
                final AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) aLambdaS547S0200000_22.l0;
                liveLifeAtmosphereAnimView.smallBellRunnable = new Runnable() { // from class: X.0amo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        animatedDrawable2.start();
                    }
                };
            }
            ((AnimatedDrawable2) aLambdaS547S0200000_22.l0).pause();
            ((AnimatedDrawable2) aLambdaS547S0200000_22.l0).jumpToFrame(0);
            Runnable runnable = ((LiveLifeAtmosphereAnimView) aLambdaS547S0200000_22.l1).smallBellRunnable;
            if (runnable != null) {
                C952350amU.LIZJ(runnable, 2000L);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS547S0200000_22.l1, new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l0, (Function0<Boolean>) LivePhotoEditExperiments.DEFAULT)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        boolean z;
        if (((Boolean) ((Function0) aLambdaS547S0200000_22.l1).invoke()).booleanValue() && !C948920agx.LJFF(((C947290aeK) aLambdaS547S0200000_22.l0).LIZIZ.invoke(), EndLiveDynamicTag.SUBSCRIPTION.getValue())) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        boolean z;
        if (((Boolean) ((Function0) aLambdaS547S0200000_22.l0).invoke()).booleanValue() && !C948920agx.LJFF(((C947290aeK) aLambdaS547S0200000_22.l1).LIZIZ.invoke(), EndLiveDynamicTag.TAG_OPEN_PUSH.getValue())) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS547S0200000_22.l1, new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l0, (Function0<Boolean>) 506)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS547S0200000_22.l1, new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l0, (Function0<Boolean>) 507)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        boolean z;
        if (((C948740agf) aLambdaS547S0200000_22.l0).LIZJ() != null && !Intrinsics.areEqual(((C948740agf) aLambdaS547S0200000_22.l0).LIZJ(), "")) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIJ(new ALambdaS853S0100000_22((Function1) aLambdaS547S0200000_22.l1, (Function1<? super Long, Unit>) 47), z));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ(RelaxFrameworkKt.LJIIJJI(new ALambdaS835S0100000_4((Function0) aLambdaS547S0200000_22.l0, (Function0<? extends JSONObject>) 100)), new ALambdaS853S0100000_22((C947450aea) aLambdaS547S0200000_22.l1, 536)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        boolean z;
        if (!((Boolean) ((Function0) aLambdaS547S0200000_22.l1).invoke()).booleanValue() && !C947310aeM.LIZ((String) ((Function0) aLambdaS547S0200000_22.l0).invoke())) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ(RelaxFrameworkKt.LJIIJJI(new ALambdaS547S0200000_22((Function0) aLambdaS547S0200000_22.l1, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) aLambdaS547S0200000_22.l0, (Function0<HTSLiveLiveDynamicDetailsForAudienceData>) 132)), new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l0, (Function0<Boolean>) 537)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        boolean z;
        if (((Boolean) ((Function0) aLambdaS547S0200000_22.l0).invoke()).booleanValue() && !C948920agx.LJFF(((C947410aeW) aLambdaS547S0200000_22.l1).LIZIZ.invoke(), EndLiveDynamicTag.RANK.getValue())) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS547S0200000_22.l1, new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l0, (Function0<Boolean>) 544)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        if (((C947490aee) aLambdaS547S0200000_22.l0).LJII.invoke() == ShowRecommendHeight.TwoLine) {
            ((Function1) aLambdaS547S0200000_22.l1).invoke(AFLambdaS353S0000000_1.get$arr$(44));
        } else if (((C947490aee) aLambdaS547S0200000_22.l0).LJII.invoke() == ShowRecommendHeight.OneLine) {
            ((Function1) aLambdaS547S0200000_22.l1).invoke(AFLambdaS353S0000000_1.get$arr$(45));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        boolean z = true;
        if (C948920agx.LJ((ArrayList) ((Function0) aLambdaS547S0200000_22.l1).invoke()) < 1 || !((C947490aee) aLambdaS547S0200000_22.l0).LJIIJJI.invoke().booleanValue()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        boolean z = true;
        if (C948920agx.LJ((ArrayList) ((Function0) aLambdaS547S0200000_22.l1).invoke()) < 1 || ((C947490aee) aLambdaS547S0200000_22.l0).LJIIJJI.invoke().booleanValue()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        boolean z;
        if (C948920agx.LJ((ArrayList) ((Function0) aLambdaS547S0200000_22.l1).invoke()) >= 3 && ((C947490aee) aLambdaS547S0200000_22.l0).LJII.invoke().getValue() == ShowRecommendHeight.TwoLine.getValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIILLIIL((Function0) aLambdaS547S0200000_22.l0, new ALambdaS959S0100000_22((Function1) aLambdaS547S0200000_22.l1, (Function1<? super C948740agf, Unit>) 0)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        Function2<C947450aea, Function0<? extends ArrayList<InterfaceC500170Jci>>, InterfaceC500170Jci> function2 = ComponentsLiveCoverPlayerKt.LIZ;
        Function0 function0LJIIJJI = RelaxFrameworkKt.LJIIJJI(new ALambdaS833S0100000_2((Function0) aLambdaS547S0200000_22.l1, (Function0<? extends ArrayList<Room>>) 165));
        C947490aee c947490aee = (C947490aee) aLambdaS547S0200000_22.l0;
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIL(function2, new C947450aea(2, function0LJIIJJI, c947490aee.LIZJ, c947490aee.LIZLLL, c947490aee.LJ, c947490aee.LJI, c947490aee.LJFF, c947490aee.LIZIZ, c947490aee.LJIIL, c947490aee.LJIILIIL), null));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        Function2<C947450aea, Function0<? extends ArrayList<InterfaceC500170Jci>>, InterfaceC500170Jci> function2 = ComponentsLiveCoverPlayerKt.LIZ;
        Function0 function0LJIIJJI = RelaxFrameworkKt.LJIIJJI(new ALambdaS833S0100000_2((Function0) aLambdaS547S0200000_22.l1, (Function0<? extends ArrayList<Room>>) 166));
        C947490aee c947490aee = (C947490aee) aLambdaS547S0200000_22.l0;
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIL(function2, new C947450aea(3, function0LJIIJJI, c947490aee.LIZJ, c947490aee.LIZLLL, c947490aee.LJ, c947490aee.LJI, c947490aee.LJFF, c947490aee.LIZIZ, c947490aee.LJIIL, c947490aee.LJIILIIL), null));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        boolean z;
        if (((Boolean) ((Function0) aLambdaS547S0200000_22.l0).invoke()).booleanValue() && !C948920agx.LJFF(((C947300aeL) aLambdaS547S0200000_22.l1).LIZLLL.invoke(), EndLiveDynamicTag.REPLAY.getValue())) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        if (((Function0) aLambdaS547S0200000_22.l0).invoke() != null && ((WeakReference) aLambdaS547S0200000_22.l1).get() != null) {
            Object obj = ((WeakReference) aLambdaS547S0200000_22.l1).get();
            Intrinsics.checkNotNull(obj);
            C947000adr c947000adrLJ = ((C947190aeA) obj).LIZLLL.LJ();
            if (c947000adrLJ != null) {
                c947000adrLJ.LJIILIIL();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIILLIIL((Function0) aLambdaS547S0200000_22.l0, new ALambdaS959S0100000_22((Function1) aLambdaS547S0200000_22.l1, (Function1<? super C948740agf, Unit>) 1)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        boolean z;
        if (!((C947190aeA) aLambdaS547S0200000_22.l1).LIZ.getRoomInfo().LIZ() && !((Boolean) ((Function0) aLambdaS547S0200000_22.l0).invoke()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        boolean z;
        if (!((C947190aeA) aLambdaS547S0200000_22.l1).LIZ.getRoomInfo().LIZ() && !((Boolean) ((Function0) aLambdaS547S0200000_22.l0).invoke()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        boolean z;
        if (((Boolean) ((Function0) aLambdaS547S0200000_22.l1).invoke()).booleanValue() && !C948920agx.LJFF((ArrayList) ((Function0) aLambdaS547S0200000_22.l0).invoke(), EndLiveDynamicTag.REPLAY.getValue())) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        List<IRoom> rooms;
        RecommendedRooms recommendedRooms;
        if (((Boolean) ((Function0) aLambdaS547S0200000_22.l1).invoke()).booleanValue()) {
            return Boolean.FALSE;
        }
        LiveEndInfo liveEndInfo = (LiveEndInfo) ((Function0) aLambdaS547S0200000_22.l0).invoke();
        if (liveEndInfo != null && (recommendedRooms = liveEndInfo.getRecommendedRooms()) != null) {
            rooms = recommendedRooms.getRooms();
        } else {
            rooms = null;
        }
        ArrayList arrayListLIZIZ = C947310aeM.LIZIZ(rooms);
        if (arrayListLIZIZ != null && arrayListLIZIZ.size() != 0) {
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayList = (ArrayList) aLambdaS547S0200000_22.l0;
        IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
        int iLJ = C948920agx.LJ(arrayList);
        Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
        for (int i = iLJ - 1; i >= 0; i--) {
            ((Function0) arrayList.get(i)).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        RelaxFrameworkKt.LJJIJIIJI(new ALambdaS296S0300000_22((C948840agp) aLambdaS547S0200000_22.l0, (C948840agp<Object>) ((C948820agn) aLambdaS547S0200000_22.l1).LIZJ.invoke(), (ArrayList<Object>) aLambdaS547S0200000_22.l1, (C948820agn<Object>) 68));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        String anchorNickName;
        String anchorNickName2;
        HTSLiveLiveDynamicDetailsForAnchorData hTSLiveLiveDynamicDetailsForAnchorData = (HTSLiveLiveDynamicDetailsForAnchorData) ((Function0) aLambdaS547S0200000_22.l0).invoke();
        if (hTSLiveLiveDynamicDetailsForAnchorData == null || (anchorNickName2 = hTSLiveLiveDynamicDetailsForAnchorData.getAnchorNickName()) == null) {
            HTSLiveLiveDynamicDetailsForAudienceData hTSLiveLiveDynamicDetailsForAudienceData = (HTSLiveLiveDynamicDetailsForAudienceData) ((Function0) aLambdaS547S0200000_22.l1).invoke();
            if (hTSLiveLiveDynamicDetailsForAudienceData == null || (anchorNickName = hTSLiveLiveDynamicDetailsForAudienceData.getAnchorNickName()) == null) {
                return "";
            }
            return anchorNickName;
        }
        return anchorNickName2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C949050ahA c949050ahA = new C949050ahA();
        IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
        int iLJ = C948920agx.LJ((ArrayList) aLambdaS547S0200000_22.l0);
        Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
        Function2 function2 = (Function2) aLambdaS547S0200000_22.l1;
        ArrayList arrayList = (ArrayList) aLambdaS547S0200000_22.l0;
        for (int i = 0; i < iLJ; i++) {
            c949050ahA.LJ((InterfaceC500170Jci) function2.invoke(arrayList.get(i), Integer.valueOf(i)));
        }
        return c949050ahA;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        int iIntValue = ((Number) ((Function0) aLambdaS547S0200000_22.l1).invoke()).intValue();
        ArrayList arrayList = (ArrayList) ((Function0) aLambdaS547S0200000_22.l0).invoke();
        if (iIntValue >= 0) {
            IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
            int iLJ = C948920agx.LJ(arrayList);
            Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
            if (iIntValue < iLJ) {
                Object obj = arrayList.get(iIntValue);
                Intrinsics.checkNotNullExpressionValue(obj, "itemOffsets[Int32.toInt(i)]");
                return (Integer) obj;
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$162(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ((Function0) aLambdaS547S0200000_22.l1).invoke();
        ArrayList arrayList = (ArrayList) ((Ref.ObjectRef) aLambdaS547S0200000_22.l0).element;
        int i = 0;
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(new Integer[0]);
        int iIntValue = 0;
        while (true) {
            IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
            int iLJ = C948920agx.LJ(arrayList);
            Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
            if (i < iLJ) {
                C948920agx.LJIIJ(Integer.valueOf(iIntValue), arrayListLJIIJJI);
                Object obj = arrayList.get(i);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                iIntValue += ((Integer) obj).intValue();
                i++;
            } else {
                return arrayListLJIIJJI;
            }
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        HTSLiveLiveDynamicDetailsForAudienceData hTSLiveLiveDynamicDetailsForAudienceData;
        ArrayList<C948740agf> announcementData;
        ArrayList<C948740agf> announcementData2;
        HTSLiveLiveDynamicDetailsForAnchorData hTSLiveLiveDynamicDetailsForAnchorData = (HTSLiveLiveDynamicDetailsForAnchorData) ((Function0) aLambdaS547S0200000_22.l0).invoke();
        boolean z = false;
        if ((hTSLiveLiveDynamicDetailsForAnchorData != null && (announcementData2 = hTSLiveLiveDynamicDetailsForAnchorData.getAnnouncementData()) != null && announcementData2.size() > 0) || ((hTSLiveLiveDynamicDetailsForAudienceData = (HTSLiveLiveDynamicDetailsForAudienceData) ((Function0) aLambdaS547S0200000_22.l1).invoke()) != null && (announcementData = hTSLiveLiveDynamicDetailsForAudienceData.getAnnouncementData()) != null && announcementData.size() > 0)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        BottomBarInfo bottomBarInfo = (BottomBarInfo) aLambdaS547S0200000_22.l0;
        Aweme aweme = ((VideoItemParams) aLambdaS547S0200000_22.l1).getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        BottomBarShowStrategy bottomBarShowStrategy = bottomBarInfo.showStrategy;
        boolean z = true;
        if (bottomBarShowStrategy != null) {
            boolean zLJJJJJL = C16EO.LJJJJJL(aweme);
            int i = bottomBarShowStrategy.displayIdentityStatus;
            if (i != 1) {
                if (i == 2 && zLJJJJJL) {
                    z = false;
                }
            } else {
                z = zLJJJJJL;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        com.ss.android.ugc.aweme.live.view.LiveLifeAtmosphereAnimView liveLifeAtmosphereAnimView = (com.ss.android.ugc.aweme.live.view.LiveLifeAtmosphereAnimView) aLambdaS547S0200000_22.l1;
        if (liveLifeAtmosphereAnimView.animType == 1) {
            if (liveLifeAtmosphereAnimView.smallBellRunnable == null) {
                final AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) aLambdaS547S0200000_22.l0;
                liveLifeAtmosphereAnimView.smallBellRunnable = new Runnable() { // from class: X.0amy
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        animatedDrawable2.start();
                    }
                };
            }
            ((AnimatedDrawable2) aLambdaS547S0200000_22.l0).pause();
            ((AnimatedDrawable2) aLambdaS547S0200000_22.l0).jumpToFrame(0);
            Runnable runnable = ((com.ss.android.ugc.aweme.live.view.LiveLifeAtmosphereAnimView) aLambdaS547S0200000_22.l1).smallBellRunnable;
            if (runnable != null) {
                ThreadUtils.LIZJ(2000L, runnable);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C947910afK c947910afK = (C947910afK) aLambdaS547S0200000_22.l1;
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ(c947910afK.LIZ, new ALambdaS547S0200000_22(c947910afK, (C947910afK) aLambdaS547S0200000_22.l0, (Function0<String>) 189)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ(((C947640aet) aLambdaS547S0200000_22.l0).LIZ, new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l1, (Function0<Boolean>) CameraPositionConfigMaxFrameSize.DEFAULT)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS547S0200000_22.l1, new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l0, (Function0<Boolean>) 81)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS547S0200000_22.l0, new ALambdaS853S0100000_22((Function1) aLambdaS547S0200000_22.l1, (Function1<? super Long, Unit>) 88)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C949360ahf c949360ahf = new C949360ahf("live_dynamic_fans_video_refresh", System.currentTimeMillis());
        final Function0 function0 = (Function0) aLambdaS547S0200000_22.l0;
        final Function2 function2 = (Function2) aLambdaS547S0200000_22.l1;
        RelaxFrameworkKt.LJJI(new ALambdaS853S0100000_22(C949370ahg.LIZ(c949360ahf, new Function2<String, Map<String, Object>, Unit>() { // from class: com.bytedance.android.dynamic.ComponentsFansFansKt$LiveDynamicFans$1$3$videoRefreshSubscriber$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, Object> map) {
                String eventName = str;
                Map<String, Object> params = map;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                String strInvoke = function0.invoke();
                if (strInvoke != null) {
                    function2.invoke(Boolean.TRUE, strInvoke);
                }
                return Unit.INSTANCE;
            }
        }), 100));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS547S0200000_22.l1, new ALambdaS853S0100000_22((C948820agn) aLambdaS547S0200000_22.l0, (C948820agn<Integer>) 101)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayList = (ArrayList) ((Function0) aLambdaS547S0200000_22.l0).invoke();
        ArrayList arrayListLJIIL = C948920agx.LJIIL(arrayList, 0, arrayList.size());
        if (!((Boolean) ((Function0) aLambdaS547S0200000_22.l1).invoke()).booleanValue()) {
            C948400ag7 c948400ag7 = new C948400ag7(null, null, null, null, null, null, null, null, null);
            Intrinsics.checkNotNullParameter(arrayListLJIIL, "<this>");
            arrayListLJIIL.add(c948400ag7);
        }
        return arrayListLJIIL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ(RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l0, (Function0<Boolean>) 12)), new ALambdaS853S0100000_22((Function1) aLambdaS547S0200000_22.l1, (Function1<? super Long, Unit>) 13)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ(new ALambdaS853S0100000_22((C948120aff) aLambdaS547S0200000_22.l1, 135), new ALambdaS547S0200000_22((Function1) aLambdaS547S0200000_22.l0, (Function1<? super TapEvent, Unit>) aLambdaS547S0200000_22.l1, (C948120aff) 42)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS547S0200000_22.l0, new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l1, (Function0<Boolean>) 145)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        boolean z;
        if (((Number) ((Function0) aLambdaS547S0200000_22.l0).invoke()).intValue() == 0 && ((C948490agG) aLambdaS547S0200000_22.l1).LIZ.invoke().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        boolean z;
        if (((Number) ((Function0) aLambdaS547S0200000_22.l0).invoke()).intValue() == 0 && !((C948490agG) aLambdaS547S0200000_22.l1).LIZ.invoke().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        boolean z = true;
        if (((Number) ((Function0) aLambdaS547S0200000_22.l0).invoke()).intValue() != C948920agx.LJ(((C948490agG) aLambdaS547S0200000_22.l1).LIZJ.invoke()) - 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ(new ALambdaS547S0200000_22((Function0) aLambdaS547S0200000_22.l0, (Function0<Integer>) aLambdaS547S0200000_22.l1, (C948490agG) 50), AFLambdaS320S0000000_22.get$arr$(83)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.AlignItems, AlignItems.Center.getValue());
        c949120ahHInvoke.LJIILIIL((Function1) aLambdaS547S0200000_22.l0);
        c949120ahHInvoke.LJIIIZ(new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l1, (Function0<Boolean>) 177));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949120ahHInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS547S0200000_22.l1, new ALambdaS853S0100000_22((Function1) aLambdaS547S0200000_22.l0, (Function1<? super Long, Unit>) 185)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS547S0200000_22.l1, new ALambdaS853S0100000_22((Function1) aLambdaS547S0200000_22.l0, (Function1<? super Long, Unit>) 188)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIL(RelaxFrameworkKt.LJII, new C949210ahQ(null), new ALambdaS547S0200000_22((Function0) aLambdaS547S0200000_22.l0, (Function0<Boolean>) aLambdaS547S0200000_22.l1, (C949190ahO) 57)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        if (((Boolean) ((Function0) aLambdaS547S0200000_22.l0).invoke()).booleanValue()) {
            return "观看直播";
        }
        if (((Boolean) ((Function0) aLambdaS547S0200000_22.l1).invoke()).booleanValue()) {
            return "立即购票";
        }
        return "已购票";
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS547S0200000_22.l1, new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l0, (Function0<Boolean>) 213)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ(RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22((C948440agB) aLambdaS547S0200000_22.l0, 236)), new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l1, (Function0<Boolean>) 237)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ(RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22((C948440agB) aLambdaS547S0200000_22.l0, 238)), new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l1, (Function0<Boolean>) 239)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ(RelaxFrameworkKt.LJIIJJI(new ALambdaS547S0200000_22((C948440agB) aLambdaS547S0200000_22.l1, (C948440agB) aLambdaS547S0200000_22.l0, (Function0<String>) 72)), AFLambdaS320S0000000_22.get$arr$(120)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        if (((Boolean) ((Function0) aLambdaS547S0200000_22.l1).invoke()).booleanValue()) {
            return (InterfaceC949680aiB) aLambdaS547S0200000_22.l0;
        }
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIJJ(RelaxFrameworkKt.LJJIII(4));
        return c947920afL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        RelaxFrameworkKt.LJJI(new ALambdaS853S0100000_22(C949370ahg.LIZ(new C949360ahf("live_dynamic_fans_refresh", System.currentTimeMillis()), new ALambdaS595S0200000_19((Function1) aLambdaS547S0200000_22.l1, (Function1<? super Function1<? super C781050Udg, C781050Udg>, Unit>) aLambdaS547S0200000_22.l0, (Function2<? super LiveDynamicPageFetchType, ? super Function0<Unit>, Unit>) 0)), 252));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        HTSLiveLiveDynamicDetailsForAudienceData hTSLiveLiveDynamicDetailsForAudienceData;
        ArrayList<C948760agh> recentReplay;
        ArrayList<C948760agh> recentReplay2;
        HTSLiveLiveDynamicDetailsForAnchorData hTSLiveLiveDynamicDetailsForAnchorData = (HTSLiveLiveDynamicDetailsForAnchorData) ((Function0) aLambdaS547S0200000_22.l0).invoke();
        boolean z = false;
        if ((hTSLiveLiveDynamicDetailsForAnchorData != null && (recentReplay2 = hTSLiveLiveDynamicDetailsForAnchorData.getRecentReplay()) != null && recentReplay2.size() > 0) || ((hTSLiveLiveDynamicDetailsForAudienceData = (HTSLiveLiveDynamicDetailsForAudienceData) ((Function0) aLambdaS547S0200000_22.l1).invoke()) != null && (recentReplay = hTSLiveLiveDynamicDetailsForAudienceData.getRecentReplay()) != null && recentReplay.size() > 0)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS547S0200000_22.l0, new ALambdaS853S0100000_22((Function1) aLambdaS547S0200000_22.l1, (Function1<? super Long, Unit>) 260)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        TabItemKey tabItemKey = (TabItemKey) ((Function0) aLambdaS547S0200000_22.l1).invoke();
        IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
        int iLIZLLL = C948920agx.LIZLLL(((C948600agR) aLambdaS547S0200000_22.l0).LIZ.invoke(), new ALambdaS906S0100000_22(tabItemKey, 39));
        Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
        return Integer.valueOf(iLIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        IImageModel anchorAvatar;
        HTSLiveLiveDynamicDetailsForAnchorData hTSLiveLiveDynamicDetailsForAnchorData = (HTSLiveLiveDynamicDetailsForAnchorData) ((Function0) aLambdaS547S0200000_22.l0).invoke();
        IImageModel anchorAvatar2 = null;
        if (hTSLiveLiveDynamicDetailsForAnchorData != null) {
            anchorAvatar = hTSLiveLiveDynamicDetailsForAnchorData.getAnchorAvatar();
        } else {
            anchorAvatar = null;
        }
        String strLIZ = C780790UdG.LIZ(anchorAvatar);
        if (strLIZ == null) {
            HTSLiveLiveDynamicDetailsForAudienceData hTSLiveLiveDynamicDetailsForAudienceData = (HTSLiveLiveDynamicDetailsForAudienceData) ((Function0) aLambdaS547S0200000_22.l1).invoke();
            if (hTSLiveLiveDynamicDetailsForAudienceData != null) {
                anchorAvatar2 = hTSLiveLiveDynamicDetailsForAudienceData.getAnchorAvatar();
            }
            String strLIZ2 = C780790UdG.LIZ(anchorAvatar2);
            if (strLIZ2 == null) {
                return "";
            }
            return strLIZ2;
        }
        return strLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        InterfaceC956410at2 interfaceC956410at2CreateDSLManager;
        IDSLManagerService iDSLManagerService = (IDSLManagerService) ServiceManager.getService(IDSLManagerService.class);
        if (iDSLManagerService == null || (interfaceC956410at2CreateDSLManager = iDSLManagerService.createDSLManager((Context) aLambdaS547S0200000_22.l0, (DataCenter) aLambdaS547S0200000_22.l1)) == null) {
            return null;
        }
        Context context = (Context) aLambdaS547S0200000_22.l0;
        DataCenter dataCenter = (DataCenter) aLambdaS547S0200000_22.l1;
        if (C956400at1.LIZ.getValue().booleanValue()) {
            interfaceC956410at2CreateDSLManager.LIZIZ(context, new LiveRoomEnvProvider(null, dataCenter), null);
            return interfaceC956410at2CreateDSLManager;
        }
        interfaceC956410at2CreateDSLManager.LIZIZ(context, null, null);
        return interfaceC956410at2CreateDSLManager;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        State.Preparing preparing;
        BlackScreenMonitor blackScreenMonitor = (BlackScreenMonitor) aLambdaS547S0200000_22.l1;
        ILivePlayerClient iLivePlayerClient = (ILivePlayerClient) aLambdaS547S0200000_22.l0;
        State currentState = null;
        if (iLivePlayerClient != null) {
            currentState = iLivePlayerClient.getCurrentState();
        }
        if ((currentState instanceof State.Preparing) && (preparing = (State.Preparing) currentState) != null && !preparing.getSurfaceReady()) {
            C902940ZNp.LIZ("6", blackScreenMonitor);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        LargeCardReplaceViewGroup largeCardReplaceViewGroup = (LargeCardReplaceViewGroup) aLambdaS547S0200000_22.l1;
        InterfaceC915280Zoh interfaceC915280Zoh = (InterfaceC915280Zoh) aLambdaS547S0200000_22.l0;
        largeCardReplaceViewGroup.d = interfaceC915280Zoh;
        interfaceC915280Zoh.stopPreview();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(((LargeCardReplaceViewGroup) aLambdaS547S0200000_22.l1).a, ((InterfaceC915280Zoh) aLambdaS547S0200000_22.l0).getView());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        SmallCardReplaceViewGroup smallCardReplaceViewGroup = (SmallCardReplaceViewGroup) aLambdaS547S0200000_22.l1;
        InterfaceC915360Zop interfaceC915360Zop = (InterfaceC915360Zop) aLambdaS547S0200000_22.l0;
        smallCardReplaceViewGroup.d = interfaceC915360Zop;
        interfaceC915360Zop.stopPreview();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(((SmallCardReplaceViewGroup) aLambdaS547S0200000_22.l1).a, ((InterfaceC915360Zop) aLambdaS547S0200000_22.l0).getView());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        CommonTraceImpl commonTraceImpl = (CommonTraceImpl) aLambdaS547S0200000_22.l1;
        HashMap<String, JSONObject> map = commonTraceImpl.LJI;
        commonTraceImpl.LJI = new HashMap<>();
        Iterator<Map.Entry<String, JSONObject>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            JSONObject value = it.next().getValue();
            Function1 function1 = (Function1) aLambdaS547S0200000_22.l0;
            if (function1 != null) {
                function1.invoke(value);
            }
            CommonTraceImpl commonTraceImpl2 = (CommonTraceImpl) aLambdaS547S0200000_22.l1;
            commonTraceImpl2.LJIIIZ.sendAppLog(commonTraceImpl2.LJIIIIZZ, value);
        }
        map.clear();
        ((CommonTraceImpl) aLambdaS547S0200000_22.l1).LJIIIIZZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C936250aMW c936250aMW = ((HotRoomCollectLogService) aLambdaS547S0200000_22.l1).currentRoomInfo;
        if (c936250aMW != null) {
            if (Intrinsics.areEqual(c936250aMW.LJII(), ((Performance) aLambdaS547S0200000_22.l0).getRoomId())) {
                HotRoomCollectLogService hotRoomCollectLogService = (HotRoomCollectLogService) aLambdaS547S0200000_22.l1;
                Performance performance = (Performance) aLambdaS547S0200000_22.l0;
                c936250aMW.LJI().add(new C936260aMX(hotRoomCollectLogService.getTime(), performance.getStallUiSeriousRate(), performance.getStallUiModerateRate(), performance.getStallUiSlightRate(), performance.getFps(), performance.getStallVideoRate()));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        Integer numValueOf;
        InterfaceC905600ZXv spmLogger = ((LivePlayerClient) aLambdaS547S0200000_22.l1).getSpmLogger();
        if (spmLogger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onBinarySeiUpdate, buffer`s remaining is ");
            ByteBuffer byteBuffer = (ByteBuffer) aLambdaS547S0200000_22.l0;
            if (byteBuffer != null) {
                numValueOf = Integer.valueOf(byteBuffer.remaining());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            spmLogger.logPlayerClient(StringBuilderCache.release(sb), null, true, "sei");
        }
        ((LivePlayerClient) aLambdaS547S0200000_22.l1).getPlayerContext().f.LJIIIIZZ.setValue((ByteBuffer) aLambdaS547S0200000_22.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        if (((C0ZPO) aLambdaS547S0200000_22.l0) != null) {
            ((GameRenderInfoHandler) aLambdaS547S0200000_22.l1).LIZIZ.LIZ();
            ((GameRenderInfoHandler) aLambdaS547S0200000_22.l1).LIZ.LJIIJJI();
        } else {
            ((GameRenderInfoHandler) aLambdaS547S0200000_22.l1).LIZ.LIZ();
        }
        GameRenderInfoHandler gameRenderInfoHandler = (GameRenderInfoHandler) aLambdaS547S0200000_22.l1;
        GameExtraPlayerController gameExtraPlayerController = gameRenderInfoHandler.LIZ;
        C0ZP7 c0zp7 = gameExtraPlayerController.LJ.LIZJ;
        gameExtraPlayerController.LJIIJ("notify main frame size", false);
        gameRenderInfoHandler.LIZ.LIZIZ.setVideoSize(TuplesKt.to(Integer.valueOf(c0zp7.LIZLLL), Integer.valueOf(c0zp7.LJ)));
        gameRenderInfoHandler.LIZ.LIZIZ.getEventHub().getVideoSizeChanged().setValue(TuplesKt.to(Integer.valueOf(c0zp7.LIZLLL), Integer.valueOf(c0zp7.LJ)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        long j;
        FollowInfo followInfo;
        User userInvoke = ((C947380aeT) aLambdaS547S0200000_22.l0).LIZJ.invoke();
        if (userInvoke != null && userInvoke.getFollowInfo() != null) {
            Ref.LongRef longRef = new Ref.LongRef();
            User userInvoke2 = ((C947380aeT) aLambdaS547S0200000_22.l0).LIZJ.invoke();
            if (userInvoke2 != null && (followInfo = userInvoke2.getFollowInfo()) != null) {
                j = followInfo.followStatus;
            } else {
                j = 0;
            }
            longRef.element = j;
            ((Function1) aLambdaS547S0200000_22.l1).invoke(new ALambdaS906S0100000_22(longRef, 295));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        Function2<C948320afz, Function0<? extends ArrayList<InterfaceC500170Jci>>, InterfaceC500170Jci> function2 = ComponentsImageViewLiveImageViewKt.LIZ;
        String str = C947760af5.LJFF;
        C947820afB c947820afB = new C947820afB();
        c947820afB.LIZLLL(0);
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIII(18));
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIII(18));
        c947920afL.LJIJ(RelaxFrameworkKt.LJJIII(6));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIL(function2, new C948320afz(str, null, C948920agx.LJIIJJI(c947820afB, c947920afL), null, new ALambdaS495S0200000_22((C947740af3) aLambdaS547S0200000_22.l0, (C947740af3) aLambdaS547S0200000_22.l1, (WeakReference<C947740af3>) 1), null, null, 986), null));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        Function2<C947630aes, Function0<? extends ArrayList<InterfaceC500170Jci>>, InterfaceC500170Jci> function2 = ComponentsButtonKt.LIZ;
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIJJ(RelaxFrameworkKt.LJJIII(8));
        C947820afB c947820afB = new C947820afB();
        c947820afB.LIZLLL(0);
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c947920afL, c947820afB);
        Function0 function0LJIIJJI = RelaxFrameworkKt.LJIIJJI(new ALambdaS850S0100000_19((Function0) aLambdaS547S0200000_22.l1, (Function0<? extends ArrayList<C0A26>>) 78));
        Function0 function0LJIIJJI2 = RelaxFrameworkKt.LJIIJJI(new ALambdaS850S0100000_19((Function0) aLambdaS547S0200000_22.l1, (Function0<? extends ArrayList<C0A26>>) 79));
        C947920afL c947920afL2 = new C947920afL();
        c947920afL2.LJIJ(RelaxFrameworkKt.LJJIII(0));
        ArrayList arrayListLJIIJJI2 = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIL(function2, new C947630aes(arrayListLJIIJJI, null, function0LJIIJJI, null, null, function0LJIIJJI2, C948920agx.LJIIJJI(c947920afL2), null, LinearGravity.Center, (Function1) aLambdaS547S0200000_22.l0), null));
        Intrinsics.checkNotNull(arrayListLJIIJJI2, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        List<IRoom> rooms;
        RecommendedRooms recommendedRooms;
        LiveEndInfo liveEndInfoInvoke = ((C947490aee) aLambdaS547S0200000_22.l0).LIZIZ.invoke();
        if (liveEndInfoInvoke != null && (recommendedRooms = liveEndInfoInvoke.getRecommendedRooms()) != null) {
            rooms = recommendedRooms.getRooms();
        } else {
            rooms = null;
        }
        ArrayList arrayListLIZIZ = C947310aeM.LIZIZ(rooms);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ArrayList();
        for (int i = 0; i < C948920agx.LJ(arrayListLIZIZ) && i < 4; i++) {
            C948920agx.LJIIJ(arrayListLIZIZ.get(i), (ArrayList) objectRef.element);
        }
        ((Function1) aLambdaS547S0200000_22.l1).invoke(new ALambdaS890S0100000_6(objectRef, (Ref.ObjectRef<ArrayList<Room>>) 663));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$147(kotlin.jvm.internal.ALambdaS547S0200000_22 r1) {
        /*
            java.lang.Object r0 = r1.l1
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            java.lang.Object r0 = r0.get()
            if (r0 != 0) goto Ld
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        Ld:
            java.lang.Object r0 = r1.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L44
            java.lang.Object r0 = r1.l1
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            java.lang.Object r0 = r0.get()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            X.0aeJ r0 = (X.C947280aeJ) r0
            kotlin.jvm.functions.Function0<? extends java.util.ArrayList<java.lang.String>> r0 = r0.LJFF
            java.lang.Object r1 = r0.invoke()
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            com.bytedance.salamander.endlive.EndLiveDynamicTag r0 = com.bytedance.salamander.endlive.EndLiveDynamicTag.RESERVATION
            java.lang.String r0 = r0.getValue()
            boolean r0 = X.C948920agx.LJFF(r1, r0)
            if (r0 != 0) goto L44
            r0 = 1
        L3f:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L44:
            r0 = 0
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS547S0200000_22.invoke$147(kotlin.jvm.internal.ALambdaS547S0200000_22):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        List<IRoom> rooms;
        RecommendedRooms recommendedRooms;
        C947190aeA c947190aeA = (C947190aeA) aLambdaS547S0200000_22.l1;
        Intrinsics.checkNotNull(c947190aeA);
        Boolean bool = (Boolean) c947190aeA.LIZIZ.getSettings().get("live_end_recommend_log_live_show_new");
        if (bool != null && bool.booleanValue()) {
            LiveEndInfo liveEndInfo = ((C947180ae9) aLambdaS547S0200000_22.l0).LJ;
            if (liveEndInfo != null && (recommendedRooms = liveEndInfo.getRecommendedRooms()) != null) {
                rooms = recommendedRooms.getRooms();
            } else {
                rooms = null;
            }
            ArrayList arrayListLIZIZ = C947310aeM.LIZIZ(rooms);
            C947180ae9 c947180ae9 = (C947180ae9) aLambdaS547S0200000_22.l0;
            for (int i = 0; i < C948920agx.LJ(arrayListLIZIZ); i++) {
                Object obj = arrayListLIZIZ.get(i);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                c947180ae9.LJI((Room) obj, i);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        for (C949100ahF c949100ahF : (Iterable) ((Ref.ObjectRef) aLambdaS547S0200000_22.l1).element) {
            T t2 = c949100ahF.LIZ;
            Intrinsics.checkNotNull(t2);
            ((C948860agr) t2).LIZ.dispose();
            T t3 = c949100ahF.LIZ;
            Intrinsics.checkNotNull(t3);
            ((C948860agr) t3).LJI.LJFF();
        }
        Map<String, ArrayList<C948860agr<T>>> map = ((C948930agy) aLambdaS547S0200000_22.l0).LIZ;
        AFLambdaS435S0000000_22 cb = AFLambdaS435S0000000_22.get$arr$(80);
        InterfaceC949960aid interfaceC949960aid = RelaxFrameworkKt.LIZ;
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(cb, "cb");
        C950360ajH.LIZIZ(map, new ALambdaS949S0100000_12(cb, (Function2<Object, Object, Unit>) 9));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ReactiveRuntime reactiveRuntime = (ReactiveRuntime) aLambdaS547S0200000_22.l0;
        reactiveRuntime.LIZLLL = true;
        reactiveRuntime.LJ = C948920agx.LJIIJJI(new C948870ags[0]);
        reactiveRuntime.LIZ = null;
        OwnerImpl ownerImpl = reactiveRuntime.LJFF;
        if (ownerImpl != null) {
            ownerImpl.dispose();
        }
        reactiveRuntime.LJFF = null;
        RelaxInstance relaxInstance = (RelaxInstance) aLambdaS547S0200000_22.l1;
        if (relaxInstance != null) {
            Intrinsics.checkNotNull(relaxInstance);
            ArrayList<Integer> modifiers = relaxInstance.getModifiersToClean();
            ModifierEngine.LIZ.getClass();
            Intrinsics.checkNotNullParameter(modifiers, "modifiers");
            Iterator<Integer> it = modifiers.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                C950360ajH.LIZ(Integer.valueOf(iIntValue), ModifierEngine.LIZJ);
            }
            RelaxInstance relaxInstance2 = (RelaxInstance) aLambdaS547S0200000_22.l1;
            Intrinsics.checkNotNull(relaxInstance2);
            relaxInstance2.destroy();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$169(kotlin.jvm.internal.ALambdaS547S0200000_22 r4) {
        /*
            java.lang.Object r1 = r4.l0
            com.ss.android.ugc.aweme.feed.model.BottomBarInfo r1 = (com.ss.android.ugc.aweme.feed.model.BottomBarInfo) r1
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r0
            java.lang.String r4 = r0.getEventType()
            java.lang.String r0 = "getEventType(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            com.ss.android.ugc.aweme.feed.model.BottomBarShowStrategy r0 = r1.showStrategy
            r3 = 1
            if (r0 == 0) goto L3a
            java.util.List<java.lang.String> r2 = r0.eventTypeBlacklist
            java.util.List<java.lang.String> r1 = r0.eventTypeWhitelist
            if (r2 == 0) goto L22
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L2c
        L22:
            if (r1 == 0) goto L3a
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L3a
            if (r2 == 0) goto L3f
        L2c:
            boolean r0 = r2.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L3f
            boolean r0 = r2.contains(r4)
            if (r0 != 0) goto L4d
        L3a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            return r0
        L3f:
            if (r1 == 0) goto L4d
            boolean r0 = r1.isEmpty()
            r3 = r3 ^ r0
            if (r3 == 0) goto L4d
            boolean r3 = r1.contains(r4)
            goto L3a
        L4d:
            r3 = 0
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS547S0200000_22.invoke$169(kotlin.jvm.internal.ALambdaS547S0200000_22):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        Room roomLIZ;
        NotInterestingLiveReasonAction notInterestingLiveReasonAction = (NotInterestingLiveReasonAction) aLambdaS547S0200000_22.l1;
        EventBusWrapper.post(new DeleteAwemeEvent(notInterestingLiveReasonAction.b, notInterestingLiveReasonAction.c, "NotInterestingLiveReasonAction. dislikeLiveRoomForAd"));
        Aweme aweme = ((NotInterestingLiveReasonAction) aLambdaS547S0200000_22.l1).b;
        if (aweme == null || (roomLIZ = AwemeUtilsKt.LIZ(aweme)) == null || roomLIZ.getLiveRoomMode() != 5) {
            ((NotInterestingLiveReasonAction) aLambdaS547S0200000_22.l1).LJI(true);
        }
        DmtToast.makePositiveToast(ViewUtils.getActivity((Context) aLambdaS547S0200000_22.l0), ((NotInterestingLiveReasonAction) aLambdaS547S0200000_22.l1).LJFF()).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        Room roomLIZ;
        NotInterestingLiveReasonAction notInterestingLiveReasonAction = (NotInterestingLiveReasonAction) aLambdaS547S0200000_22.l1;
        EventBusWrapper.post(new DeleteAwemeEvent(notInterestingLiveReasonAction.b, notInterestingLiveReasonAction.c, "NotInterestingLiveReasonAction.dislikeLiveRoom"));
        Aweme aweme = ((NotInterestingLiveReasonAction) aLambdaS547S0200000_22.l1).b;
        if (aweme == null || (roomLIZ = AwemeUtilsKt.LIZ(aweme)) == null || roomLIZ.getLiveRoomMode() != 5) {
            ((NotInterestingLiveReasonAction) aLambdaS547S0200000_22.l1).LJI(false);
        }
        DmtToast.makePositiveToast(ViewUtils.getActivity((Context) aLambdaS547S0200000_22.l0), ((NotInterestingLiveReasonAction) aLambdaS547S0200000_22.l1).LJFF()).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        int size;
        int size2;
        LiveCacheManager liveCacheManager = LiveCacheManager.INSTANCE;
        List<Aweme> listObtainAllWithSync = liveCacheManager.obtainAllWithSync((List) aLambdaS547S0200000_22.l0);
        if (listObtainAllWithSync == null && LiveCachePoolOpt.LIZ() && LiveCachePoolOpt.LIZIZ().LJIIIZ()) {
            C1EWD.LIZJ(4, "LiveCacheManager", "obtainAllWithASync(), reload pool after checking status");
            LiveCacheManager.lastAllResultCallback = null;
            liveCacheManager.obtainAllWithAsync((List) aLambdaS547S0200000_22.l0, (Function2) aLambdaS547S0200000_22.l1);
        } else {
            List list = (List) aLambdaS547S0200000_22.l0;
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            if (listObtainAllWithSync != null) {
                size2 = listObtainAllWithSync.size();
            } else {
                size2 = 0;
            }
            liveCacheManager.sendObtainEventLog(size, size2, "all_async", "all_async", 0);
            ((Function2) aLambdaS547S0200000_22.l1).invoke(listObtainAllWithSync, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        CheckLiveStatusComponentV2 checkLiveStatusComponentV2 = (CheckLiveStatusComponentV2) aLambdaS547S0200000_22.l1;
        checkLiveStatusComponentV2.getClass();
        if (((C938500aQ9) LiveTabHotUpdateOpt.LIZIZ.getValue()).LIZ() && TextUtils.equals(checkLiveStatusComponentV2.getEventType(), "homepage_tablive")) {
            String str = checkLiveStatusComponentV2.a.getFeedParamP().extra.get("feed_params_tab_label");
            if (str == null) {
                str = "";
            }
            if (TextUtils.equals(str, checkLiveStatusComponentV2.k)) {
                return new LiveTabHotUpdateHelper((InterfaceC1659530tB6) aLambdaS547S0200000_22.l0);
            }
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        final ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService != null) {
            Activity activity = (Activity) aLambdaS547S0200000_22.l0;
            final SchemaInfo schemaInfo = (SchemaInfo) aLambdaS547S0200000_22.l1;
            iLiveVideoFloatWindowService.addVideoFloatManagerListener(new IVideoFloatManager.VideoFloatManagerListener() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.BdpCustomMiniAppServiceImpl$showLiveWindowView$1$1$listener$1
                @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
                public final void onClick() {
                }

                @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
                public final void onMuteButtonClick(boolean z) {
                }

                @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
                public final void onReturnClick() {
                }

                @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
                public final void onShow() {
                }

                @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
                public final void LJI() {
                    BulletContextService bulletContextService;
                    C2226331By8 liveWindowData;
                    C2226341By9 c2226341By9 = C2226341By9.LIZ;
                    BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(schemaInfo.getAppId());
                    if (appContextByAppId != null && (bulletContextService = (BulletContextService) appContextByAppId.getService(BulletContextService.class)) != null && (liveWindowData = bulletContextService.getLiveWindowData()) != null) {
                        liveWindowData.LIZJ = liveWindowData.LIZLLL;
                    }
                    C2226341By9.LJ(c2226341By9, schemaInfo.getAppId(), null, "onViewReleased", 6);
                }

                @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
                public final void onClose(boolean z) {
                    BulletContextService bulletContextService;
                    C2226341By9 c2226341By9 = C2226341By9.LIZ;
                    String appId = schemaInfo.getAppId();
                    BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(appId);
                    if (appContextByAppId != null && (bulletContextService = (BulletContextService) appContextByAppId.getService(BulletContextService.class)) != null) {
                        bulletContextService.setLiveWindowData(null);
                    }
                    C2226341By9.LJ(c2226341By9, appId, null, "onClose", 6);
                    iLiveVideoFloatWindowService.removeVideoFloatManagerListener(this);
                }

                @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
                public final void LIZIZ(int i, int i2, int i3, int i4) {
                    BulletContextService bulletContextService;
                    C2226341By9 c2226341By9 = C2226341By9.LIZ;
                    String appId = schemaInfo.getAppId();
                    C2226331By8 c2226331By8 = new C2226331By8();
                    ArrayList<Integer> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i + i3), Integer.valueOf(i2 + i4));
                    c2226331By8.LIZJ = arrayListArrayListOf;
                    c2226331By8.LIZLLL = arrayListArrayListOf;
                    BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(appId);
                    if (appContextByAppId != null && (bulletContextService = (BulletContextService) appContextByAppId.getService(BulletContextService.class)) != null) {
                        bulletContextService.setLiveWindowData(c2226331By8);
                    }
                    C2226341By9.LJ(c2226341By9, appId, null, "onShow", 6);
                }

                @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
                public final void LJJIJLIJ(int i, int i2, int i3, int i4) {
                    BulletContextService bulletContextService;
                    C2226331By8 liveWindowData;
                    BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(schemaInfo.getAppId());
                    if (appContextByAppId != null && (bulletContextService = (BulletContextService) appContextByAppId.getService(BulletContextService.class)) != null && (liveWindowData = bulletContextService.getLiveWindowData()) != null) {
                        liveWindowData.LIZLLL = CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i + i3), Integer.valueOf(i2 + i4));
                    }
                }
            });
            InnerContextEntity.InnerFloatExtra innerFloatExtra = new InnerContextEntity.InnerFloatExtra();
            innerFloatExtra.setBusinessLine(FloatWindowBusinessLine.Applet);
            innerFloatExtra.setRequestPage("MiniAppActivity");
            innerFloatExtra.setFinishOnClick(false);
            innerFloatExtra.setOnClickListener(new ALambdaS842S0100000_11(activity, 483));
            innerFloatExtra.setForceResumeWhenStop(true);
            iLiveVideoFloatWindowService.startShowFloat(activity, innerFloatExtra);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        Object objCreateFailure;
        MusicDetailTemplateViewHolder musicDetailTemplateViewHolder = (MusicDetailTemplateViewHolder) aLambdaS547S0200000_22.l1;
        Fragment fragment = (Fragment) aLambdaS547S0200000_22.l0;
        if (musicDetailTemplateViewHolder.c != null && !musicDetailTemplateViewHolder.g) {
            try {
                FragmentTransaction fragmentTransactionBeginTransaction = musicDetailTemplateViewHolder.a.LJ.getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.replace(R.id.z_c_res_0x7f0aab21, fragment);
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.tem.mus11", "trrepfr", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ToolsLogUtil.e(C0RK7.LIZIZ, musicDetailTemplateViewHolder.b, thM1869exceptionOrNullimpl);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJI(((C947910afK) aLambdaS547S0200000_22.l1).LIZIZ);
        C947970afQ.LIZ.getClass();
        c947890afI.LIZIZ(new C948470agE(3875536895L));
        c947890afI.LJIILIIL(ModifierValue_WhiteSpace.Nowrap);
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(c947890afI));
        rxTextImplInvoke.LJJIFFI((Function0) aLambdaS547S0200000_22.l0);
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(rxTextImplInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.AlignItems, AlignItems.Center.getValue());
        C947820afB c947820afB = new C947820afB();
        c947820afB.LIZLLL(0);
        c949120ahHInvoke.LJIJI(C948920agx.LJIIJJI(c947820afB));
        c949120ahHInvoke.LJIIIZ(new ALambdaS547S0200000_22((C947910afK) aLambdaS547S0200000_22.l1, (C947910afK) aLambdaS547S0200000_22.l0, (Function0<String>) 188));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949120ahHInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        Function2<C948320afz, Function0<? extends ArrayList<InterfaceC500170Jci>>, InterfaceC500170Jci> function2 = ComponentsImageViewLiveImageViewKt.LIZ;
        String str = C947760af5.LJFF;
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIII(18));
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIII(18));
        c947920afL.LJIJ(RelaxFrameworkKt.LJJIII(6));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIL(function2, new C948320afz(str, null, C948920agx.LJIIJJI(c947920afL), new ALambdaS495S0200000_22((C947730af2) aLambdaS547S0200000_22.l0, (C947730af2) aLambdaS547S0200000_22.l1, (WeakReference<C947730af2>) 2), null, null, null, 1002), null));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJI(((C947900afJ) aLambdaS547S0200000_22.l1).LIZ);
        c947890afI.LJIIIIZZ(ModifierValue_FontWeight.Normal);
        C947970afQ.LIZ.getClass();
        c947890afI.LIZIZ(new C948470agE(3875536895L));
        c947890afI.LJIIL(ModifierValue_TextOverflow.Ellipsis);
        c947890afI.LJIILIIL(ModifierValue_WhiteSpace.Nowrap);
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJ(ModifierValue_Overflow.Hidden);
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(c947890afI, c947920afL));
        rxTextImplInvoke.LJJIFFI((Function0) aLambdaS547S0200000_22.l0);
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(rxTextImplInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJI(((C948130afg) aLambdaS547S0200000_22.l0).LIZ);
        c947890afI.LJIIIIZZ(ModifierValue_FontWeight.Normal);
        C947970afQ.LIZ.getClass();
        c947890afI.LIZIZ(new C948470agE(3875536895L));
        c947890afI.LJIILIIL(ModifierValue_WhiteSpace.Nowrap);
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(c947890afI));
        rxTextImplInvoke.LJJIFFI((Function0) aLambdaS547S0200000_22.l1);
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(rxTextImplInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        Integer numValueOf;
        LiveTabCommonRecyclerView liveTabCommonRecyclerView;
        List<C0APH> list = ((LiveMultiTabComponent) aLambdaS547S0200000_22.l1).i;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<C0APH> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(it.next().LIZ));
        }
        HashSet hashSet = CollectionsKt___CollectionsKt.toHashSet(arrayList);
        C0APH c0aph = ((C933160aHX) aLambdaS547S0200000_22.l0).LJFF;
        if (c0aph != null) {
            numValueOf = Integer.valueOf(c0aph.LIZ);
        } else {
            numValueOf = null;
        }
        if (!CollectionsKt___CollectionsKt.contains(hashSet, numValueOf)) {
            C933440aHz c933440aHzLIZJ = ((LiveMultiTabComponent) aLambdaS547S0200000_22.l1).LIZJ();
            if (c933440aHzLIZJ != null) {
                c933440aHzLIZJ.cl1((C0APH) ((ArrayList) ((LiveMultiTabComponent) aLambdaS547S0200000_22.l1).i).get(0), true);
            }
            LiveChannelMultiTabView liveChannelMultiTabView = ((LiveMultiTabComponent) aLambdaS547S0200000_22.l1).h;
            if (liveChannelMultiTabView != null && (liveTabCommonRecyclerView = liveChannelMultiTabView.b) != null) {
                liveTabCommonRecyclerView.scrollToPosition(0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        String enterMethod;
        String str;
        Integer numLJIIIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS547S0200000_22.l0;
        if (interfaceC948580agP == null || (enterMethod = interfaceC948580agP.getEnterMethod()) == null) {
            enterMethod = "announce_card";
        }
        linkedHashMap.put("enter_method", enterMethod);
        String strLJFF = ((C947730af2) aLambdaS547S0200000_22.l1).LIZ.LJFF();
        if (strLJFF == null) {
            strLJFF = "";
        }
        linkedHashMap.put("appointment_id", strLJFF);
        if (((C947730af2) aLambdaS547S0200000_22.l1).LIZ.LJIIIZ() != null && ((numLJIIIZ = ((C947730af2) aLambdaS547S0200000_22.l1).LIZ.LJIIIZ()) == null || numLJIIIZ.intValue() != 0)) {
            str = "single";
        } else {
            str = "multiple";
        }
        linkedHashMap.put("announce_type", str);
        String str2 = "0";
        linkedHashMap.put("is_anchor", "0");
        Boolean boolLJIILLIIL = ((C947730af2) aLambdaS547S0200000_22.l1).LIZ.LJIILLIIL();
        if (boolLJIILLIIL == null || !boolLJIILLIIL.booleanValue()) {
            str2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_able_click", str2);
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS547S0200000_22.l0, new ALambdaS853S0100000_22((Function1) aLambdaS547S0200000_22.l1, (Function1<? super Long, Unit>) 76)), RelaxFrameworkKt.LJIIZILJ(RelaxFrameworkKt.LJIIJJI(new ALambdaS835S0100000_4((Function0) aLambdaS547S0200000_22.l0, (Function0<? extends JSONObject>) 6)), new ALambdaS853S0100000_22((Function1) aLambdaS547S0200000_22.l1, (Function1<? super Long, Unit>) 77)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947820afB c947820afB = new C947820afB();
        c947820afB.LIZJ(1);
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(14));
        c947890afI.LIZIZ(new C948470agE(4279638051L));
        c947890afI.LJIIIIZZ(ModifierValue_FontWeight.k500);
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(c947820afB, c947890afI));
        rxTextImplInvoke.LJIIIZ(AFLambdaS320S0000000_22.get$arr$(26));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(rxTextImplInvoke, RelaxFrameworkKt.LJIIL(RelaxFrameworkKt.LJII, new C949210ahQ(null), new ALambdaS547S0200000_22((Function0) aLambdaS547S0200000_22.l0, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) aLambdaS547S0200000_22.l1, (Function1<? super Long, Unit>) 22)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        long jLongValue;
        Long lLIZJ = ((C948380ag5) aLambdaS547S0200000_22.l1).LIZ.invoke().LIZJ();
        if (lLIZJ != null) {
            jLongValue = lLIZJ.longValue();
        } else {
            jLongValue = 0;
        }
        Function1 function1 = (Function1) aLambdaS547S0200000_22.l0;
        Intrinsics.checkNotNull(Long.valueOf(jLongValue), "null cannot be cast to non-null type kotlin.Long");
        String str = (String) function1.invoke(Long.valueOf(jLongValue));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("评论");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        long jLongValue;
        Long lLIZLLL = ((C948380ag5) aLambdaS547S0200000_22.l1).LIZ.invoke().LIZLLL();
        if (lLIZLLL != null) {
            jLongValue = lLIZLLL.longValue();
        } else {
            jLongValue = 0;
        }
        Function1 function1 = (Function1) aLambdaS547S0200000_22.l0;
        Intrinsics.checkNotNull(Long.valueOf(jLongValue), "null cannot be cast to non-null type kotlin.Long");
        String str = (String) function1.invoke(Long.valueOf(jLongValue));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("点赞");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C947890afI c947890afI;
        C948470agE c948470agE;
        if (((C947810afA) aLambdaS547S0200000_22.l1).LIZ() != null && Intrinsics.areEqual(((C947810afA) aLambdaS547S0200000_22.l1).LIZ(), ((Function0) aLambdaS547S0200000_22.l0).invoke())) {
            c947890afI = new C947890afI();
            c948470agE = new C948470agE(4279638051L);
        } else {
            c947890afI = new C947890afI();
            c948470agE = new C948470agE(2568362019L);
        }
        c947890afI.LIZIZ(c948470agE);
        return c947890afI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(12));
        c947890afI.LJIIIIZZ(ModifierValue_FontWeight.Bold);
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(c947890afI, C948980ah3.LIZ(new ALambdaS547S0200000_22((C947810afA) aLambdaS547S0200000_22.l1, (C947810afA) aLambdaS547S0200000_22.l0, (Function0<String>) 33))));
        rxTextImplInvoke.LJJIFFI(RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22((C947810afA) aLambdaS547S0200000_22.l1, 102)));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(rxTextImplInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        if (((Function0) aLambdaS547S0200000_22.l1).invoke() != null && ((Function0) aLambdaS547S0200000_22.l0).invoke() != null) {
            return C948920agx.LIZIZ((ArrayList) ((Function0) aLambdaS547S0200000_22.l1).invoke(), ((Function0) aLambdaS547S0200000_22.l0).invoke());
        }
        if (((Function0) aLambdaS547S0200000_22.l1).invoke() != null) {
            return (ArrayList) ((Function0) aLambdaS547S0200000_22.l1).invoke();
        }
        if (((Function0) aLambdaS547S0200000_22.l0).invoke() != null) {
            return (ArrayList) ((Function0) aLambdaS547S0200000_22.l0).invoke();
        }
        return C948920agx.LJIIJJI(new C948400ag7[0]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayList;
        if (((Function0) aLambdaS547S0200000_22.l1).invoke() != null && (arrayList = (ArrayList) ((Function0) aLambdaS547S0200000_22.l0).invoke()) != null) {
            Function0 function0 = (Function0) aLambdaS547S0200000_22.l1;
            for (int i = 0; i < arrayList.size(); i++) {
                Object obj = arrayList.get(i);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                C947810afA c947810afA = (C947810afA) obj;
                if (Intrinsics.areEqual(c947810afA.LIZ(), function0.invoke()) && c947810afA.LIZ() != null) {
                    String strLIZIZ = c947810afA.LIZIZ();
                    Intrinsics.checkNotNull(strLIZIZ, "null cannot be cast to non-null type kotlin.String");
                    return strLIZIZ;
                }
            }
            return "";
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        String title;
        Object[] objArr = (Object[]) ((Function2) aLambdaS547S0200000_22.l0).invoke(((C948120aff) aLambdaS547S0200000_22.l1).LIZIZ.invoke().getStartTime(), ((C948120aff) aLambdaS547S0200000_22.l1).LIZIZ.invoke().getEndTime());
        Object obj = objArr[0];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        Intrinsics.checkNotNull(objArr[1], "null cannot be cast to non-null type kotlin.String");
        if (((C948120aff) aLambdaS547S0200000_22.l1).LIZIZ.invoke().getTitle() != null) {
            title = ((C948120aff) aLambdaS547S0200000_22.l1).LIZIZ.invoke().getTitle();
            Intrinsics.checkNotNull(title);
        } else {
            title = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(' ');
        sb.append(title);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.FlexDirection, FlexDirection.Row.getValue());
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.AlignItems, FlexAlignType.Center.getValue());
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIJJ(RelaxFrameworkKt.LJJIII(4));
        c949120ahHInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL));
        c949120ahHInvoke.LJIIIZ(new ALambdaS547S0200000_22((C948120aff) aLambdaS547S0200000_22.l1, (C948120aff) aLambdaS547S0200000_22.l0, (Function1<? super TapEvent, Unit>) 44));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949120ahHInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ(new ALambdaS547S0200000_22((Function0) aLambdaS547S0200000_22.l0, (Function0<Integer>) aLambdaS547S0200000_22.l1, (C948490agG) 47), AFLambdaS320S0000000_22.get$arr$(78)), RelaxFrameworkKt.LJIIZILJ(new ALambdaS547S0200000_22((Function0) aLambdaS547S0200000_22.l0, (Function0<Integer>) aLambdaS547S0200000_22.l1, (C948490agG) 48), AFLambdaS320S0000000_22.get$arr$(79)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.AlignItems, AlignItems.Center.getValue());
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.JustifyContent, JustifyContent.Center.getValue());
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIII(16));
        c947920afL.LIZIZ(new C948470agE(4294967295L));
        c949120ahHInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL));
        c949120ahHInvoke.LJIIIZ(new ALambdaS547S0200000_22((Function1) aLambdaS547S0200000_22.l0, (Function1<? super Long, Unit>) aLambdaS547S0200000_22.l1, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) 52));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949120ahHInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.FlexDirection, FlexDirection.Column.getValue());
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.AlignItems, AlignItems.Center.getValue());
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIII(44));
        c947920afL.LJJIIZI(RelaxFrameworkKt.LJJIII(16));
        c947920afL.LIZIZ(new C948470agE(4294967295L));
        c949120ahHInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL));
        c949120ahHInvoke.LJIIIZ(new ALambdaS547S0200000_22((Function1) aLambdaS547S0200000_22.l0, (Function1<? super Long, Unit>) aLambdaS547S0200000_22.l1, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) 53));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949120ahHInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS547S0200000_22.l0, AFLambdaS320S0000000_22.get$arr$(107)), RelaxFrameworkKt.LJIIZILJ(RelaxFrameworkKt.LJIIJJI(new ALambdaS835S0100000_4((Function0) aLambdaS547S0200000_22.l0, (Function0<? extends JSONObject>) 10)), new ALambdaS853S0100000_22((C949190ahO) aLambdaS547S0200000_22.l1, 197)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.FlexDirection, FlexDirection.Column.getValue());
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIILIIL(ModifierValue_BoxSizing.BorderBox);
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        c947920afL.LJJI(RelaxFrameworkKt.LJJIII(12));
        c947920afL.LJII(RelaxFrameworkKt.LJJIII(8));
        c947920afL.LIZIZ(new C948470agE(3019898879L));
        c947920afL.LJIIL(RelaxFrameworkKt.LJJIII(1));
        c947920afL.LJI(4294967295L);
        c949120ahHInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL));
        c949120ahHInvoke.LJIIIZ(new ALambdaS547S0200000_22((Function1) aLambdaS547S0200000_22.l1, (Function1<? super Long, Unit>) aLambdaS547S0200000_22.l0, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) 5));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949120ahHInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJIIIIZZ(ModifierValue_FontWeight.k500);
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(c947890afI, C948980ah3.LIZ(new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l1, (Function0<Boolean>) 199))));
        rxTextImplInvoke.LJJIFFI((Function0) aLambdaS547S0200000_22.l0);
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(rxTextImplInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$68(kotlin.jvm.internal.ALambdaS547S0200000_22 r6) {
        /*
            java.lang.Object r0 = r6.l0
            X.0agB r0 = (X.C948440agB) r0
            java.lang.Boolean r0 = r0.LJIIJ
            r5 = 0
            if (r0 == 0) goto Lf
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L5e
        Lf:
            java.lang.Object r0 = r6.l1
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r1 = r0.invoke()
            java.lang.Long r1 = (java.lang.Long) r1
            com.bytedance.android.dynamic.VIDEO_TYPE r0 = com.bytedance.android.dynamic.VIDEO_TYPE.MOMENT
            long r3 = r0.getValue()
            if (r1 == 0) goto L29
            long r1 = r1.longValue()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 == 0) goto L5d
        L29:
            java.lang.Object r0 = r6.l1
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r1 = r0.invoke()
            java.lang.Long r1 = (java.lang.Long) r1
            com.bytedance.android.dynamic.VIDEO_TYPE r0 = com.bytedance.android.dynamic.VIDEO_TYPE.RECREATION_MOMENT
            long r3 = r0.getValue()
            if (r1 == 0) goto L43
            long r1 = r1.longValue()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 == 0) goto L5d
        L43:
            java.lang.Object r0 = r6.l1
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r1 = r0.invoke()
            java.lang.Long r1 = (java.lang.Long) r1
            com.bytedance.android.dynamic.VIDEO_TYPE r0 = com.bytedance.android.dynamic.VIDEO_TYPE.ECOM_EXPLAIN_REPLAY
            long r3 = r0.getValue()
            if (r1 == 0) goto L5e
            long r1 = r1.longValue()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L5e
        L5d:
            r5 = 1
        L5e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS547S0200000_22.invoke$68(kotlin.jvm.internal.ALambdaS547S0200000_22):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$69(kotlin.jvm.internal.ALambdaS547S0200000_22 r6) {
        /*
            java.lang.Object r0 = r6.l0
            X.0agB r0 = (X.C948440agB) r0
            java.lang.Boolean r0 = r0.LJIIJ
            r5 = 0
            if (r0 == 0) goto Lf
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L44
        Lf:
            java.lang.Object r0 = r6.l1
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r1 = r0.invoke()
            java.lang.Long r1 = (java.lang.Long) r1
            com.bytedance.android.dynamic.VIDEO_TYPE r0 = com.bytedance.android.dynamic.VIDEO_TYPE.REPLAY
            long r3 = r0.getValue()
            if (r1 == 0) goto L29
            long r1 = r1.longValue()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 == 0) goto L43
        L29:
            java.lang.Object r0 = r6.l1
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r1 = r0.invoke()
            java.lang.Long r1 = (java.lang.Long) r1
            com.bytedance.android.dynamic.VIDEO_TYPE r0 = com.bytedance.android.dynamic.VIDEO_TYPE.VS_VIDEO
            long r3 = r0.getValue()
            if (r1 == 0) goto L44
            long r1 = r1.longValue()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L44
        L43:
            r5 = 1
        L44:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS547S0200000_22.invoke$69(kotlin.jvm.internal.ALambdaS547S0200000_22):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C948900agv c948900agvInvoke = RelaxFrameworkKt.LJIIL.invoke();
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        c947920afL.LJIILLIIL(RelaxFrameworkKt.LJJIII(10));
        c948900agvInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL));
        c948900agvInvoke.LJIIIZ(new ALambdaS547S0200000_22((Function1) aLambdaS547S0200000_22.l1, (Function1<? super Long, Unit>) aLambdaS547S0200000_22.l0, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) 6));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c948900agvInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        Boolean boolInvoke;
        HTSLiveLiveDynamicDetailsForAnchorData hTSLiveLiveDynamicDetailsForAnchorData;
        Boolean hideAllHistory;
        Boolean bool = ((C948440agB) aLambdaS547S0200000_22.l1).LJIIJ;
        boolean z = false;
        if (bool != null && bool.booleanValue() && (((boolInvoke = ((C948440agB) aLambdaS547S0200000_22.l1).LJIIJJI.invoke()) != null && boolInvoke.booleanValue()) || ((hTSLiveLiveDynamicDetailsForAnchorData = (HTSLiveLiveDynamicDetailsForAnchorData) ((Function0) aLambdaS547S0200000_22.l0).invoke()) != null && (hideAllHistory = hTSLiveLiveDynamicDetailsForAnchorData.getHideAllHistory()) != null && hideAllHistory.booleanValue()))) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C948900agv c948900agvInvoke = RelaxFrameworkKt.LJIIL.invoke();
        c948900agvInvoke.LJIILJJIL(ElementAttribute.LinearOrientation, LinearOrientation.Horizontal.getValue());
        c948900agvInvoke.LJIILJJIL(ElementAttribute.LinearCrossGravity, LinearCrossGravity.Center.getValue());
        c948900agvInvoke.LJIILIIL((Function1) aLambdaS547S0200000_22.l1);
        C947820afB c947820afB = new C947820afB();
        c947820afB.LIZLLL(0);
        c948900agvInvoke.LJIJI(C948920agx.LJIIJJI(c947820afB));
        c948900agvInvoke.LJIIIZ(new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l0, (Function0<Boolean>) 16));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c948900agvInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C903530ZPw c903530ZPwContext;
        ILivePlayerClient playerClient = RoomBaseSessionExtKt.getPlayerClient(((PullStreamTask) aLambdaS547S0200000_22.l1).b);
        if (playerClient != null && (c903530ZPwContext = playerClient.context()) != null && c903530ZPwContext.LIZ() && new SettingKey<Boolean>() { // from class: X.0ZNa
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            if (new SettingKey<Boolean>() { // from class: X.0ZNZ
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue().booleanValue()) {
                ILivePlayerClient playerClient2 = RoomBaseSessionExtKt.getPlayerClient(((PullStreamTask) aLambdaS547S0200000_22.l1).b);
                if (playerClient2 != null) {
                    playerClient2.smoothSwitchResolution(((C0ZUV) aLambdaS547S0200000_22.l0).LIZ, 2, false);
                }
            } else {
                ILivePlayerClient playerClient3 = RoomBaseSessionExtKt.getPlayerClient(((PullStreamTask) aLambdaS547S0200000_22.l1).b);
                if (playerClient3 != null) {
                    playerClient3.switchResolution(((C0ZUV) aLambdaS547S0200000_22.l0).LIZ);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        ProfileSetting profileSetting;
        NewProfileUser newProfileUser = (NewProfileUser) aLambdaS547S0200000_22.l0;
        boolean z = true;
        if (newProfileUser != null && (profileSetting = newProfileUser.profileSetting) != null && ((int) profileSetting.getShowSetting()) == 1 && new SettingKey<Boolean>() { // from class: X.0art
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && !HostInfoPresenter.INSTANCE.isDouyinLite()) {
            MiddlewareLiveLogger.inst().sendLog("livesdk_personal_card_setting_entrance_show", C1952207e1.LIZ(((C955330arI) aLambdaS547S0200000_22.l1).LIZJ.c), new Object[0]);
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947890afI c947890afI = new C947890afI();
        c947890afI.LIZIZ(new C948470agE(4294967295L));
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(16));
        c947890afI.LJIIIIZZ(ModifierValue_FontWeight.k500);
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIJJLI(RelaxFrameworkKt.LJJIII(145));
        c947920afL.LJJ(ModifierValue_Overflow.Hidden);
        C947890afI c947890afI2 = new C947890afI();
        c947890afI2.LJIIL(ModifierValue_TextOverflow.Ellipsis);
        c947890afI2.LJIILIIL(ModifierValue_WhiteSpace.Nowrap);
        ArrayList<InterfaceC949680aiB> arrayListLJIIJJI = C948920agx.LJIIJJI(c947890afI, c947920afL, c947890afI2);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxModifier>");
        rxTextImplInvoke.LJIJI(arrayListLJIIJJI);
        rxTextImplInvoke.LJJIFFI((Function0) aLambdaS547S0200000_22.l1);
        ArrayList arrayListLJIIJJI2 = C948920agx.LJIIJJI(rxTextImplInvoke, RelaxFrameworkKt.LJIIL(RelaxFrameworkKt.LJII, new C949210ahQ(null), new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l0, (Function0<Boolean>) 497)));
        Intrinsics.checkNotNull(arrayListLJIIJJI2, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        Function2<C947630aes, Function0<? extends ArrayList<InterfaceC500170Jci>>, InterfaceC500170Jci> function2 = ComponentsButtonKt.LIZ;
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIJJ(RelaxFrameworkKt.LJJIII(8));
        C947920afL c947920afL2 = new C947920afL();
        c947920afL2.LJJIJL(RelaxFrameworkKt.LJJIII(89));
        c947920afL2.LJIILL(RelaxFrameworkKt.LJJIII(28));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c947920afL, c947920afL2);
        Function0 function0LJIIJJI = RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l1, (Function0<Boolean>) 501));
        ArrayList arrayListLJIIJJI2 = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l1, (Function0<Boolean>) 502)).invoke());
        Function0 function0LJIIJJI2 = RelaxFrameworkKt.LJIIJJI(new ALambdaS850S0100000_19((Function0) aLambdaS547S0200000_22.l1, (Function0<? extends ArrayList<C0A26>>) 77));
        C947920afL c947920afL3 = new C947920afL();
        c947920afL3.LJIJ(RelaxFrameworkKt.LJJIII(0));
        ArrayList arrayListLJIIJJI3 = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIL(function2, new C947630aes(arrayListLJIIJJI, null, function0LJIIJJI, arrayListLJIIJJI2, null, function0LJIIJJI2, C948920agx.LJIIJJI(c947920afL3), null, LinearGravity.Center, (Function1) aLambdaS547S0200000_22.l0), null));
        Intrinsics.checkNotNull(arrayListLJIIJJI3, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        Function2<C947630aes, Function0<? extends ArrayList<InterfaceC500170Jci>>, InterfaceC500170Jci> function2 = ComponentsButtonKt.LIZ;
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIJJ(RelaxFrameworkKt.LJJIII(8));
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIII(103));
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIII(28));
        C947820afB c947820afB = new C947820afB();
        c947820afB.LIZLLL(0);
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c947920afL, c947820afB, C948980ah3.LIZ(new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l1, (Function0<Boolean>) 503)));
        Function0 function0LJIIJJI = RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l1, (Function0<Boolean>) com.vivo.push.BuildConfig.VERSION_CODE));
        C947920afL c947920afL2 = new C947920afL();
        c947920afL2.LJIJ(RelaxFrameworkKt.LJJIII(5));
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(13));
        c947890afI.LIZIZ(new C948470agE(3875536895L));
        ArrayList arrayListLJIIJJI2 = C948920agx.LJIIJJI(c947920afL2, c947890afI, C948980ah3.LIZ(new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l1, (Function0<Boolean>) 505)));
        Function0 function0LJIIJJI2 = RelaxFrameworkKt.LJIIJJI(new ALambdaS850S0100000_19((Function0) aLambdaS547S0200000_22.l1, (Function0<? extends ArrayList<C0A26>>) 80));
        C947920afL c947920afL3 = new C947920afL();
        c947920afL3.LJIJ(RelaxFrameworkKt.LJJIII(9));
        c947920afL3.LJJIJL(RelaxFrameworkKt.LJJIII(12));
        c947920afL3.LJIILL(RelaxFrameworkKt.LJJIII(12));
        ArrayList arrayListLJIIJJI3 = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIL(function2, new C947630aes(arrayListLJIIJJI, null, function0LJIIJJI, arrayListLJIIJJI2, null, function0LJIIJJI2, C948920agx.LJIIJJI(c947920afL3), null, null, (Function1) aLambdaS547S0200000_22.l0), null));
        Intrinsics.checkNotNull(arrayListLJIIJJI3, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        Function2<C947630aes, Function0<? extends ArrayList<InterfaceC500170Jci>>, InterfaceC500170Jci> function2 = ComponentsButtonKt.LIZ;
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIJJ(RelaxFrameworkKt.LJJIII(8));
        C947920afL c947920afL2 = new C947920afL();
        c947920afL2.LJJIJL(RelaxFrameworkKt.LJJIII(89));
        c947920afL2.LJIILL(RelaxFrameworkKt.LJJIII(28));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c947920afL, c947920afL2);
        Function0 function0LJIIJJI = RelaxFrameworkKt.LJIIJJI(AFLambdaS317S0000000_19.get$arr$(146));
        ArrayList arrayListLJIIJJI2 = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIJJI(AFLambdaS320S0000000_22.get$arr$(636)).invoke());
        Function0 function0LJIIJJI2 = RelaxFrameworkKt.LJIIJJI(new ALambdaS850S0100000_19((Function0) aLambdaS547S0200000_22.l0, (Function0<? extends ArrayList<C0A26>>) 81));
        C947920afL c947920afL3 = new C947920afL();
        c947920afL3.LJIJ(RelaxFrameworkKt.LJJIII(0));
        ArrayList arrayListLJIIJJI3 = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIL(function2, new C947630aes(arrayListLJIIJJI, null, function0LJIIJJI, arrayListLJIIJJI2, null, function0LJIIJJI2, C948920agx.LJIIJJI(c947920afL3), null, LinearGravity.Center, (Function1) aLambdaS547S0200000_22.l1), null));
        Intrinsics.checkNotNull(arrayListLJIIJJI3, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        Function0<LiveEndInfo> function0;
        LiveEndInfo liveEndInfoInvoke;
        int replayStatus;
        C947300aeL c947300aeL;
        C947180ae9 c947180ae9;
        String idStr;
        Function0<LiveEndInfo> function02;
        LiveEndInfo liveEndInfoInvoke2;
        LiveEndingReplayInfo endReplayInfo;
        C947300aeL c947300aeL2 = (C947300aeL) ((Reference) ((Ref.ObjectRef) aLambdaS547S0200000_22.l0).element).get();
        if (c947300aeL2 != null && (function0 = c947300aeL2.LIZ) != null && (liveEndInfoInvoke = function0.invoke()) != null && liveEndInfoInvoke.getEndReplayInfo() != null) {
            final Ref.IntRef intRef = new Ref.IntRef();
            C947300aeL c947300aeL3 = (C947300aeL) ((Reference) ((Ref.ObjectRef) aLambdaS547S0200000_22.l0).element).get();
            if (c947300aeL3 != null && (function02 = c947300aeL3.LIZ) != null && (liveEndInfoInvoke2 = function02.invoke()) != null && (endReplayInfo = liveEndInfoInvoke2.getEndReplayInfo()) != null) {
                replayStatus = endReplayInfo.getReplayStatus();
            } else {
                replayStatus = 0;
            }
            intRef.element = replayStatus;
            ((Function1) aLambdaS547S0200000_22.l1).invoke(new Function1<Integer, Integer>() { // from class: com.bytedance.salamander.endlive.ComponentsReplayKt$Replay$1$handleReplayInfo$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
                    num.intValue();
                    return Integer.valueOf(intRef.element);
                }
            });
            if (intRef.element == REPLAY_STATUS.REPLAY_CREATED.getValue() && (c947300aeL = (C947300aeL) ((Reference) ((Ref.ObjectRef) aLambdaS547S0200000_22.l0).element).get()) != null && (c947180ae9 = c947300aeL.LIZIZ) != null) {
                InterfaceC947210aeC interfaceC947210aeCLIZJ = c947180ae9.LIZJ();
                InterfaceC947230aeE pageSource = interfaceC947210aeCLIZJ.getPageSource();
                InterfaceC947220aeD roomInfo = interfaceC947210aeCLIZJ.getRoomInfo();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("enter_method", pageSource.getEnterMethod());
                linkedHashMap.put("enter_from_merge", pageSource.getEnterFromMerge());
                linkedHashMap.put("action_type", pageSource.getActionType());
                Room room = roomInfo.getRoom();
                if (room == null || (idStr = room.getIdStr()) == null) {
                    idStr = "";
                }
                linkedHashMap.put("room_id", idStr);
                linkedHashMap.put("anchor_id", c947180ae9.LIZIZ());
                c947180ae9.LIZLLL().LJ("livesdk_finish_replay_entrance_show", linkedHashMap, C948920agx.LJIIJJI(LogClass.Room, LogClass.PageSource), null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        boolean zBooleanValue;
        String str;
        String idStr;
        EndingPageReservation reservation;
        Boolean boolIsReserved;
        if (((C947280aeJ) aLambdaS547S0200000_22.l0).LIZ.invoke() != null) {
            ((Function1) aLambdaS547S0200000_22.l1).invoke(new ALambdaS906S0100000_22((C947280aeJ) aLambdaS547S0200000_22.l0, 315));
            C947280aeJ c947280aeJ = (C947280aeJ) aLambdaS547S0200000_22.l0;
            C947180ae9 c947180ae9 = c947280aeJ.LIZIZ;
            if (c947180ae9 != null) {
                LiveEndInfo liveEndInfoInvoke = c947280aeJ.LIZ.invoke();
                if (liveEndInfoInvoke != null && (reservation = liveEndInfoInvoke.getReservation()) != null && (boolIsReserved = reservation.isReserved()) != null) {
                    zBooleanValue = boolIsReserved.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                InterfaceC947210aeC interfaceC947210aeCLIZJ = c947180ae9.LIZJ();
                InterfaceC947230aeE pageSource = interfaceC947210aeCLIZJ.getPageSource();
                InterfaceC947220aeD roomInfo = interfaceC947210aeCLIZJ.getRoomInfo();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (zBooleanValue) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                linkedHashMap.put("status", str);
                linkedHashMap.put("request_page", "live_end");
                linkedHashMap.put("subscription_source", "ad");
                linkedHashMap.put("enter_method", pageSource.getEnterMethod());
                linkedHashMap.put("enter_from_merge", pageSource.getEnterFromMerge());
                Room room = roomInfo.getRoom();
                if (room == null || (idStr = room.getIdStr()) == null) {
                    idStr = "";
                }
                linkedHashMap.put("room_id", idStr);
                linkedHashMap.put("anchor_id", c947180ae9.LIZIZ());
                c947180ae9.LIZLLL().LJ("livesdk_subscription_show", linkedHashMap, C948920agx.LJIIJJI(LogClass.Room, LogClass.PageSource), null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947820afB c947820afB = new C947820afB();
        c947820afB.LIZLLL(0);
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIII(28));
        c947920afL.LJIL(new C948470agE(1L));
        C947890afI c947890afI = new C947890afI();
        c947890afI.LIZIZ(new C948470agE(4294967295L));
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(20));
        c947890afI.LJIIIIZZ(ModifierValue_FontWeight.k500);
        ArrayList<InterfaceC949680aiB> arrayListLJIIJJI = C948920agx.LJIIJJI(c947820afB, c947920afL, c947890afI, C948980ah3.LIZ(new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l1, (Function0<Boolean>) 585)), C948980ah3.LIZ(new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l1, (Function0<Boolean>) 586)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxModifier>");
        rxTextImplInvoke.LJIJI(arrayListLJIIJJI);
        rxTextImplInvoke.LJJIFFI((Function0) aLambdaS547S0200000_22.l0);
        ArrayList arrayListLJIIJJI2 = C948920agx.LJIIJJI(rxTextImplInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI2, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        String str;
        String strLJIIIIZZ;
        IKtvRoomFeedView iKtvRoomFeedView;
        HashMap<String, Object> ktvEnterRoomExtraParam;
        VideoStateSeiData videoStateSeiData;
        IKtvRoomFeedView iKtvRoomFeedView2;
        InteractFeedViewManager interactFeedViewManager = (InteractFeedViewManager) aLambdaS547S0200000_22.l1;
        if (interactFeedViewManager != null && interactFeedViewManager.D == 3 && interactFeedViewManager != null && interactFeedViewManager.E == 9) {
            if (interactFeedViewManager != null) {
                IInteractFeedView iInteractFeedView = interactFeedViewManager.y;
                if ((iInteractFeedView instanceof IKtvRoomFeedView) && (iKtvRoomFeedView2 = (IKtvRoomFeedView) iInteractFeedView) != null) {
                    iKtvRoomFeedView2.LJIIJJI();
                }
            }
            InteractFeedViewManager interactFeedViewManager2 = (InteractFeedViewManager) aLambdaS547S0200000_22.l1;
            if (interactFeedViewManager2 != null && (videoStateSeiData = interactFeedViewManager2.e) != null) {
                C445490HSe.LIZIZ((Bundle) aLambdaS547S0200000_22.l0, "audio_ktv_video_state_sei_data", new BinderC280170Ark(videoStateSeiData));
            }
            InteractFeedViewManager interactFeedViewManager3 = (InteractFeedViewManager) aLambdaS547S0200000_22.l1;
            if (interactFeedViewManager3 != null && interactFeedViewManager3.LJIIJ() != null) {
                C445490HSe.LIZIZ((Bundle) aLambdaS547S0200000_22.l0, "audio_ktv_sei_model", new BinderC280170Ark(((InteractFeedViewManager) aLambdaS547S0200000_22.l1).LJIIJ()));
                ((InteractFeedViewManager) aLambdaS547S0200000_22.l1).LJJ();
            }
            InteractFeedViewManager interactFeedViewManager4 = (InteractFeedViewManager) aLambdaS547S0200000_22.l1;
            if (interactFeedViewManager4 != null && interactFeedViewManager4.F == 61) {
                str = "feed_real_time_live_enter_room_extra_data";
            } else {
                str = "feed_ktv_live_enter_room_extra_data";
            }
            if (interactFeedViewManager4 != null) {
                IInteractFeedView iInteractFeedView2 = interactFeedViewManager4.y;
                if ((iInteractFeedView2 instanceof IKtvRoomFeedView) && (iKtvRoomFeedView = (IKtvRoomFeedView) iInteractFeedView2) != null && (ktvEnterRoomExtraParam = iKtvRoomFeedView.getKtvEnterRoomExtraParam()) != null) {
                    C445490HSe.LIZIZ((Bundle) aLambdaS547S0200000_22.l0, str, new BinderC280170Ark(ktvEnterRoomExtraParam));
                }
            }
            Bundle bundle = (Bundle) aLambdaS547S0200000_22.l0;
            InteractFeedViewManager interactFeedViewManager5 = (InteractFeedViewManager) aLambdaS547S0200000_22.l1;
            if (interactFeedViewManager5 != null) {
                strLJIIIIZZ = interactFeedViewManager5.LJIIIIZZ();
            } else {
                strLJIIIIZZ = "";
            }
            bundle.putString("audio_ktv_current_sing_user_id", strLJIIIIZZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        InterfaceC909170Zeq interfaceC909170Zeq;
        String str;
        long j;
        String currentSingUserIdString;
        HashMap<String, Object> ktvEnterRoomExtraParam;
        VideoStateSeiData videoStateSeiDataLJII;
        InterfaceC909170Zeq interfaceC909170Zeq2 = (InterfaceC909170Zeq) aLambdaS547S0200000_22.l1;
        if (interfaceC909170Zeq2 != null && interfaceC909170Zeq2.getSeiVersion() == 3 && (interfaceC909170Zeq = (InterfaceC909170Zeq) aLambdaS547S0200000_22.l1) != null && interfaceC909170Zeq.getSubScene() == 9) {
            InterfaceC909170Zeq interfaceC909170Zeq3 = (InterfaceC909170Zeq) aLambdaS547S0200000_22.l1;
            if (interfaceC909170Zeq3 != null) {
                interfaceC909170Zeq3.LJIIJJI();
            }
            InterfaceC909170Zeq interfaceC909170Zeq4 = (InterfaceC909170Zeq) aLambdaS547S0200000_22.l1;
            if (interfaceC909170Zeq4 != null && (videoStateSeiDataLJII = interfaceC909170Zeq4.LJII()) != null) {
                C445490HSe.LIZIZ((Bundle) aLambdaS547S0200000_22.l0, "audio_ktv_video_state_sei_data", new BinderC280170Ark(videoStateSeiDataLJII));
            }
            InterfaceC909170Zeq interfaceC909170Zeq5 = (InterfaceC909170Zeq) aLambdaS547S0200000_22.l1;
            if (interfaceC909170Zeq5 != null && interfaceC909170Zeq5.getKtvSeiModelObject() != null) {
                C445490HSe.LIZIZ((Bundle) aLambdaS547S0200000_22.l0, "audio_ktv_sei_model", new BinderC280170Ark(((InterfaceC909170Zeq) aLambdaS547S0200000_22.l1).getKtvSeiModelObject()));
                ((InterfaceC909170Zeq) aLambdaS547S0200000_22.l1).LJIIIIZZ();
            }
            InterfaceC909170Zeq interfaceC909170Zeq6 = (InterfaceC909170Zeq) aLambdaS547S0200000_22.l1;
            if (interfaceC909170Zeq6 != null && interfaceC909170Zeq6.LJI() == 61) {
                str = "feed_real_time_live_enter_room_extra_data";
            } else {
                str = "feed_ktv_live_enter_room_extra_data";
            }
            InterfaceC909170Zeq interfaceC909170Zeq7 = (InterfaceC909170Zeq) aLambdaS547S0200000_22.l1;
            if (interfaceC909170Zeq7 != null && (ktvEnterRoomExtraParam = interfaceC909170Zeq7.getKtvEnterRoomExtraParam()) != null) {
                C445490HSe.LIZIZ((Bundle) aLambdaS547S0200000_22.l0, str, new BinderC280170Ark(ktvEnterRoomExtraParam));
            }
            Bundle bundle = (Bundle) aLambdaS547S0200000_22.l0;
            InterfaceC909170Zeq interfaceC909170Zeq8 = (InterfaceC909170Zeq) aLambdaS547S0200000_22.l1;
            if (interfaceC909170Zeq8 != null && (currentSingUserIdString = interfaceC909170Zeq8.getCurrentSingUserIdString()) != null) {
                j = KtExtFunsKt.parseLong(currentSingUserIdString);
            } else {
                j = 0;
            }
            bundle.putLong("audio_ktv_current_sing_user_id", j);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C920700ZxR c920700ZxR;
        if (!((C917800Zsl) aLambdaS547S0200000_22.l0).LIZLLL) {
            if (!((LivePreviewRoomBackCardWidget) aLambdaS547S0200000_22.l1).Gi()) {
                Lazy lazy = LiveRoomBackPreviewShowKeva.LIZ;
                ((Keva) lazy.getValue()).storeInt("room_back_preview_close_times", 0);
                ((Keva) lazy.getValue()).storeLong("room_back_preview_show_last_time", 0L);
            }
            ((C917800Zsl) aLambdaS547S0200000_22.l0).LIZLLL = true;
        }
        if (((LivePreviewRoomBackCardWidget) aLambdaS547S0200000_22.l1).Hi()) {
            ((LivePreviewRoomBackCardWidget) aLambdaS547S0200000_22.l1).Ui(false);
            ((LivePreviewRoomBackCardWidget) aLambdaS547S0200000_22.l1).Si();
            LivePreviewRoomBackCardWidget livePreviewRoomBackCardWidget = (LivePreviewRoomBackCardWidget) aLambdaS547S0200000_22.l1;
            livePreviewRoomBackCardWidget.getClass();
            C925390a50.LIZIZ(livePreviewRoomBackCardWidget, false);
            C922050Zzc unRecyclableData = ((LivePreviewRoomBackCardWidget) aLambdaS547S0200000_22.l1).getUnRecyclableData();
            if ((unRecyclableData instanceof C920700ZxR) && unRecyclableData != null) {
                unRecyclableData.LIZLLL = false;
            }
            C922050Zzc unRecyclableData2 = ((LivePreviewRoomBackCardWidget) aLambdaS547S0200000_22.l1).getUnRecyclableData();
            if ((unRecyclableData2 instanceof C920700ZxR) && unRecyclableData2 != null) {
                unRecyclableData2.LJIIZILJ = false;
            }
            C922050Zzc unRecyclableData3 = ((LivePreviewRoomBackCardWidget) aLambdaS547S0200000_22.l1).getUnRecyclableData();
            if ((unRecyclableData3 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) unRecyclableData3) != null) {
                c920700ZxR.LJJ = null;
            }
        }
        LivePreviewEndLiveCardExp.LJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        boolean z;
        LiveTabSkylightEnvironment liveTabSkylightEnvironment;
        ISkylightViewModel iSkylightViewModel;
        KMPTabUIInfo kMPTabUIInfoLJIIL;
        C0APH c0aph = ((C933160aHX) aLambdaS547S0200000_22.l0).LJFF;
        if (c0aph != null) {
            int i = C932210aG0.LJIIJ;
            if (i != -1 && i > 0) {
                z = true;
            } else {
                z = false;
            }
            String str = ((KMPRevisitComponent) aLambdaS547S0200000_22.l1).d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkWhetherChangeTab curTabItem id: ");
            sb.append(c0aph.LIZ);
            sb.append(", validWillChange:");
            sb.append(z);
            C932530aGW.LJ(str, StringBuilderCache.release(sb));
            if (z) {
                int i2 = C932210aG0.LJIIJ;
                C932210aG0.LJIIJ = -1;
                if (i2 != c0aph.LIZ && (liveTabSkylightEnvironment = ((KMPRevisitComponent) aLambdaS547S0200000_22.l1).f13741O) != null && (iSkylightViewModel = liveTabSkylightEnvironment.LJIIJ) != null && (kMPTabUIInfoLJIIL = iSkylightViewModel.LJIIL(i2)) != null) {
                    KMPRevisitComponent kMPRevisitComponent = (KMPRevisitComponent) aLambdaS547S0200000_22.l1;
                    C933440aHz c933440aHzLIZJ = kMPRevisitComponent.LIZJ();
                    if (c933440aHzLIZJ != null) {
                        C0APH c0aph2 = new C0APH();
                        c0aph2.LIZ = kMPTabUIInfoLJIIL.LIZ;
                        c0aph2.LIZJ = kMPTabUIInfoLJIIL.LIZIZ;
                        c0aph2.LJFF = kMPTabUIInfoLJIIL.LIZLLL;
                        c933440aHzLIZJ.cl1(c0aph2, false);
                    }
                    String str2 = kMPRevisitComponent.d;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("checkWhetherChangeTab change id: ");
                    sb2.append(kMPTabUIInfoLJIIL.LIZ);
                    sb2.append(", name: ");
                    sb2.append(kMPTabUIInfoLJIIL.LIZIZ);
                    C932530aGW.LJ(str2, StringBuilderCache.release(sb2));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        boolean z;
        Object next;
        C0APH c0aph = ((C933160aHX) aLambdaS547S0200000_22.l0).LJFF;
        if (c0aph != null) {
            int i = C932210aG0.LJIIJ;
            if (i != -1 && i > 0) {
                z = true;
            } else {
                z = false;
            }
            String str = ((LiveMultiTabComponent) aLambdaS547S0200000_22.l1).d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkWhetherChangeTab curTabItem id: ");
            sb.append(c0aph.LIZ);
            sb.append(", validWillChange:");
            sb.append(z);
            C932530aGW.LJ(str, StringBuilderCache.release(sb));
            if (z) {
                int i2 = C932210aG0.LJIIJ;
                C932210aG0.LJIIJ = -1;
                if (i2 != c0aph.LIZ) {
                    Iterator it = ((ArrayList) ((LiveMultiTabComponent) aLambdaS547S0200000_22.l1).i).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            C0APH c0aph2 = (C0APH) next;
                            if (c0aph2.LIZ == i2 && !c0aph2.LJIIL) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C0APH c0aph3 = (C0APH) next;
                    if (c0aph3 != null) {
                        LiveMultiTabComponent liveMultiTabComponent = (LiveMultiTabComponent) aLambdaS547S0200000_22.l1;
                        C933440aHz c933440aHzLIZJ = liveMultiTabComponent.LIZJ();
                        if (c933440aHzLIZJ != null) {
                            c933440aHzLIZJ.cl1(c0aph3, false);
                        }
                        String str2 = liveMultiTabComponent.d;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("checkWhetherChangeTab change id: ");
                        sb2.append(c0aph3.LIZ);
                        C932530aGW.LJ(str2, StringBuilderCache.release(sb2));
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        try {
            C931970aFc c931970aFc = ((C932320aGB) aLambdaS547S0200000_22.l0).a;
            if (((AbsLiveTabViewHolderPreloadProvider) aLambdaS547S0200000_22.l1).c.get(c931970aFc.LIZ) == null) {
                ((AbsLiveTabViewHolderPreloadProvider) aLambdaS547S0200000_22.l1).c.put(c931970aFc.LIZ, new LinkedList<>());
            }
            LinkedList<RecyclerView.ViewHolder> linkedList = ((AbsLiveTabViewHolderPreloadProvider) aLambdaS547S0200000_22.l1).c.get(c931970aFc.LIZ);
            int size = linkedList.size();
            int i = c931970aFc.LIZIZ;
            if (size < i) {
                for (int i2 = 0; i2 < i; i2++) {
                    RecyclerView.ViewHolder viewHolderLIZ = ((AbsLiveTabViewHolderPreloadProvider) aLambdaS547S0200000_22.l1).a.LIZ(c931970aFc.LIZ);
                    C932530aGW.LIZ("AbsLiveTabViewHolderPreloadProvider", ((AbsLiveTabViewHolderPreloadProvider) aLambdaS547S0200000_22.l1).LLJLLIL() + ", preload work:" + ((C932320aGB) aLambdaS547S0200000_22.l0).a.LIZ + ", viewHolder:" + viewHolderLIZ);
                    if (viewHolderLIZ != null) {
                        Intrinsics.checkNotNull(linkedList);
                        synchronized (linkedList) {
                            linkedList.add(viewHolderLIZ);
                        }
                    }
                    if (linkedList.size() >= c931970aFc.LIZIZ || ((AbsLiveTabViewHolderPreloadProvider) aLambdaS547S0200000_22.l1).isDisposed()) {
                        break;
                    }
                }
            }
            if (((AbsLiveTabViewHolderPreloadProvider) aLambdaS547S0200000_22.l1).isDisposed()) {
                ((AbsLiveTabViewHolderPreloadProvider) aLambdaS547S0200000_22.l1).LIZJ((C932320aGB) aLambdaS547S0200000_22.l0, false);
            } else {
                while (linkedList.size() > c931970aFc.LIZIZ) {
                    Intrinsics.checkNotNull(linkedList);
                    synchronized (linkedList) {
                        linkedList.poll();
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.pre1.vie.AbsLiveTabViewHolderPreloadProvider$preload$action$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C949440ahn c949440ahnInvoke = RelaxFrameworkKt.LJIJJLI.invoke();
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIFFI(100));
        C947930afM c947930afM = new C947930afM();
        c947930afM.LIZIZ();
        c949440ahnInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL, c947930afM));
        c949440ahnInvoke.LJIILL(ElementAttribute.CapInsets, "0px 6px 0px 20px");
        ElementAttribute key = ElementAttribute.CapInsetsScale;
        Intrinsics.checkNotNullParameter(key, "key");
        c949440ahnInvoke.LJIJJ(key, 3.0d, AttributeNumberValuePattern.DOUBLE);
        c949440ahnInvoke.LJIJ(ElementAttribute.Src, (Function0) aLambdaS547S0200000_22.l0);
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(8));
        c947890afI.LIZIZ(new C948470agE(4294967295L));
        C947890afI c947890afI2 = new C947890afI();
        c947890afI2.LJIIJ(ModifierValue_TextAlign.Center);
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(c947890afI, c947890afI2));
        rxTextImplInvoke.LJJIFFI((Function0) aLambdaS547S0200000_22.l1);
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949440ahnInvoke, rxTextImplInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.AlignItems, AlignItems.Center.getValue());
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIII(16));
        c947920afL.LJIJ(RelaxFrameworkKt.LJJIII(1));
        c947920afL.LJJIIJ(RelaxFrameworkKt.LJJIII(18));
        c947920afL.LJJIIZ(RelaxFrameworkKt.LJJIII(6));
        c947920afL.LJJII(RelaxFrameworkKt.LJJIII(1));
        C947820afB c947820afB = new C947820afB();
        c947820afB.LIZLLL(0);
        C947930afM c947930afM = new C947930afM();
        c947930afM.LJI();
        c949120ahHInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL, c947820afB, c947930afM));
        c949120ahHInvoke.LJIIIZ(new ALambdaS547S0200000_22((Function0) aLambdaS547S0200000_22.l0, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) aLambdaS547S0200000_22.l1, (Function0<HTSLiveLiveDynamicDetailsForAudienceData>) 25));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949120ahHInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        Function0<RxTextImpl> function0 = RelaxFrameworkKt.LJJI;
        RxTextImpl rxTextImplInvoke = function0.invoke();
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(12));
        c947890afI.LIZIZ(new C948470agE(2568362019L));
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIJI(RelaxFrameworkKt.LJJIII(4));
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(c947890afI, c947920afL));
        rxTextImplInvoke.LJJIFFI((Function0) aLambdaS547S0200000_22.l1);
        RxTextImpl rxTextImplInvoke2 = function0.invoke();
        C947890afI c947890afI2 = new C947890afI();
        c947890afI2.LJFF(RelaxFrameworkKt.LJJIII(12));
        c947890afI2.LIZIZ(new C948470agE(2568362019L));
        C947920afL c947920afL2 = new C947920afL();
        c947920afL2.LJIJI(RelaxFrameworkKt.LJJIII(4));
        rxTextImplInvoke2.LJIJI(C948920agx.LJIIJJI(c947890afI2, c947920afL2));
        rxTextImplInvoke2.LJIIIZ(AFLambdaS320S0000000_22.get$arr$(35));
        RxTextImpl rxTextImplInvoke3 = function0.invoke();
        C947890afI c947890afI3 = new C947890afI();
        c947890afI3.LJFF(RelaxFrameworkKt.LJJIII(12));
        c947890afI3.LIZIZ(new C948470agE(2568362019L));
        rxTextImplInvoke3.LJIJI(C948920agx.LJIIJJI(c947890afI3));
        rxTextImplInvoke3.LJJIFFI((Function0) aLambdaS547S0200000_22.l0);
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(rxTextImplInvoke, rxTextImplInvoke2, rxTextImplInvoke3);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        Function0<RxTextImpl> function0 = RelaxFrameworkKt.LJJI;
        RxTextImpl rxTextImplInvoke = function0.invoke();
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(14));
        c947890afI.LIZIZ(new C948470agE(3205896227L));
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(c947890afI));
        rxTextImplInvoke.LJIIIZ(AFLambdaS320S0000000_22.get$arr$(6));
        RxTextImpl rxTextImplInvoke2 = function0.invoke();
        C947890afI c947890afI2 = new C947890afI();
        c947890afI2.LJFF(RelaxFrameworkKt.LJJIII(13));
        c947890afI2.LIZIZ(new C948470agE(4294847573L));
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIJ(RelaxFrameworkKt.LJJIII(6));
        rxTextImplInvoke2.LJIJI(C948920agx.LJIIJJI(c947890afI2, c947920afL));
        rxTextImplInvoke2.LJIILIIL(new ALambdaS896S0100000_12((Function1) aLambdaS547S0200000_22.l1, (Function1<? super Long, Unit>) 12));
        rxTextImplInvoke2.LJJIFFI(RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l0, (Function0<Boolean>) 11)));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(rxTextImplInvoke, rxTextImplInvoke2);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C949490ahs c949490ahsInvoke = RelaxFrameworkKt.LJJIFFI.invoke();
        c949490ahsInvoke.LJIJ(ElementAttribute.Content, (Function0) aLambdaS547S0200000_22.l0);
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIII(16));
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIII(16));
        c947920afL.LJIJI(RelaxFrameworkKt.LJJIII(8));
        c949490ahsInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL));
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(15));
        c947890afI.LIZIZ(new C948470agE(4294967295L));
        c947890afI.LJIIIIZZ(ModifierValue_FontWeight.k500);
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(c947890afI));
        rxTextImplInvoke.LJJIFFI((Function0) aLambdaS547S0200000_22.l1);
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949490ahsInvoke, rxTextImplInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        C947920afL c947920afL = new C947920afL();
        c947920afL.LIZIZ(new C948470agE(219551779L));
        c947920afL.LJJIFFI(RelaxFrameworkKt.LJJII(4.5d), RelaxFrameworkKt.LJJIII(8));
        c947920afL.LJII(RelaxFrameworkKt.LJJIII(2));
        c947920afL.LJIILIIL(ModifierValue_BoxSizing.BorderBox);
        c947920afL.LJIJJ(RelaxFrameworkKt.LJJIII(8));
        c949120ahHInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL));
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.FlexDirection, FlexDirection.Row.getValue());
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.AlignItems, AlignItems.Center.getValue());
        c949120ahHInvoke.LJIILIIL(new ALambdaS896S0100000_12((Function1) aLambdaS547S0200000_22.l0, (Function1<? super Long, Unit>) 16));
        c949120ahHInvoke.LJIIIZ(new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l1, (Function0<Boolean>) 129));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949120ahHInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947890afI c947890afI = new C947890afI();
        c947890afI.LIZIZ(new C948470agE(3205896227L));
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(13));
        c947890afI.LJIIL(ModifierValue_TextOverflow.Ellipsis);
        c947890afI.LJIILIIL(ModifierValue_WhiteSpace.Nowrap);
        ArrayList<InterfaceC949680aiB> arrayListLJIIJJI = C948920agx.LJIIJJI(c947890afI);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxModifier>");
        rxTextImplInvoke.LJIJI(arrayListLJIIJJI);
        rxTextImplInvoke.LJJIFFI(RelaxFrameworkKt.LJIIJJI(new ALambdaS547S0200000_22((Function2) aLambdaS547S0200000_22.l0, (Function2<? super Long, ? super Long, Object[]>) aLambdaS547S0200000_22.l1, (C948120aff) 40)));
        Function2<C949210ahQ, Function0<? extends ArrayList<InterfaceC500170Jci>>, InterfaceC500170Jci> function2 = RelaxFrameworkKt.LJII;
        ArrayList arrayListLJIIJJI2 = C948920agx.LJIIJJI(rxTextImplInvoke, RelaxFrameworkKt.LJIIL(function2, new C949210ahQ(null), new ALambdaS853S0100000_22((C948120aff) aLambdaS547S0200000_22.l1, 131)), RelaxFrameworkKt.LJIIL(function2, new C949210ahQ(null), new ALambdaS853S0100000_22((C948120aff) aLambdaS547S0200000_22.l1, 133)));
        Intrinsics.checkNotNull(arrayListLJIIJJI2, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C948900agv c948900agvInvoke = RelaxFrameworkKt.LJIIL.invoke();
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJII(0.5d));
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIII(12));
        c947920afL.LIZIZ(new C948470agE(520093696L));
        c948900agvInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL));
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947890afI c947890afI = new C947890afI();
        c947890afI.LIZIZ(new C948470agE(2568362019L));
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(12));
        C947920afL c947920afL2 = new C947920afL();
        c947920afL2.LJJIIJ(RelaxFrameworkKt.LJJIII(6));
        ArrayList<InterfaceC949680aiB> arrayListLJIIJJI = C948920agx.LJIIJJI(c947890afI, c947920afL2);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxModifier>");
        rxTextImplInvoke.LJIJI(arrayListLJIIJJI);
        rxTextImplInvoke.LJIILIIL((Function1) aLambdaS547S0200000_22.l0);
        rxTextImplInvoke.LJJIFFI(new ALambdaS853S0100000_22((C948120aff) aLambdaS547S0200000_22.l1, 136));
        Function2<C948320afz, Function0<? extends ArrayList<InterfaceC500170Jci>>, InterfaceC500170Jci> function2 = ComponentsImageViewLiveImageViewKt.LIZ;
        String str = C947760af5.LJIIL;
        C947920afL c947920afL3 = new C947920afL();
        c947920afL3.LJJIJL(RelaxFrameworkKt.LJJIII(12));
        c947920afL3.LJIILL(RelaxFrameworkKt.LJJIII(12));
        ArrayList arrayListLJIIJJI2 = C948920agx.LJIIJJI(c948900agvInvoke, rxTextImplInvoke, RelaxFrameworkKt.LJIIL(function2, new C948320afz(str, null, C948920agx.LJIIJJI(c947920afL3), null, null, null, null, 1018), null));
        Intrinsics.checkNotNull(arrayListLJIIJJI2, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947890afI c947890afI = new C947890afI();
        c947890afI.LIZIZ(new C948470agE(2568362019L));
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(12));
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIJI(RelaxFrameworkKt.LJJIII(8));
        ArrayList<InterfaceC949680aiB> arrayListLJIIJJI = C948920agx.LJIIJJI(c947890afI, c947920afL);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxModifier>");
        rxTextImplInvoke.LJIJI(arrayListLJIIJJI);
        rxTextImplInvoke.LJJIFFI(RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22((C948120aff) aLambdaS547S0200000_22.l1, 134)));
        ArrayList arrayListLJIIJJI2 = C948920agx.LJIIJJI(rxTextImplInvoke, RelaxFrameworkKt.LJIIL(RelaxFrameworkKt.LJII, new C949210ahQ(null), new ALambdaS547S0200000_22((C948120aff) aLambdaS547S0200000_22.l1, (C948120aff) aLambdaS547S0200000_22.l0, (Function1<? super TapEvent, Unit>) 43)));
        Intrinsics.checkNotNull(arrayListLJIIJJI2, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947890afI c947890afI = new C947890afI();
        ModifierValue_FontStyle modifierValue_FontStyle = ModifierValue_FontStyle.Normal;
        c947890afI.LJII(modifierValue_FontStyle);
        c947890afI.LIZLLL("PingFang SC");
        c947890afI.LJIIIIZZ(ModifierValue_FontWeight.k500);
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(15));
        c947890afI.LIZIZ(new C948470agE(4279638051L));
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(c947890afI));
        rxTextImplInvoke.LJIIIZ(AFLambdaS320S0000000_22.get$arr$(5));
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.AlignItems, AlignItems.Center.getValue());
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIII(20));
        c947920afL.LJIJJ(RelaxFrameworkKt.LJJIII(12));
        C947890afI c947890afI2 = new C947890afI();
        c947890afI2.LIZLLL("PingFang SC");
        c947890afI2.LJIIIIZZ(ModifierValue_FontWeight.k400);
        c947890afI2.LJII(modifierValue_FontStyle);
        c949120ahHInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL, c947890afI2));
        c949120ahHInvoke.LJIIIZ(new ALambdaS547S0200000_22((Function1) aLambdaS547S0200000_22.l1, (Function1<? super Long, Unit>) aLambdaS547S0200000_22.l0, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) 3));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(rxTextImplInvoke, c949120ahHInvoke, RelaxFrameworkKt.LJIIL(RelaxFrameworkKt.LJII, new C949210ahQ(null), new ALambdaS547S0200000_22((Function0) aLambdaS547S0200000_22.l0, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) aLambdaS547S0200000_22.l1, (Function1<? super Long, Unit>) 4)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        long jLongValue;
        Long lLIZ;
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIIJ(RelaxFrameworkKt.LJJIII(4));
        c947920afL.LJIILLIIL(RelaxFrameworkKt.LJJIII(4));
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJIIIIZZ(ModifierValue_FontWeight.k400);
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(11));
        c947890afI.LJIIJJI(ModifierValue_TextDecorationLine.LineThrough);
        c947890afI.LIZIZ(new C948470agE(1494620195L));
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL, c947890afI));
        StringBuilder sb = StringBuilderCache.get();
        sb.append((char) 165);
        Function1 function1 = (Function1) aLambdaS547S0200000_22.l1;
        C948770agi c948770agi = ((C948570agO) ((Function0) aLambdaS547S0200000_22.l0).invoke()).LIZIZ;
        if (c948770agi != null && (lLIZ = c948770agi.LIZ()) != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = 0;
        }
        sb.append((String) function1.invoke(Long.valueOf(jLongValue)));
        rxTextImplInvoke.LJJ(StringBuilderCache.release(sb));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(rxTextImplInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        long jLongValue;
        String currencyName;
        Long lLIZ;
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIIJ(RelaxFrameworkKt.LJJIII(4));
        c947920afL.LJJII(RelaxFrameworkKt.LJJIII(3));
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJIIIIZZ(ModifierValue_FontWeight.k400);
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(11));
        c947890afI.LJIIJJI(ModifierValue_TextDecorationLine.LineThrough);
        c947890afI.LIZIZ(new C948470agE(1494620195L));
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL, c947890afI));
        StringBuilder sb = StringBuilderCache.get();
        C948770agi c948770agi = ((C948570agO) ((Function0) aLambdaS547S0200000_22.l1).invoke()).LIZIZ;
        if (c948770agi != null && (lLIZ = c948770agi.LIZ()) != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = 0;
        }
        sb.append(jLongValue);
        InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS547S0200000_22.l0;
        if (interfaceC948580agP == null || (currencyName = interfaceC948580agP.getCurrencyName()) == null) {
            currencyName = "";
        }
        sb.append(currencyName);
        rxTextImplInvoke.LJJ(StringBuilderCache.release(sb));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(rxTextImplInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C948900agv c948900agvInvoke = RelaxFrameworkKt.LJIIL.invoke();
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIII(188));
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        c947920afL.LJJIIJ(RelaxFrameworkKt.LJJIII(16));
        C947820afB c947820afB = new C947820afB();
        c947820afB.LIZLLL(0);
        c948900agvInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL, c947820afB));
        C947920afL c947920afL2 = new C947920afL();
        c947920afL2.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        c947920afL2.LJIILL(RelaxFrameworkKt.LJJIII(188));
        c948900agvInvoke.LJI(RelaxFrameworkKt.LJIIIIZZ(new C948820agn(C948920agx.LJIIJJI(c947920afL2), ScrollOrientation.Vertical, (Function0) aLambdaS547S0200000_22.l0, new ALambdaS959S0100000_22((C948820agn) aLambdaS547S0200000_22.l1, (C948820agn<C949160ahL>) 3), AFLambdaS320S0000000_22.get$arr$(115), null, null, AFLambdaS435S0000000_22.get$arr$(40), 2016)));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c948900agvInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIII(24));
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(17));
        c947890afI.LIZIZ(new C948470agE(1712724003L));
        c947890afI.LIZLLL("PingFang SC");
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL, c947890afI, C948980ah3.LIZ(new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l0, (Function0<Boolean>) 231))));
        rxTextImplInvoke.LJJ(((C947860afF) aLambdaS547S0200000_22.l1).LIZ.LIZIZ);
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(rxTextImplInvoke, RelaxFrameworkKt.LJIIL(RelaxFrameworkKt.LJII, new C949210ahQ(null), new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l0, (Function0<Boolean>) 232)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        C948900agv c948900agvInvoke = RelaxFrameworkKt.LJIIL.invoke();
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIFFI(RelaxFrameworkKt.LJJIII(3), RelaxFrameworkKt.LJJIII(8));
        c947920afL.LIZIZ(new C948470agE(4294967295L));
        C947920afL c947920afL2 = new C947920afL();
        c947920afL2.LJII(RelaxFrameworkKt.LJJIII(2));
        C948460agD c948460agD = new C948460agD(0.5d);
        ModifierValue_BorderStyle style = ModifierValue_BorderStyle.Solid;
        Intrinsics.checkNotNullParameter(style, "style");
        c947920afL2.LJIIJJI(c948460agD);
        c947920afL2.LJI(2148931619L);
        c947920afL2.LJIIIIZZ(style);
        ArrayList<InterfaceC949680aiB> arrayListLJIIJJI = C948920agx.LJIIJJI(c947920afL, (InterfaceC949680aiB) aLambdaS547S0200000_22.l0, c947920afL2);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxModifier>");
        c948900agvInvoke.LJIJI(arrayListLJIIJJI);
        c948900agvInvoke.LJIIIZ(new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l1, (Function0<Boolean>) 244));
        ArrayList arrayListLJIIJJI2 = C948920agx.LJIIJJI(c948900agvInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI2, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$88(kotlin.jvm.internal.ALambdaS547S0200000_22 r6) {
        /*
            java.lang.Object r0 = r6.l0
            com.bytedance.android.live.base.model.user.NewProfileUser r0 = (com.bytedance.android.live.base.model.user.NewProfileUser) r0
            boolean r0 = r0.useStandardHonorWallV3()
            r5 = 2131392498(0x7f0a77f2, float:1.8405626E38)
            if (r0 == 0) goto L9a
            java.lang.Object r0 = r6.l1
            com.bytedance.android.live.profile.ui.base.BaseUiBehavior r0 = (com.bytedance.android.live.profile.ui.base.BaseUiBehavior) r0
            boolean r0 = r0.LLIIIL()
            if (r0 != 0) goto L9a
            java.lang.Object r0 = r6.l1
            com.bytedance.android.live.profile.ui.base.BaseUiBehavior r0 = (com.bytedance.android.live.profile.ui.base.BaseUiBehavior) r0
            androidx.fragment.app.Fragment r0 = r0.LIZ
            android.view.View r1 = r0.getView()
            if (r1 == 0) goto Lad
            r0 = 2131392499(0x7f0a77f3, float:1.8405628E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
        L2c:
            if (r3 == 0) goto L79
            java.lang.Object r1 = r6.l1
            com.bytedance.android.live.profile.ui.base.BaseUiBehavior r1 = (com.bytedance.android.live.profile.ui.base.BaseUiBehavior) r1
            boolean r0 = r1.LLIIIL()
            if (r0 != 0) goto L4c
            androidx.fragment.app.Fragment r0 = r1.LIZ
            android.view.View r1 = r0.getView()
            if (r1 == 0) goto L4c
            r0 = 2131392500(0x7f0a77f4, float:1.840563E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            if (r0 == 0) goto L4c
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIL(r0)
        L4c:
            boolean r0 = X.C1694006dT.LIZ()
            if (r0 == 0) goto L79
            java.lang.Class<com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness> r0 = com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness r0 = (com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness) r0
            if (r0 == 0) goto L79
            X.07Ba r1 = r0.getLiveLargeFontService()
            if (r1 == 0) goto L79
            X.0ar5 r1 = (X.C955200ar5) r1
            com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService r0 = r1.LIZ
            if (r0 == 0) goto L79
            X.0are r0 = r0.getViewZoomImpl()
            if (r0 == 0) goto L79
            com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService r0 = r1.LIZ
            X.0are r1 = r0.getViewZoomImpl()
            com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy r0 = com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy.NO_VIEW_ZOOM
            r1.LIZJ(r3, r0)
        L79:
            X.07zi r0 = new com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean>() { // from class: X.07zi
                static {
                    /*
                        X.07zi r0 = new X.07zi
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.07zi) X.07zi.LIZ X.07zi
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2086707zi.<clinit>():void");
                }

                {
                    /*
                        r3 = this;
                        java.lang.String r2 = "修复资料卡二次更新crash"
                        java.lang.Boolean r1 = java.lang.Boolean.TRUE
                        java.lang.String r0 = "live_fix_profile_update_find_view_crash"
                        r3.<init>(r0, r2, r1, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2086707zi.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.String r4 = "container"
            if (r0 == 0) goto Lb7
            if (r3 == 0) goto Laf
            java.lang.Object r1 = r6.l1
            com.bytedance.android.live.profile.ui.base.BaseUiBehavior r1 = (com.bytedance.android.live.profile.ui.base.BaseUiBehavior) r1
            com.bytedance.android.live.profile.ui.util.ProfileComponentManagerImp r0 = r1.LJIIIZ
            r0.getClass()
            com.bytedance.android.live.profile.standard.honour.ProfileStandardHonourWallComponent r2 = new com.bytedance.android.live.profile.standard.honour.ProfileStandardHonourWallComponent
            r2.<init>(r1, r3)
            return r2
        L9a:
            java.lang.Object r0 = r6.l1
            com.bytedance.android.live.profile.ui.base.BaseUiBehavior r0 = (com.bytedance.android.live.profile.ui.base.BaseUiBehavior) r0
            androidx.fragment.app.Fragment r0 = r0.LIZ
            android.view.View r0 = r0.getView()
            if (r0 == 0) goto Lad
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r5)
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            goto L2c
        Lad:
            r3 = 0
            goto L79
        Laf:
            X.0ar8 r2 = new X.0ar8
            com.bytedance.android.live.profile.ui.base.ComponentType$StandardHonourWall r0 = com.bytedance.android.live.profile.ui.base.ComponentType.StandardHonourWall.INSTANCE
            r2.<init>(r0)
            return r2
        Lb7:
            java.lang.Object r3 = r6.l1
            com.bytedance.android.live.profile.ui.base.BaseUiBehavior r3 = (com.bytedance.android.live.profile.ui.base.BaseUiBehavior) r3
            com.bytedance.android.live.profile.ui.util.ProfileComponentManagerImp r2 = r3.LJIIIZ
            androidx.fragment.app.Fragment r0 = r3.LIZ
            android.view.View r0 = r0.requireView()
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r5)
            java.lang.String r0 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r2.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            com.bytedance.android.live.profile.standard.honour.ProfileStandardHonourWallComponent r2 = new com.bytedance.android.live.profile.standard.honour.ProfileStandardHonourWallComponent
            r2.<init>(r3, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS547S0200000_22.invoke$88(kotlin.jvm.internal.ALambdaS547S0200000_22):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        StrategyEngine strategyEngine = (StrategyEngine) aLambdaS547S0200000_22.l1;
        ArrayList arrayList2 = (ArrayList) aLambdaS547S0200000_22.l0;
        for (int i = 0; i < C948920agx.LJ(arrayList2); i++) {
            Object obj = arrayList2.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            String str = (String) obj;
            C950790ajy c950790ajy = strategyEngine.LIZLLL;
            if (c950790ajy != null) {
                c950790ajy.LIZ();
            }
            C950220aj3 c950220aj3 = (C950220aj3) ((LinkedHashMap) strategyEngine.LIZ).get(str);
            C950790ajy c950790ajy2 = strategyEngine.LIZLLL;
            if (c950790ajy2 != null) {
                c950790ajy2.LIZIZ();
            }
            if (c950220aj3 != null && jCurrentTimeMillis - c950220aj3.LIZLLL >= c950220aj3.LIZJ) {
                InterfaceC950260aj7 interfaceC950260aj7 = strategyEngine.LJFF;
                Intrinsics.checkNotNull(interfaceC950260aj7);
                Object objLIZIZ = interfaceC950260aj7.LIZIZ(str);
                c950220aj3.LIZLLL = jCurrentTimeMillis;
                StrategyTracker.LJIIIZ.LIZIZ(str);
                if (!Intrinsics.areEqual(objLIZIZ, c950220aj3.LIZIZ)) {
                    c950220aj3.LIZIZ = objLIZIZ;
                    ArrayList<String> arrayListLIZ = c950220aj3.LIZ();
                    int i2 = 0;
                    while (true) {
                        Intrinsics.checkNotNullParameter(arrayListLIZ, "<this>");
                        if (i2 < arrayListLIZ.size()) {
                            String str2 = arrayListLIZ.get(i2);
                            Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                            if (!C948920agx.LJFF(arrayList, str2)) {
                                arrayList.add(str2);
                            }
                            i2++;
                        }
                    }
                }
            }
        }
        StrategyEngine strategyEngine2 = (StrategyEngine) aLambdaS547S0200000_22.l1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            Object obj2 = arrayList.get(i3);
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            strategyEngine2.LIZLLL((String) obj2, null, TriggerCalculateSource.FeatureUpdated, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        JSONObject jSONObjectLJ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Map<String, String> map;
        String str;
        ((ActivityBaseTimeMonitor) aLambdaS547S0200000_22.l1).getClass();
        if (LiveInfraSettingKeys.LIVE_ACTIVIY_TIME_MONITOR_SWITCH.getValue().booleanValue() && (jSONObjectLJ = ((ActivityBaseTimeMonitor) aLambdaS547S0200000_22.l1).LJ((LinkedHashMap) aLambdaS547S0200000_22.l0)) != null) {
            ActivityBaseTimeMonitor activityBaseTimeMonitor = (ActivityBaseTimeMonitor) aLambdaS547S0200000_22.l1;
            String strLIZIZ = activityBaseTimeMonitor.LIZIZ();
            JSONObject jSONObjectLIZ = activityBaseTimeMonitor.LIZ();
            String str2 = null;
            if (jSONObjectLIZ != null) {
                ActivityBaseTimeMonitor.LJFF(jSONObjectLIZ, "deviceRate", LiveConfigSettingKeysCollection$LIVE_MODEL_RATE_AUDIENCE.INSTANCE.getValue());
                try {
                    ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                    if ((filter instanceof IMiddlewarePageFilter) && (map = ((IMiddlewarePageFilter) filter).getMap()) != null && (str = map.get("enter_from_merge")) != null && C459601jr.LIZ(null)) {
                        str2 = str;
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.ch.mon.act29", "genf", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                if (str2 != null) {
                    ActivityBaseTimeMonitor.LJFF(jSONObjectLIZ, "enter_from", str2);
                }
            } else {
                jSONObjectLIZ = null;
            }
            ActivityMonitor.report(strLIZIZ, jSONObjectLIZ, jSONObjectLJ, activityBaseTimeMonitor.LIZJ());
            ActivityMonitor.report(activityBaseTimeMonitor.LIZIZ(), activityBaseTimeMonitor.LIZ(), jSONObjectLJ, activityBaseTimeMonitor.LIZJ());
            StringBuilder sb = StringBuilderCache.get();
            JSONObject jSONObjectLIZ2 = activityBaseTimeMonitor.LIZ();
            String str3 = "";
            if (jSONObjectLIZ2 == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ2)) == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ);
            if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 != null) {
                str3 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
            }
            sb.append(str3);
            ALogger.i("ActivityBaseTimeMonitor", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        Function0<C949120ahH> function0 = RelaxFrameworkKt.LJIIJJI;
        C949120ahH c949120ahHInvoke = function0.invoke();
        ElementAttribute elementAttribute = ElementAttribute.FlexDirection;
        FlexDirection flexDirection = FlexDirection.Row;
        c949120ahHInvoke.LJIILJJIL(elementAttribute, flexDirection.getValue());
        ElementAttribute elementAttribute2 = ElementAttribute.AlignItems;
        FlexAlignType flexAlignType = FlexAlignType.Center;
        c949120ahHInvoke.LJIILJJIL(elementAttribute2, flexAlignType.getValue());
        ElementAttribute elementAttribute3 = ElementAttribute.JustifyContent;
        JustifyContentType justifyContentType = JustifyContentType.Center;
        c949120ahHInvoke.LJIILJJIL(elementAttribute3, justifyContentType.getValue());
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIFFI(50));
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIFFI(100));
        c949120ahHInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL));
        c949120ahHInvoke.LJIILIIL(new ALambdaS896S0100000_12((C499840JcB) aLambdaS547S0200000_22.l0, 11));
        c949120ahHInvoke.LJIIIZ(AFLambdaS320S0000000_22.get$arr$(2));
        C949120ahH c949120ahHInvoke2 = function0.invoke();
        c949120ahHInvoke2.LJIILJJIL(elementAttribute, flexDirection.getValue());
        c949120ahHInvoke2.LJIILJJIL(elementAttribute2, flexAlignType.getValue());
        c949120ahHInvoke2.LJIILJJIL(elementAttribute3, justifyContentType.getValue());
        C947920afL c947920afL2 = new C947920afL();
        c947920afL2.LJJIJL(RelaxFrameworkKt.LJJIFFI(50));
        c947920afL2.LJIILL(RelaxFrameworkKt.LJJIFFI(100));
        C948290afw value = RelaxFrameworkKt.LJJII(0.5d);
        Intrinsics.checkNotNullParameter(value, "value");
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = c947920afL2.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.BorderLeftWidth.getValue());
        companion.getClass();
        ModifierEngine.Companion.LIZIZ(i, c948250afs, value);
        C948470agE c948470agE = new C948470agE(521541667L);
        int i2 = c947920afL2.LIZ;
        C948250afs c948250afs2 = new C948250afs(CSSModifierProperty.BorderLeftColor.getValue());
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.NUMBER;
        companion.getClass();
        ModifierEngine.Companion.LIZ(i2, c948250afs2, c948470agE, modifierValuePattern);
        c949120ahHInvoke2.LJIJI(C948920agx.LJIIJJI(c947920afL2));
        c949120ahHInvoke2.LJIILIIL(new ALambdaS485S0200000_12((C499840JcB) aLambdaS547S0200000_22.l0, (C499840JcB) aLambdaS547S0200000_22.l1, (WeakReference<C499840JcB>) 4));
        c949120ahHInvoke2.LJIIIZ(AFLambdaS320S0000000_22.get$arr$(4));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949120ahHInvoke, c949120ahHInvoke2);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$101(kotlin.jvm.internal.ALambdaS547S0200000_22 r8) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS547S0200000_22.invoke$101(kotlin.jvm.internal.ALambdaS547S0200000_22):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        rxTextImplInvoke.LJIILJJIL(ElementAttribute.TextMaxline, 1);
        InterfaceC949680aiB[] interfaceC949680aiBArr = new InterfaceC949680aiB[4];
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIII(20));
        c947920afL.LJIJI(RelaxFrameworkKt.LJJIII(5));
        c947920afL.LJJ(ModifierValue_Overflow.Hidden);
        interfaceC949680aiBArr[0] = c947920afL;
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(14));
        c947890afI.LIZIZ(new C948470agE(4294967295L));
        c947890afI.LJIIIIZZ(ModifierValue_FontWeight.Bold);
        C947680aex c947680aex = new C947680aex();
        c947680aex.LIZ = C948920agx.LJIIJJI(Double.valueOf(new C948470agE(0L).LIZ()), Double.valueOf(new C948470agE(0L).LIZ()));
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.PX;
        c947680aex.LIZIZ = C948920agx.LJIIJJI(Integer.valueOf(modifierValuePattern.getValue()), Integer.valueOf(modifierValuePattern.getValue()));
        c947680aex.LIZLLL = new C948470agE(2147483648L).LIZIZ();
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = c947890afI.LIZ;
        companion.getClass();
        ArrayList<Double> arrayList = c947680aex.LIZ;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offsetValues");
            arrayList = null;
        }
        ArrayList<Integer> arrayList2 = c947680aex.LIZIZ;
        if (arrayList2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offsetPattern");
            arrayList2 = null;
        }
        C947690aey c947690aey = new C947690aey(arrayList, arrayList2, c947680aex.LIZJ, c947680aex.LIZLLL);
        ArrayList<ArrayList<Double>> arrayListLJIIJJI = C948920agx.LJIIJJI(c947690aey.LIZ);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<java.util.ArrayList<kotlin.Double>>{ com.bytedance.rts.foundation.RTSArrayKt.RTSArray<java.util.ArrayList<kotlin.Double>{ com.bytedance.rts.foundation.RTSArrayKt.RTSArray<kotlin.Double> }> }");
        ArrayList<ArrayList<Integer>> arrayListLJIIJJI2 = C948920agx.LJIIJJI(c947690aey.LIZIZ);
        Intrinsics.checkNotNull(arrayListLJIIJJI2, "null cannot be cast to non-null type java.util.ArrayList<java.util.ArrayList<kotlin.Int>>{ com.bytedance.rts.foundation.RTSArrayKt.RTSArray<java.util.ArrayList<kotlin.Int>{ com.bytedance.rts.foundation.RTSArrayKt.RTSArray<kotlin.Int> }> }");
        ArrayList<Double> arrayListLJIIJJI3 = C948920agx.LJIIJJI(Double.valueOf(0.0d));
        Intrinsics.checkNotNull(arrayListLJIIJJI3, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Double>{ com.bytedance.rts.foundation.RTSArrayKt.RTSArray<kotlin.Double> }");
        ArrayList<Integer> arrayListLJIIJJI4 = C948920agx.LJIIJJI(Integer.valueOf(c947690aey.LIZJ));
        Intrinsics.checkNotNull(arrayListLJIIJJI4, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Int>{ com.bytedance.rts.foundation.RTSArrayKt.RTSArray<kotlin.Int> }");
        ArrayList<Long> arrayListLJIIJJI5 = C948920agx.LJIIJJI(Long.valueOf(c947690aey.LIZLLL));
        Intrinsics.checkNotNull(arrayListLJIIJJI5, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Long>{ com.bytedance.rts.foundation.RTSArrayKt.RTSArray<kotlin.Long> }");
        RelaxInstance.Companion.getClass();
        RelaxInstance.currentInstance.getRendererFunction().LJJLIIIIJ(i, arrayListLJIIJJI, arrayListLJIIJJI2, arrayListLJIIJJI3, arrayListLJIIJJI4, arrayListLJIIJJI5);
        interfaceC949680aiBArr[1] = c947890afI;
        C947890afI c947890afI2 = new C947890afI();
        c947890afI2.LJIIL(ModifierValue_TextOverflow.Ellipsis);
        c947890afI2.LJIILIIL(ModifierValue_WhiteSpace.Nowrap);
        interfaceC949680aiBArr[2] = c947890afI2;
        C947820afB c947820afB = new C947820afB();
        c947820afB.LIZJ(1);
        interfaceC949680aiBArr[3] = c947820afB;
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(interfaceC949680aiBArr));
        rxTextImplInvoke.LJJIFFI(RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22((C947450aea) aLambdaS547S0200000_22.l1, 521)));
        ArrayList arrayListLJIIJJI6 = C948920agx.LJIIJJI(rxTextImplInvoke, RelaxFrameworkKt.LJIIL(RelaxFrameworkKt.LJII, new C949210ahQ(null), new ALambdaS853S0100000_22((Function0) aLambdaS547S0200000_22.l0, (Function0<Boolean>) 523)));
        Intrinsics.checkNotNull(arrayListLJIIJJI6, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI6;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        String str;
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIII(104));
        c947920afL.LJJIFFI(RelaxFrameworkKt.LJJIII(32), RelaxFrameworkKt.LJJIII(20));
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(14));
        c947890afI.LIZIZ(new C948470agE(3205896227L));
        c947890afI.LJIIJ(ModifierValue_TextAlign.Center);
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL, c947890afI));
        if (((C499840JcB) aLambdaS547S0200000_22.l0).LIZ) {
            str = "确认在当前页面隐藏当日开播记录及相关视频";
        } else {
            str = "确认在当前页面展示当日开播记录及相关视频";
        }
        rxTextImplInvoke.LJJ(str);
        C948900agv c948900agvInvoke = RelaxFrameworkKt.LJIIL.invoke();
        c948900agvInvoke.LJIILJJIL(ElementAttribute.LinearOrientation, LinearOrientation.Horizontal.getValue());
        ElementAttribute elementAttribute = ElementAttribute.LinearCrossGravity;
        LinearCrossGravity linearCrossGravity = LinearCrossGravity.Center;
        c948900agvInvoke.LJIILJJIL(elementAttribute, linearCrossGravity.getValue());
        c948900agvInvoke.LJIILJJIL(ElementAttribute.LinearGravity, linearCrossGravity.getValue());
        C947920afL c947920afL2 = new C947920afL();
        c947920afL2.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        c947920afL2.LJIILL(RelaxFrameworkKt.LJJIII(48));
        C948290afw value = RelaxFrameworkKt.LJJII(0.5d);
        Intrinsics.checkNotNullParameter(value, "value");
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = c947920afL2.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.BorderTopWidth.getValue());
        companion.getClass();
        ModifierEngine.Companion.LIZIZ(i, c948250afs, value);
        C948470agE c948470agE = new C948470agE(521541667L);
        int i2 = c947920afL2.LIZ;
        C948250afs c948250afs2 = new C948250afs(CSSModifierProperty.BorderTopColor.getValue());
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.NUMBER;
        companion.getClass();
        ModifierEngine.Companion.LIZ(i2, c948250afs2, c948470agE, modifierValuePattern);
        c948900agvInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL2));
        c948900agvInvoke.LJIIIZ(new ALambdaS547S0200000_22((C499840JcB) aLambdaS547S0200000_22.l0, (C499840JcB) aLambdaS547S0200000_22.l1, (WeakReference<C499840JcB>) 1));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(rxTextImplInvoke, c948900agvInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS547S0200000_22 aLambdaS547S0200000_22) {
        Function0<RxTextImpl> function0 = RelaxFrameworkKt.LJJI;
        RxTextImpl rxTextImplInvoke = function0.invoke();
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(15));
        c947890afI.LIZIZ(new C948470agE(4279638051L));
        c947890afI.LJIIIIZZ(ModifierValue_FontWeight.k500);
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(c947890afI));
        rxTextImplInvoke.LJIIIZ(AFLambdaS320S0000000_22.get$arr$(18));
        RxTextImpl rxTextImplInvoke2 = function0.invoke();
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIJJ(RelaxFrameworkKt.LJJIII(17));
        C947890afI c947890afI2 = new C947890afI();
        c947890afI2.LJFF(RelaxFrameworkKt.LJJIII(14));
        c947890afI2.LIZIZ(new C948470agE(3205896227L));
        rxTextImplInvoke2.LJIJI(C948920agx.LJIIJJI(c947920afL, c947890afI2));
        rxTextImplInvoke2.LJIIIZ(new ALambdaS853S0100000_22((Function1) aLambdaS547S0200000_22.l1, (Function1<? super Long, Unit>) 73));
        C948900agv c948900agvInvoke = RelaxFrameworkKt.LJIIL.invoke();
        c948900agvInvoke.LJIILJJIL(ElementAttribute.LinearOrientation, LinearOrientation.Horizontal.getValue());
        c948900agvInvoke.LJIILJJIL(ElementAttribute.LinearGravity, LinearGravity.Center.getValue());
        c948900agvInvoke.LJIILJJIL(ElementAttribute.LinearCrossGravity, LinearCrossGravity.Center.getValue());
        C947920afL c947920afL2 = new C947920afL();
        c947920afL2.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        c947920afL2.LJIILL(RelaxFrameworkKt.LJJIII(32));
        c947920afL2.LJIJJ(RelaxFrameworkKt.LJJIII(24));
        c947920afL2.LJII(RelaxFrameworkKt.LJJIII(4));
        c947920afL2.LIZIZ(new C948470agE(4294847573L));
        c948900agvInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL2));
        c948900agvInvoke.LJIILIIL((Function1) aLambdaS547S0200000_22.l0);
        c948900agvInvoke.LJIIIZ(AFLambdaS320S0000000_22.get$arr$(21));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(rxTextImplInvoke, rxTextImplInvoke2, c948900agvInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(HotRoomCollectLogService hotRoomCollectLogService, Performance performance, int i) {
        super(0);
        this.$t = i;
        this.l1 = hotRoomCollectLogService;
        this.l0 = performance;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(C947300aeL c947300aeL, C947300aeL c947300aeL2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = c947300aeL;
        this.l0 = c947300aeL2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(LivePlayerClient livePlayerClient, ByteBuffer byteBuffer, int i) {
        super(0);
        this.$t = i;
        this.l1 = livePlayerClient;
        this.l0 = byteBuffer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(BackgroundStateHandler backgroundStateHandler, C0ZYG c0zyg, int i) {
        super(0);
        this.$t = i;
        this.l1 = backgroundStateHandler;
        this.l0 = c0zyg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(CommonTraceImpl commonTraceImpl, Function1 function1, int i) {
        super(0);
        this.$t = i;
        this.l1 = commonTraceImpl;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS547S0200000_22(C948820agn c948820agn, C948820agn<Object> c948820agn2, C948840agp<Object> c948840agp) {
        super(0);
        this.$t = c948840agp;
        this.l1 = c948820agn;
        this.l0 = c948820agn2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(AbsPreviewDelegateViewHolder absPreviewDelegateViewHolder, Room room, int i) {
        super(0);
        this.$t = i;
        this.l1 = absPreviewDelegateViewHolder;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS547S0200000_22(LiveMultiTabComponent liveMultiTabComponent, C933160aHX c933160aHX, int i) {
        super(0);
        this.$t = i;
        this.l1 = liveMultiTabComponent;
        this.l0 = c933160aHX;
    }
}
