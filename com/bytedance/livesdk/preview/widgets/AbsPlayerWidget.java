package com.bytedance.livesdk.preview.widgets;

import X.C05GZ;
import X.C0UPZ;
import X.C0ZMQ;
import X.C0ZND;
import X.C0ZO6;
import X.C0ZOA;
import X.C0ZOO;
import X.C0ZP4;
import X.C0ZP5;
import X.C0ZTC;
import X.C0ZUR;
import X.C0ZUT;
import X.C0ZUV;
import X.C0ZV0;
import X.C0ZV2;
import X.C0ZV4;
import X.C0ZV5;
import X.C0ZV8;
import X.C0ZVG;
import X.C0ZZ2;
import X.C172000eZ;
import X.C173000ej;
import X.C1EWD;
import X.C1EWF;
import X.C209200kZ;
import X.C2134008Hn;
import X.C506960Jnf;
import X.C632940OlN;
import X.C902900ZNl;
import X.C902910ZNm;
import X.C903530ZPw;
import X.C903750ZQs;
import X.C904730ZUm;
import X.C904740ZUn;
import X.C904820ZUv;
import X.C904840ZUx;
import X.C904920ZVf;
import X.C907960Zct;
import X.C908540Zdp;
import X.C920120ZwV;
import X.C926970a7Y;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import X.InterfaceC902100ZKj;
import X.InterfaceC902890ZNk;
import X.InterfaceC903120ZOh;
import X.InterfaceC903780ZQv;
import X.InterfaceC903910ZRi;
import X.InterfaceC904770ZUq;
import X.InterfaceC904790ZUs;
import X.InterfaceC904800ZUt;
import X.InterfaceC904850ZUy;
import X.InterfaceC904860ZUz;
import X.InterfaceC912590ZkM;
import X.InterfaceC920150ZwY;
import X.InterfaceC925600a5L;
import X.InterfaceC927730a8m;
import X.SurfaceHolderCallbackC904670ZUg;
import Y.AConsumerS109S0100000_22;
import Y.AObjectS126S0300000_22;
import Y.AObjectS160S0100000_22;
import Y.AObjectS502S0100000_22;
import Y.AObjectS78S0200000_22;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.live.player.api.IPlayerFeature;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.message.wrds.PreviewSyncDataType;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.PicoInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener;
import com.bytedance.android.livesdkapi.model.PlayerExtraRenderInfo;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.livesdk.experiment.CheckAbnormalSurfaceViewCaseSwitchFix;
import com.bytedance.livesdk.experiment.LivePreviewRebindRenderViewFixOpt;
import com.bytedance.livesdk.experiment.LivePreviewSurfaceCheckConfigExp;
import com.bytedance.livesdk.experiment.LivePreviewSurfaceViewCheckAbnormalHeightOpt;
import com.bytedance.livesdk.experiment.LivePreviewSurfaceViewCheckAbnormalHeightOpt13;
import com.bytedance.livesdk.experiment.LivePreviewSurfaceViewCheckAbnormalVisibleOpt;
import com.bytedance.livesdk.experiment.LivePreviewSurfaceViewFirstFrameCacheOpt;
import com.bytedance.livesdk.experiment.LivePreviewSurfaceviewHeightOpt;
import com.bytedance.livesdk.experiment.LivePreviewSurfaceviewHeightOptV2;
import com.bytedance.livesdk.experiment.LivePreviewSurfaceviewScrollingShowOpt;
import com.bytedance.livesdk.impl.VrPerviewEffectInitilizer;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.livesdk.preview.widgets.AbsPlayerWidget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.wormhole.WormholePreview;
import com.ss.android.ugc.aweme.live.util.VrPreviewUtils;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS245S0300000_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public abstract class AbsPlayerWidget extends VHWidget implements InterfaceC927730a8m {

    /* renamed from: X, reason: collision with root package name */
    public static final boolean f7906X;
    public boolean B;
    public boolean C;
    public LiveRequest D;
    public int F;
    public boolean G;
    public long I;
    public C0ZVG M;
    public boolean P;
    public final C0ZMQ R;
    public final AObjectS502S0100000_22 S;
    public final SurfaceHolderCallbackC904670ZUg T;
    public final Lazy U;
    public final Lazy V;
    public final Lazy W;
    public Room o;
    public Aweme p;
    public boolean q;
    public Disposable r;
    public Rect s;

    /* renamed from: t, reason: collision with root package name */
    public LivePlayerView f7909t;
    public ILivePlayerClient u;
    public ILivePlayerPosition v;
    public ILivePlayerLayoutManager w;
    public VrPerviewEffectInitilizer x;
    public long z;
    public String y = "";
    public boolean A = true;
    public long E = -1;
    public final AbsPlayerWidget$appStateListener$1 H = new ActivityStack.OnAppBackGroundListener() { // from class: com.bytedance.livesdk.preview.widgets.AbsPlayerWidget$appStateListener$1
        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppForeground() {
        }

        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppBackground() {
            IRenderView renderView;
            View selfView;
            final AbsPlayerWidget absPlayerWidget = this.a;
            final ILivePlayerClient iLivePlayerClient = absPlayerWidget.u;
            if (iLivePlayerClient != null && absPlayerWidget.Q > 0 && (renderView = iLivePlayerClient.getRenderView()) != null && (selfView = renderView.getSelfView()) != null) {
                TimonTransmit.android_view_View_postDelayed(selfView, new Runnable() { // from class: com.bytedance.livesdk.preview.widgets.AbsPlayerWidget$appStateListener$1$onAppBackground$1$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0ZP5 c0zp5Ni;
                        String strLIZ;
                        C903530ZPw c903530ZPwContext;
                        C0ZP4 c0zp4;
                        Room room = absPlayerWidget.o;
                        if (room == null || (c0zp5Ni = AbsPlayerWidget.Ni(room)) == null) {
                            LivePlayerScene.LIZ.getClass();
                            c0zp5Ni = LivePlayerScene.LJIIIZ;
                        }
                        ILivePlayerClient iLivePlayerClient2 = absPlayerWidget.u;
                        if (iLivePlayerClient2 != null && iLivePlayerClient2.isPlaying()) {
                            String str = c0zp5Ni.LIZJ;
                            ILivePlayerClient iLivePlayerClient3 = absPlayerWidget.u;
                            if (iLivePlayerClient3 == null || (c903530ZPwContext = iLivePlayerClient3.context()) == null || (c0zp4 = c903530ZPwContext.LIZJ) == null || (strLIZ = c0zp4.LIZ()) == null) {
                                strLIZ = "";
                            }
                            if (Intrinsics.areEqual(str, strLIZ) && ActivityStack.isAppBackGround() && !absPlayerWidget.mj()) {
                                absPlayerWidget.xg("background force close");
                                ILivePlayerClient iLivePlayerClient4 = absPlayerWidget.u;
                                if (iLivePlayerClient4 != null) {
                                    iLivePlayerClient4.release();
                                }
                                C1EWF.LIZIZ(4, FunctoolsKt.LIZIZ(iLivePlayerClient), "background force close client");
                                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(null), 3, null);
                            }
                        }
                    }

                    @DebugMetadata(c = "com.bytedance.livesdk.preview.widgets.AbsPlayerWidget$appStateListener$1$onAppBackground$1$1$1", f = "AbsPlayerWidget.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    /* renamed from: com.bytedance.livesdk.preview.widgets.AbsPlayerWidget$appStateListener$1$onAppBackground$1$1$1, reason: invalid class name */
                    /* loaded from: classes45.dex */
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        public int label;

                        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label == 0) {
                                ResultKt.throwOnFailure(obj);
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "preview_check");
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("ttliveplayer_livesdk_live_background_check_process", eventMapBuilderNewBuilder.builder(), "com.bytedance.livesdk.preview.widgets.AbsPlayerWidget", "com.bytedance.livesdk.preview.widgets.AbsPlayerWidget$appStateListener$1$onAppBackground$1$1$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
                                return Unit.INSTANCE;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                }, absPlayerWidget.Q);
            }
        }
    };

    /* renamed from: J, reason: collision with root package name */
    public final C902910ZNm f7907J = new OnMessageListener() { // from class: X.0ZNm
        @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
        public final void onMessage(IMessage iMessage) {
            if (iMessage instanceof C1871207El) {
                String strLIZIZ = FunctoolsKt.LIZIZ(this);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceiveWRDS, message = ");
                C1871207El c1871207El = (C1871207El) iMessage;
                sb.append(c1871207El.LJIILJJIL());
                C0ZZ2.LJII(strLIZIZ, StringBuilderCache.release(sb));
                Room room = this.a.o;
                if (room != null) {
                    long id = room.getId();
                    Room room2 = this.a.o;
                    if (room2 != null) {
                        long streamId = room2.getStreamId();
                        ILivePlayerClient iLivePlayerClient = this.a.u;
                        if (iLivePlayerClient != null) {
                            iLivePlayerClient.handleControlMessage(c1871207El.LJIILJJIL(), id, streamId);
                        }
                    }
                }
            }
        }
    };
    public final C0ZND K = new OnWRDSDataUpdateListener() { // from class: X.0ZND
        public OnRoomDataSyncListener a;

        @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
        public final OnRoomDataSyncListener getDataSyncListener() {
            return this.a;
        }

        @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
        public final void setDataSyncListener(OnRoomDataSyncListener onRoomDataSyncListener) {
            this.a = onRoomDataSyncListener;
        }

        @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
        public final void LIZLLL(Object obj, String syncKey) {
            C2494809jL c2494809jL;
            LivePlayerView livePlayerView;
            InterfaceC902100ZKj liveStatusController;
            InterfaceC902100ZKj liveStatusController2;
            IPlayerLogger iPlayerLoggerLogger;
            Intrinsics.checkNotNullParameter(syncKey, "syncKey");
            if (Intrinsics.areEqual(syncKey, "PreviewControlSyncData") && (obj instanceof C2494809jL) && (c2494809jL = (C2494809jL) obj) != null) {
                ILivePlayerClient iLivePlayerClient = this.b.u;
                if (iLivePlayerClient != null && (iPlayerLoggerLogger = iLivePlayerClient.logger()) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onReceiveWRDS,  data = ");
                    sb.append(c2494809jL);
                    iPlayerLoggerLogger.logPlayerView(StringBuilderCache.release(sb), null, true);
                }
                AbsPlayerWidget absPlayerWidget = this.b;
                long j = c2494809jL.b;
                absPlayerWidget.E = j;
                if (j == 1) {
                    LivePlayerView livePlayerView2 = absPlayerWidget.f7909t;
                    if (livePlayerView2 != null && (liveStatusController2 = livePlayerView2.getLiveStatusController()) != null) {
                        liveStatusController2.LIZIZ("pause");
                        return;
                    }
                    return;
                }
                if (j != 2 || (livePlayerView = absPlayerWidget.f7909t) == null || (liveStatusController = livePlayerView.getLiveStatusController()) == null) {
                    return;
                }
                liveStatusController.LIZLLL();
            }
        }
    };
    public final int L = 2;
    public final C0ZUV N = new C0ZUV("", "", null, 12);

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f7908O = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(631));
    public long Q = -1;

    public void Ai(LiveRequest.Builder request) {
        Intrinsics.checkNotNullParameter(request, "request");
    }

    public boolean Fj() {
        return true;
    }

    public String Ki(String streamData, String resolution) {
        Intrinsics.checkNotNullParameter(streamData, "streamData");
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        return resolution;
    }

    public C0ZV4 Mi() {
        return null;
    }

    public InterfaceC904770ZUq Pi() {
        return null;
    }

    public InterfaceC904850ZUy Qi() {
        return null;
    }

    public C0ZV0 Ri() {
        return null;
    }

    public InterfaceC904800ZUt Si() {
        return null;
    }

    public InterfaceC904860ZUz Ti() {
        return null;
    }

    public InterfaceC904790ZUs Ui() {
        return null;
    }

    public int Xi(String triggerType) {
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        return 0;
    }

    public int aj() {
        return -1;
    }

    public C904920ZVf bj() {
        return null;
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "AbsPlayerWidget";
    }

    public abstract void hj();

    public void jj() {
    }

    public void lj(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
    }

    public boolean nj() {
        return false;
    }

    public boolean oj() {
        return false;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public abstract void tj(Room room, String str, String str2);

    public abstract void ui(String str);

    public abstract void vj(Map<String, String> map);

    public boolean wi() {
        return false;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.geb;
    }

    public C0ZUV Zi() {
        return this.N;
    }

    public int gj() {
        return this.L;
    }

    public HashMap<String, String> Wi() {
        return new HashMap<>();
    }

    public String Yi() {
        return Zi().LIZ;
    }

    public final boolean isVisible() {
        if (!this.C && !this.B) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public void unLoad() {
        super.unLoad();
        Zh();
        ILivePlayerLayoutManager iLivePlayerLayoutManager = this.w;
        if (iLivePlayerLayoutManager != null) {
            iLivePlayerLayoutManager.reset();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void wh() {
        C2134008Hn c2134008Hn;
        this.j = false;
        C0ZVG c0zvg = this.M;
        if (c0zvg != null && (c2134008Hn = c0zvg.f) != null) {
            c2134008Hn.LIZJ();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void xh() {
        C2134008Hn c2134008Hn;
        super.xh();
        C0ZVG c0zvg = this.M;
        if (c0zvg != null && (c2134008Hn = c0zvg.f) != null) {
            c2134008Hn.LIZIZ();
        }
    }

    static {
        Boolean value = C904840ZUx.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        f7906X = value.booleanValue();
    }

    public static boolean Ci() {
        Boolean bool;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (bool = (Boolean) liveService.getLiveSettingValue("player_preview_control_use_wrds", Boolean.FALSE)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void Ii() {
        if (this.B) {
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            ILivePlayerClient iLivePlayerClient = this.u;
            if (iLivePlayerClient != null) {
                iLivePlayerClient.unmute("AbsPlayerWidget.firstPlay");
                return;
            }
            return;
        }
        ILivePlayerClient iLivePlayerClient2 = this.u;
        if (iLivePlayerClient2 == null) {
            return;
        }
        iLivePlayerClient2.mute("AbsPlayerWidget.firstPlay");
    }

    public boolean mj() {
        C920120ZwV c920120ZwV;
        boolean z = C926970a7Y.LIZ;
        VHPreviewContext vHPreviewContextEh = Eh();
        if (vHPreviewContextEh instanceof C920120ZwV) {
            c920120ZwV = (C920120ZwV) vHPreviewContextEh;
        } else {
            c920120ZwV = null;
        }
        if (C926970a7Y.LIZ(c920120ZwV) && Eh().N) {
            return true;
        }
        return false;
    }

    public final boolean pj() {
        C0UPZ c0upz = (C0UPZ) Eh().F.getValue();
        if (c0upz == null || !c0upz.LIZ) {
            return false;
        }
        return true;
    }

    public final boolean qj() {
        View selfView;
        IRenderView renderView;
        LivePlayerView livePlayerView = this.f7909t;
        if (livePlayerView != null && (renderView = livePlayerView.getRenderView()) != null) {
            selfView = renderView.getSelfView();
        } else {
            selfView = null;
        }
        return selfView instanceof SurfaceView;
    }

    public static int ej() {
        LiveData factor;
        Integer num;
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService == null || (factor = iStrategyService.getFactor("vr_stream_downgrade_level", (String) 0, false, true)) == null || (num = (Integer) factor.getValue()) == null) {
            return 0;
        }
        return num.intValue();
    }

    public final boolean Jj() {
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        if (LivePreviewSurfaceViewFirstFrameCacheOpt.LIZ()) {
            ILivePlayerClient iLivePlayerClient = this.u;
            if (iLivePlayerClient == null || (eventHub = iLivePlayerClient.getEventHub()) == null || (firstFrame = eventHub.getFirstFrame()) == null) {
                return false;
            }
            return Intrinsics.areEqual(firstFrame.getValue(), Boolean.TRUE);
        }
        ILivePlayerClient iLivePlayerClient2 = this.u;
        if (iLivePlayerClient2 == null || !iLivePlayerClient2.isPlaying()) {
            return false;
        }
        return true;
    }

    public void xj() {
        boolean z;
        InterfaceC1616790s4A<Unit> interfaceC1616790s4ACl1;
        C0ZVG c0zvg = this.M;
        if (c0zvg != null && (interfaceC1616790s4ACl1 = c0zvg.cl1()) != null) {
            interfaceC1616790s4ACl1.LIZ(Unit.INSTANCE);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbsPlayerWidget  onStream()  ");
        C0ZVG c0zvg2 = this.M;
        if (c0zvg2 != null && c0zvg2.cl1() != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(' ');
        C1EWD.LIZJ(4, "DetailPreviewLive_", StringBuilderCache.release(sb));
    }

    public final boolean Di() {
        LiveRequest liveRequestVi;
        Long lValueOf;
        LiveRequest liveRequest;
        LivePlayerView livePlayerView = this.f7909t;
        if (livePlayerView != null) {
            livePlayerView.directRunningDelayStopOrRelease();
        }
        if (!this.B) {
            return false;
        }
        ILivePlayerClient iLivePlayerClient = this.u;
        if ((iLivePlayerClient != null && iLivePlayerClient.isPlaying()) || !Eh().ql1().getValue().booleanValue() || cj(this.o) == null || (liveRequestVi = vi("live_back_pre_pull")) == null) {
            return false;
        }
        ILivePlayerClient iLivePlayerClient2 = this.u;
        if (iLivePlayerClient2 != null) {
            iLivePlayerClient2.stream(liveRequestVi, new ALambdaS906S0100000_22(this, 279));
        }
        ILivePlayerClient iLivePlayerClient3 = this.u;
        if (iLivePlayerClient3 != null && (liveRequest = iLivePlayerClient3.getLiveRequest()) != null) {
            liveRequest.LJJIJL = true;
        }
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterPrePull：room_id:");
        Room room = this.o;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        C1EWF.LIZIZ(4, strLIZIZ, StringBuilderCache.release(sb));
        return true;
    }

    public final int Li() {
        Room room;
        InterfaceC903120ZOh interfaceC903120ZOhMultiRenderController;
        Room room2 = this.o;
        if ((room2 != null && room2.isCompoundScene()) || (((room = this.o) != null && room.isVrRoom()) || C907960Zct.LIZJ(this.o))) {
            return 1;
        }
        ILivePlayerClient iLivePlayerClient = this.u;
        if (iLivePlayerClient != null && (interfaceC903120ZOhMultiRenderController = iLivePlayerClient.multiRenderController()) != null && interfaceC903120ZOhMultiRenderController.isEnable()) {
            return 1;
        }
        if (!((Boolean) this.V.getValue()).booleanValue()) {
            return 0;
        }
        return 2;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.livesdk.preview.widgets.AbsPlayerWidget$appStateListener$1] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0ZUg] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0ZNm] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0ZND] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0ZMQ] */
    public AbsPlayerWidget() {
        final WeakReference weakReference = new WeakReference(this);
        this.R = new Function0<Pair<? extends Integer, ? extends String>>(weakReference) { // from class: X.0ZMQ
            public final WeakReference<AbsPlayerWidget> a;

            @Override // kotlin.jvm.functions.Function0
            public final Pair<? extends Integer, ? extends String> invoke() {
                C0ZP4 c0zp4;
                boolean z;
                boolean z2;
                boolean z3;
                C903530ZPw c903530ZPwContext;
                C903750ZQs config;
                AbsPlayerWidget absPlayerWidget = this.a.get();
                int i = 0;
                if (absPlayerWidget != null) {
                    C1EWF.LIZIZ(6, FunctoolsKt.LIZIZ(absPlayerWidget), "预览流onMuteAudioDetected");
                    LivePlayerView livePlayerView = absPlayerWidget.f7909t;
                    C0ZP4 c0zp42 = null;
                    if (livePlayerView != null && (config = livePlayerView.getConfig()) != null) {
                        c0zp4 = config.LIZ;
                    } else {
                        c0zp4 = null;
                    }
                    ILivePlayerClient iLivePlayerClient = absPlayerWidget.u;
                    if (iLivePlayerClient != null && (c903530ZPwContext = iLivePlayerClient.context()) != null) {
                        c0zp42 = c903530ZPwContext.LIZJ;
                    }
                    boolean zAreEqual = Intrinsics.areEqual(c0zp4, c0zp42);
                    ILivePlayerClient iLivePlayerClient2 = absPlayerWidget.u;
                    if (iLivePlayerClient2 != null && iLivePlayerClient2.isMute()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ILivePlayerClient iLivePlayerClient3 = absPlayerWidget.u;
                    if (iLivePlayerClient3 != null && iLivePlayerClient3.isPlaying()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (absPlayerWidget.j && !absPlayerWidget.G && absPlayerWidget.C) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (zAreEqual && z2 && z && z3) {
                        C1EWF.LIZIZ(6, FunctoolsKt.LIZIZ(absPlayerWidget), "预览流业务侧判断为异常静音");
                        i = 1;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sameScene:");
                    sb.append(zAreEqual);
                    sb.append(",isPlaying:");
                    sb.append(z2);
                    sb.append(",isMute:");
                    sb.append(z);
                    sb.append(",isWidgetValid:");
                    sb.append(z3);
                    return new Pair<>(Integer.valueOf(i), StringBuilderCache.release(sb));
                }
                return new Pair<>(0, "");
            }

            {
                Intrinsics.checkNotNullParameter(weakReference, "widget");
                this.a = weakReference;
            }
        };
        this.S = new AObjectS502S0100000_22(this, 1);
        this.T = new SurfaceHolder.Callback() { // from class: X.0ZUg
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder surfaceHolder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(surfaceHolder);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                AbsPlayerWidget absPlayerWidget = this.a;
                absPlayerWidget.P = false;
                absPlayerWidget.s = null;
                ILivePlayerClient iLivePlayerClient = absPlayerWidget.u;
                if ((iLivePlayerClient != null && iLivePlayerClient.isPlaying() && !this.a.Eh().l) || this.a.mj()) {
                    return;
                }
                this.a.xg("surfaceDestroyed");
            }

            public final void LIZ(SurfaceHolder holder) {
                LivePlayerView livePlayerView;
                IRenderView renderView;
                View selfView;
                Intrinsics.checkNotNullParameter(holder, "holder");
                final AbsPlayerWidget absPlayerWidget = this.a;
                absPlayerWidget.getClass();
                if (C209200kZ.LIZ && Build.VERSION.SDK_INT >= 33) {
                    if ((((Boolean) LivePreviewSurfaceViewCheckAbnormalHeightOpt13.LIZ.getValue()).booleanValue() && absPlayerWidget.C) || absPlayerWidget.B || (livePlayerView = absPlayerWidget.f7909t) == null || (renderView = livePlayerView.getRenderView()) == null || (selfView = renderView.getSelfView()) == null) {
                        return;
                    }
                    TimonTransmit.android_view_View_postDelayed(selfView, new Runnable() { // from class: X.0ZUu
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws IllegalAccessException, SecurityException, IllegalArgumentException {
                            AbsPlayerWidget absPlayerWidget2 = absPlayerWidget;
                            if (!absPlayerWidget2.B) {
                                absPlayerWidget2.yi("Android13", true);
                            }
                        }
                    }, 100L);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
                LivePlayerView livePlayerView;
                IRenderView renderView;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (LivePreviewSurfaceviewHeightOpt.LIZ() && (livePlayerView = this.a.f7909t) != null && (renderView = livePlayerView.getRenderView()) != null && (renderView instanceof SurfaceRenderView)) {
                    this.a.zi((SurfaceRenderView) renderView);
                }
            }
        };
        this.U = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(630));
        this.V = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(629));
        this.W = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 487));
    }

    public final boolean Gi() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ILivePlayerClient iLivePlayerClient;
        LiveRequest liveRequest;
        IPlayerLogger iPlayerLoggerLogger;
        InterfaceC903910ZRi interfaceC903910ZRiAppLog;
        ILivePlayerClient iLivePlayerClient2;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Lifecycle.State currentState;
        LivePlayerView livePlayerView = this.f7909t;
        if (livePlayerView != null) {
            livePlayerView.directRunningDelayStopOrRelease();
        }
        if (this.C || this.B || (((iLivePlayerClient = this.u) != null && iLivePlayerClient.isPlaying()) || !Eh().ql1().getValue().booleanValue() || cj(this.o) == null)) {
            return false;
        }
        if (f7906X) {
            Object obj = this.context;
            if ((obj instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) obj) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null && (currentState = lifecycle.getCurrentState()) != null && !currentState.isAtLeast(Lifecycle.State.RESUMED)) {
                return false;
            }
        }
        LiveRequest liveRequestVi = vi("wormhole");
        if (liveRequestVi == null) {
            return false;
        }
        Room room = this.o;
        if (room != null && room.isMergeVSRoom() && (iLivePlayerClient2 = this.u) != null) {
            iLivePlayerClient2.registerPlayerFeature(IPlayerFeature.LIZ.featureIntValue("is_vs", 1, 1));
        }
        ILivePlayerClient iLivePlayerClient3 = this.u;
        if (iLivePlayerClient3 != null && (iPlayerLoggerLogger = iLivePlayerClient3.logger()) != null && (interfaceC903910ZRiAppLog = iPlayerLoggerLogger.appLog()) != null) {
            interfaceC903910ZRiAppLog.LJIIL(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("resolution_strategy", Hh())));
        }
        ILivePlayerClient iLivePlayerClient4 = this.u;
        if (iLivePlayerClient4 != null) {
            iLivePlayerClient4.stream(liveRequestVi, new ALambdaS906S0100000_22(this, 280));
        }
        InterfaceC904860ZUz interfaceC904860ZUzTi = Ti();
        if (interfaceC904860ZUzTi != null) {
            interfaceC904860ZUzTi.LIZJ(this.o, this.u);
        }
        InterfaceC904800ZUt interfaceC904800ZUtSi = Si();
        if (interfaceC904800ZUtSi != null) {
            interfaceC904800ZUtSi.LIZJ(this.o, this.u);
        }
        ILivePlayerClient iLivePlayerClient5 = this.u;
        if (iLivePlayerClient5 != null && (liveRequest = iLivePlayerClient5.getLiveRequest()) != null) {
            liveRequest.LJJIJL = true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ij() {
        /*
            r5 = this;
            com.bytedance.android.livesdkapi.service.ILiveService r2 = com.bytedance.android.livesdkapi.TTLiveService.getLiveService()
            if (r2 == 0) goto L90
            java.lang.String r1 = "live_add_base_resolution_fps_feature"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r1 = r2.getLiveSettingValue(r1, r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L90
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r5.o
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = dj(r0)
            if (r0 == 0) goto L91
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData r0 = r0.getLiveCoreSDKData()
            if (r0 == 0) goto L91
            java.util.List r0 = r0.getQualityList()
            if (r0 == 0) goto L91
            java.util.Iterator r4 = r0.iterator()
        L2e:
            boolean r0 = r4.hasNext()
            r3 = 0
            if (r0 == 0) goto L4d
            java.lang.Object r2 = r4.next()
            r0 = r2
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality r0 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r0
            java.lang.String r1 = r0.sdkKey
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = r5.u
            if (r0 == 0) goto L46
            java.lang.String r3 = r0.getCurrentResolution()
        L46:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r0 == 0) goto L2e
            r3 = r2
        L4d:
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality r3 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r3
            if (r3 == 0) goto L91
            int r4 = r3.fps
        L53:
            com.bytedance.android.livesdkapi.service.ILiveService r0 = com.bytedance.android.livesdkapi.TTLiveService.getLiveService()
            if (r0 == 0) goto L78
            X.0ZNk r0 = r0.getFeatureOuterService()
            if (r0 == 0) goto L78
            X.0ZNl r0 = (X.C902900ZNl) r0
            com.bytedance.android.live.feature.api.IFeatureService r0 = r0.LIZ()
            if (r0 == 0) goto L78
            X.0ZkM r3 = r0.getFeatureManager()
            if (r3 == 0) goto L78
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            com.bytedance.android.live.feature.api.FeatureType r1 = com.bytedance.android.live.feature.api.FeatureType.MONITOR
            java.lang.String r0 = "current_resolution_base_fps"
            r3.LJIILL(r0, r2, r1)
        L78:
            java.lang.String r2 = com.ss.android.ugc.aweme.profile.FunctoolsKt.LIZIZ(r5)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ResolutionFPs:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 4
            X.C1EWF.LIZIZ(r0, r2, r1)
        L90:
            return
        L91:
            r4 = -1
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.livesdk.preview.widgets.AbsPlayerWidget.Ij():void");
    }

    public final boolean Kj() {
        boolean z;
        IRenderView renderView;
        IRenderView renderView2;
        LivePlayerView livePlayerView;
        Room room;
        C903530ZPw c903530ZPwContext;
        LivePlayerView livePlayerView2;
        IRenderView renderView3;
        ILivePlayerClient iLivePlayerClient;
        ILivePlayerClient iLivePlayerClient2;
        C903530ZPw c903530ZPwContext2;
        LivePlayerView livePlayerView3 = this.f7909t;
        if (livePlayerView3 != null && livePlayerView3.getParent() != null) {
            z = false;
        } else {
            z = true;
        }
        if (!(this instanceof C0ZUT) && (iLivePlayerClient2 = this.u) != null && (c903530ZPwContext2 = iLivePlayerClient2.context()) != null && c903530ZPwContext2.LIZ()) {
            z = true;
        }
        if (!nj()) {
            z = true;
        }
        Long lValueOf = null;
        if (!z) {
            LivePlayerView livePlayerView4 = this.f7909t;
            if (livePlayerView4 != null) {
                renderView = livePlayerView4.getRenderView();
            } else {
                renderView = null;
            }
            ILivePlayerClient iLivePlayerClient3 = this.u;
            if (iLivePlayerClient3 != null) {
                renderView2 = iLivePlayerClient3.getRenderView();
            } else {
                renderView2 = null;
            }
            if (!Intrinsics.areEqual(renderView, renderView2) && (livePlayerView2 = this.f7909t) != null && (renderView3 = livePlayerView2.getRenderView()) != null && (iLivePlayerClient = this.u) != null) {
                iLivePlayerClient.bindRenderView(renderView3);
            }
            LivePlayerView livePlayerView5 = this.f7909t;
            if ((livePlayerView5 == null || livePlayerView5.getVisibility() != 0) && (livePlayerView = this.f7909t) != null) {
                livePlayerView.setVisibility(0);
            }
            if (C173000ej.LIZ && (room = this.o) != null) {
                C1EWF.LIZIZ(4, FunctoolsKt.LIZIZ(this), "player client update scene manual");
                ILivePlayerClient iLivePlayerClient4 = this.u;
                if (iLivePlayerClient4 != null && (c903530ZPwContext = iLivePlayerClient4.context()) != null) {
                    c903530ZPwContext.LIZIZ(Ni(room));
                }
            }
        }
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("player_view_reuse:");
        sb.append(!z);
        sb.append("，room_id:");
        Room room2 = this.o;
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        }
        sb.append(lValueOf);
        C1EWF.LIZIZ(3, strLIZIZ, StringBuilderCache.release(sb));
        return z;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public void Wh() {
        Observable<Boolean> observableOnValueChanged;
        LivePlayerView livePlayerView;
        IRenderView renderView;
        super.Wh();
        Disposable disposableSubscribe = Eh().il1().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 281), 122));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
        Disposable disposableSubscribe2 = Eh().ql1().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 282), 122));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        autoDispose(disposableSubscribe2);
        ViewGroup viewGroup = null;
        if (LivePreviewSurfaceviewHeightOpt.LIZ() && (livePlayerView = this.f7909t) != null && (renderView = livePlayerView.getRenderView()) != null && (renderView instanceof SurfaceRenderView)) {
            VHPreviewContext vHPreviewContextEh = Eh();
            Disposable disposableSubscribe3 = ((InterfaceC1616790s4A) vHPreviewContextEh.g1.LIZ(vHPreviewContextEh, VHPreviewContext.H1[6])).onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, (SurfaceRenderView) renderView, 59), 122));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
            autoDispose(disposableSubscribe3);
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNl1 = Eh().nl1();
        if (interfaceC1162204ZtNl1 != null && (observableOnValueChanged = interfaceC1162204ZtNl1.onValueChanged()) != null) {
            observableOnValueChanged.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 283), 122));
        }
        C0ZVG c0zvg = (C0ZVG) Nh(C0ZVG.class);
        this.M = c0zvg;
        if (c0zvg != null) {
            c0zvg.e = this.containerView;
            ViewGroup viewGroup2 = this.containerView;
            if (viewGroup2 instanceof ViewGroup) {
                viewGroup = viewGroup2;
            }
            c0zvg.f = new C2134008Hn(viewGroup);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void gi() {
        /*
            r8 = this;
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = r8.u
            java.lang.String r3 = "onViewHolderSelect"
            if (r0 == 0) goto L9
            r0.callLog(r3)
        L9:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r8.y
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r8.y = r0
            r1 = 1
            r8.B = r1
            kotlin.Lazy r0 = com.bytedance.livesdk.experiment.LivePreviewSurfaceViewRecoveryTimeAdd.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2 = 0
            if (r0 == 0) goto Lc5
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = r8.u
            if (r0 == 0) goto L49
            com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub r0 = r0.getEventHub()
            if (r0 == 0) goto L49
            androidx.lifecycle.MutableLiveData r0 = r0.getFirstFrame()
            if (r0 == 0) goto L49
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L53
        L49:
            boolean r0 = r8.P
            if (r0 == 0) goto L56
            boolean r0 = com.bytedance.livesdk.experiment.LivePreviewSurfaceViewFirstFrameCacheOpt.LIZ()
            if (r0 == 0) goto L56
        L53:
            r8.Z7(r3, r2)
        L56:
            super.gi()
            X.0ZV3 r0 = X.C904830ZUw.LIZ
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto L71
            kotlin.Lazy r0 = r8.W
            java.lang.Object r0 = r0.getValue()
            X.0ZV7 r0 = (X.C0ZV7) r0
            if (r0 == 0) goto La9
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto La9
        L71:
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = r8.Eh()
            androidx.fragment.app.Fragment r0 = r0.z
            if (r0 == 0) goto La9
            boolean r0 = r0.isResumed()
            if (r0 != 0) goto La9
        L7f:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "room_id:"
            r2.append(r0)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r8.o
            if (r0 == 0) goto La7
            long r0 = r0.getId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L94:
            r2.append(r0)
            java.lang.String r0 = " onViewHolderSelect"
            r2.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r1 = 4
            java.lang.String r0 = "PreviewPlayer"
            X.C1EWF.LIZIZ(r1, r0, r2)
            return
        La7:
            r0 = 0
            goto L94
        La9:
            X.0Aka r0 = X.C275730Aka.LIZ
            java.lang.Object r0 = r0.getValue()
            X.0Akx r0 = (X.C275960Akx) r0
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r1 = r8.u
            if (r1 == 0) goto L7f
            boolean r2 = r0.LIZ
            float r3 = r0.LIZIZ
            float r4 = r0.LIZJ
            int r5 = r0.LIZLLL
            java.lang.String r6 = r0.LJFF
            boolean r7 = r0.LJ
            r1.unmuteWithFade(r2, r3, r4, r5, r6, r7)
            goto L7f
        Lc5:
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = r8.u
            if (r0 == 0) goto L49
            boolean r0 = r0.isPlaying()
            if (r0 != r1) goto L49
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.livesdk.preview.widgets.AbsPlayerWidget.gi():void");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        ILivePlayerClient iLivePlayerClient;
        IPlayerLogger iPlayerLoggerLogger;
        InterfaceC903910ZRi interfaceC903910ZRiAppLog;
        Boolean value;
        int iHashCode;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        ILivePlayerClient iLivePlayerClient2;
        IRoomEventHub eventHub2;
        MutableLiveData<Boolean> firstFrame2;
        Disposable disposable = this.r;
        if (disposable != null) {
            disposable.dispose();
        }
        Long lValueOf = null;
        this.r = null;
        xg("onViewHolderUnSelect");
        super.hi();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.y);
        sb.append("onViewHolderUnSelect");
        this.y = StringBuilderCache.release(sb);
        ILivePlayerClient iLivePlayerClient3 = this.u;
        if (iLivePlayerClient3 != null) {
            iLivePlayerClient3.callLog("onViewHolderUnSelect");
        }
        if ((!this.q || ((iLivePlayerClient2 = this.u) != null && (eventHub2 = iLivePlayerClient2.getEventHub()) != null && (firstFrame2 = eventHub2.getFirstFrame()) != null && Intrinsics.areEqual(firstFrame2.getValue(), Boolean.FALSE))) && (iLivePlayerClient = this.u) != null && (iPlayerLoggerLogger = iLivePlayerClient.logger()) != null && (interfaceC903910ZRiAppLog = iPlayerLoggerLogger.appLog()) != null) {
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("error_code", "5");
            pairArr[1] = TuplesKt.to("isstart", String.valueOf(this.q));
            pairArr[2] = TuplesKt.to("error_msg", this.y);
            ILivePlayerClient iLivePlayerClient4 = this.u;
            if (iLivePlayerClient4 != null && (eventHub = iLivePlayerClient4.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null) {
                value = firstFrame.getValue();
            } else {
                value = null;
            }
            pairArr[3] = TuplesKt.to("isFirstFrame", String.valueOf(value));
            ILivePlayerClient iLivePlayerClient5 = this.u;
            if (iLivePlayerClient5 != null) {
                iHashCode = iLivePlayerClient5.hashCode();
            } else {
                iHashCode = 0;
            }
            pairArr[4] = TuplesKt.to("life_event", C0ZZ2.LJFF(iHashCode));
            interfaceC903910ZRiAppLog.LJIIIIZZ("livesdk_abs_player_widget_room_error", MapsKt__MapsKt.mutableMapOf(pairArr), null);
        }
        this.B = false;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("room_id:");
        Room room = this.o;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        }
        sb2.append(lValueOf);
        sb2.append(" onViewHolderUnSelect");
        C1EWF.LIZIZ(4, "PreviewPlayer", StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public void ti() {
        ViewParent parent;
        String livePlayerState;
        Context context;
        ViewGroup viewGroup;
        Aj(true);
        this.y = "";
        Long lValueOf = null;
        this.p = null;
        this.o = null;
        this.q = false;
        this.B = false;
        this.E = -1L;
        InterfaceC904790ZUs interfaceC904790ZUsUi = Ui();
        if (interfaceC904790ZUsUi != null) {
            interfaceC904790ZUsUi.onDestroy();
        }
        C0ZV0 c0zv0Ri = Ri();
        if (c0zv0Ri != null) {
            c0zv0Ri.onDestroy();
        }
        InterfaceC904850ZUy interfaceC904850ZUyQi = Qi();
        if (interfaceC904850ZUyQi != null) {
            interfaceC904850ZUyQi.onDestroy();
        }
        InterfaceC904770ZUq interfaceC904770ZUqPi = Pi();
        if (interfaceC904770ZUqPi != null) {
            interfaceC904770ZUqPi.onUnBind();
        }
        LivePlayerView livePlayerView = this.f7909t;
        if (livePlayerView != null) {
            livePlayerView.setVisibility(8);
        }
        LivePlayerView livePlayerView2 = this.f7909t;
        if (livePlayerView2 != null) {
            parent = livePlayerView2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.f7909t);
        }
        if (Ci()) {
            qi(PreviewSyncDataType.PREVIEW_CONTROL_SYNC_DATA, this.K);
        }
        C0ZVG c0zvg = this.M;
        if (c0zvg != null) {
            c0zvg.d = null;
        }
        if (C904820ZUv.LIZ.LIZ()) {
            ILivePlayerClient iLivePlayerClient = this.u;
            if (iLivePlayerClient != null) {
                livePlayerState = iLivePlayerClient.getLivePlayerState();
            } else {
                livePlayerState = null;
            }
            if (Intrinsics.areEqual(livePlayerState, "PREPARING") && (context = this.context) != null) {
                LivePlayerView livePlayerView3 = this.f7909t;
                if (livePlayerView3 != null) {
                    livePlayerView3.release();
                } else {
                    ILivePlayerClient iLivePlayerClient2 = this.u;
                    if (iLivePlayerClient2 != null) {
                        iLivePlayerClient2.stopAndRelease(context);
                    }
                }
            }
        }
        if (this.Q > 0) {
            ActivityStack.removeAppBackGroundListener(this.H);
            String strLIZIZ = FunctoolsKt.LIZIZ(this);
            StringBuilder sb = StringBuilderCache.get();
            Room room = this.o;
            if (room != null) {
                lValueOf = Long.valueOf(room.getRoomId());
            }
            sb.append(lValueOf);
            sb.append(",remove app background listener: ");
            C1EWF.LIZIZ(4, strLIZIZ, StringBuilderCache.release(sb));
        }
        ILivePlayerClient iLivePlayerClient3 = this.u;
        if (iLivePlayerClient3 != null) {
            iLivePlayerClient3.callLog("unBind");
        }
    }

    public final void yj() {
        if (!this.C && !this.B) {
            ILivePlayerClient iLivePlayerClient = this.u;
            if ((iLivePlayerClient != null && iLivePlayerClient.isPlaying()) || !Eh().ql1().getValue().booleanValue()) {
                return;
            }
            InterfaceC904790ZUs interfaceC904790ZUsUi = Ui();
            if (interfaceC904790ZUsUi != null && interfaceC904790ZUsUi.isInWormhole()) {
                return;
            }
            C1EWF.LIZIZ(4, "LivePlayerWidget", "start pre prepare");
            Room room = this.o;
            if (room != null) {
                String strCj = cj(room);
                if (strCj == null) {
                    tj(room, Eh().j, "buildPrepareLiveRequest stream info null");
                    return;
                }
                LiveRequest.Builder builder = new LiveRequest.Builder();
                builder.streamData(strCj);
                LiveMode streamType = room.getStreamType();
                Intrinsics.checkNotNullExpressionValue(streamType, "getStreamType(...)");
                builder.LIZJ(C0ZTC.LIZ(streamType));
                builder.LJI = true;
                builder.mute(true);
                builder.LJIILJJIL = Li();
                builder.LIZIZ(Yi());
                LiveRequest liveRequestBuild = builder.build();
                liveRequestBuild.LJJIFFI = fj(room);
                liveRequestBuild.LJJI = ej();
                if (this.x == null) {
                    this.x = new VrPerviewEffectInitilizer();
                }
                VrPerviewEffectInitilizer vrPerviewEffectInitilizer = this.x;
                if (vrPerviewEffectInitilizer != null) {
                    vrPerviewEffectInitilizer.LIZ(this.u, liveRequestBuild, room);
                }
                try {
                    ILivePlayerClient iLivePlayerClient2 = this.u;
                    if (iLivePlayerClient2 == null) {
                        return;
                    }
                    iLivePlayerClient2.prePrepare(liveRequestBuild);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.li.pre2.wid.abs11", "pre1pre2", "java/lang/Exception", ProfileManager.VERSION);
                    C1EWF.LIZIZ(6, "LivePlayerWidget", e.getMessage());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0064, code lost:
    
        if (r0 != false) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Dj() {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.livesdk.preview.widgets.AbsPlayerWidget.Dj():void");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public void Zh() {
        String idStr;
        C0ZP4 c0zp4;
        C0ZP4 c0zp42;
        IRenderView renderView;
        ILivePlayerClient iLivePlayerClient;
        C903750ZQs config;
        C903530ZPw c903530ZPwContext;
        super.Zh();
        if (C632940OlN.LIZ.getValue().booleanValue()) {
            String wsMethod = MessageType.STREAM_CONTROL_MESSAGE.getWsMethod();
            Intrinsics.checkNotNullExpressionValue(wsMethod, "<get-wsMethod>(...)");
            C902910ZNm listener = this.f7907J;
            Intrinsics.checkNotNullParameter(listener, "listener");
            InterfaceC920150ZwY interfaceC920150ZwY = Eh().Z;
            if (interfaceC920150ZwY != null) {
                interfaceC920150ZwY.removeMessageListener(wsMethod, listener);
            }
        }
        if (mj()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.y);
        sb.append("onStopPreview ");
        sb.append((System.currentTimeMillis() - this.z) / 300);
        this.y = StringBuilderCache.release(sb);
        ILivePlayerClient iLivePlayerClient2 = this.u;
        if (iLivePlayerClient2 != null) {
            iLivePlayerClient2.callLog("onStopPreview");
        }
        InterfaceC904790ZUs interfaceC904790ZUsUi = Ui();
        if (interfaceC904790ZUsUi != null) {
            interfaceC904790ZUsUi.LIZIZ();
        }
        C0ZV0 c0zv0Ri = Ri();
        if (c0zv0Ri != null) {
            c0zv0Ri.LIZJ();
        }
        InterfaceC904850ZUy interfaceC904850ZUyQi = Qi();
        if (interfaceC904850ZUyQi != null) {
            interfaceC904850ZUyQi.LIZJ();
        }
        Disposable disposable = this.r;
        if (disposable != null) {
            disposable.dispose();
        }
        Long lValueOf = null;
        this.r = null;
        Context context = this.context;
        if (context != null) {
            ILivePlayerClient iLivePlayerClient3 = this.u;
            if (iLivePlayerClient3 != null && (c903530ZPwContext = iLivePlayerClient3.context()) != null) {
                c0zp4 = c903530ZPwContext.LIZJ;
            } else {
                c0zp4 = null;
            }
            LivePlayerView livePlayerView = this.f7909t;
            if (livePlayerView != null && (config = livePlayerView.getConfig()) != null) {
                c0zp42 = config.LIZ;
            } else {
                c0zp42 = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(c0zp4, c0zp42);
            LivePlayerView livePlayerView2 = this.f7909t;
            if (livePlayerView2 != null && (renderView = livePlayerView2.getRenderView()) != null && C172000eZ.LIZ && zAreEqual && (iLivePlayerClient = this.u) != null) {
                iLivePlayerClient.bindRenderView(renderView);
            }
            LivePlayerView livePlayerView3 = this.f7909t;
            if (livePlayerView3 != null) {
                livePlayerView3.release();
            } else {
                ILivePlayerClient iLivePlayerClient4 = this.u;
                if (iLivePlayerClient4 != null) {
                    iLivePlayerClient4.stopAndRelease(context);
                }
            }
            this.x = null;
        }
        this.C = false;
        C0ZVG c0zvg = this.M;
        if (c0zvg != null) {
            c0zvg.w = false;
        }
        this.D = null;
        InterfaceC904770ZUq interfaceC904770ZUqPi = Pi();
        if (interfaceC904770ZUqPi != null) {
            Room room = this.o;
            if (room != null) {
                idStr = room.getIdStr();
            } else {
                idStr = null;
            }
            interfaceC904770ZUqPi.LJFF(idStr);
        }
        if (((C904740ZUn) LivePreviewSurfaceCheckConfigExp.LIZIZ.getValue()).LIZ() && !this.B) {
            xg("onStopPreview");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("room_id:");
        Room room2 = this.o;
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        }
        sb2.append(lValueOf);
        sb2.append(" stopPreview");
        C1EWF.LIZIZ(4, "PreviewPlayer", StringBuilderCache.release(sb2));
        ILivePlayerClient iLivePlayerClient5 = this.u;
        if (iLivePlayerClient5 != null) {
            iLivePlayerClient5.unRegisterMuteAudioCheck(this.R);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public void Yh() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        LifecycleOwner lifecycleOwner;
        Long lValueOf;
        boolean z;
        Long lValueOf2;
        IRenderView renderView;
        View selfView;
        LivePlayerView livePlayerView;
        IRenderView renderView2;
        IRenderView renderView3;
        View selfView2;
        Long lValueOf3;
        LivePlayerView livePlayerView2;
        InterfaceC902100ZKj liveStatusController;
        InterfaceC902100ZKj liveStatusController2;
        LiveRequest liveRequest;
        ILivePlayerClient iLivePlayerClient;
        IRoomEventHub eventHub2;
        MutableLiveData<Boolean> firstFrame2;
        LifecycleOwner lifecycleOwner2;
        InterfaceC902890ZNk featureOuterService;
        IFeatureService iFeatureServiceLIZ;
        InterfaceC912590ZkM featureManager;
        super.Yh();
        if (this.context == null) {
            return;
        }
        InterfaceC904860ZUz interfaceC904860ZUzTi = Ti();
        if (interfaceC904860ZUzTi != null) {
            interfaceC904860ZUzTi.LIZIZ(this.o, this.u);
        }
        InterfaceC904800ZUt interfaceC904800ZUtSi = Si();
        if (interfaceC904800ZUtSi != null) {
            interfaceC904800ZUtSi.LIZIZ(this.o, this.u);
        }
        C0ZVG c0zvg = this.M;
        if (c0zvg != null) {
            c0zvg.w = true;
        }
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
        if (liveService != null && (featureOuterService = liveService.getFeatureOuterService()) != null && (iFeatureServiceLIZ = ((C902900ZNl) featureOuterService).LIZ()) != null && (featureManager = iFeatureServiceLIZ.getFeatureManager()) != null) {
            featureManager.LJIILL("enter_from_merge", Eh().j, FeatureType.MONITOR);
        }
        if (C632940OlN.LIZ.getValue().booleanValue()) {
            uh(MessageType.STREAM_CONTROL_MESSAGE.getWsMethod(), this.f7907J);
        }
        if (mj()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.y);
        sb.append("onStartPreview");
        this.y = StringBuilderCache.release(sb);
        this.z = System.currentTimeMillis();
        this.q = true;
        ILivePlayerClient iLivePlayerClient2 = this.u;
        if (iLivePlayerClient2 != null) {
            iLivePlayerClient2.callLog("onStartPreview");
        }
        InterfaceC904790ZUs interfaceC904790ZUsUi = Ui();
        if (interfaceC904790ZUsUi != null) {
            interfaceC904790ZUsUi.log("player onStartPreview");
        }
        this.C = true;
        ILivePlayerClient iLivePlayerClient3 = this.u;
        if ((iLivePlayerClient3 != null && iLivePlayerClient3.isPlaying()) || (this.P && LivePreviewSurfaceViewFirstFrameCacheOpt.LIZ())) {
            Z7("onStartPreview", false);
        }
        InterfaceC904790ZUs interfaceC904790ZUsUi2 = Ui();
        if (interfaceC904790ZUsUi2 != null && interfaceC904790ZUsUi2.isInWormhole()) {
            InterfaceC904790ZUs interfaceC904790ZUsUi3 = Ui();
            if (interfaceC904790ZUsUi3 != null) {
                interfaceC904790ZUsUi3.log("player isInWormhole...");
            }
            ILivePlayerClient iLivePlayerClient4 = this.u;
            if (iLivePlayerClient4 != null) {
                iLivePlayerClient4.setPreplayShow(1);
            }
            InterfaceC904790ZUs interfaceC904790ZUsUi4 = Ui();
            if (interfaceC904790ZUsUi4 != null) {
                interfaceC904790ZUsUi4.LIZJ();
            }
            Ii();
            xj();
            ILivePlayerClient iLivePlayerClient5 = this.u;
            if (iLivePlayerClient5 != null && (lifecycleOwner2 = iLivePlayerClient5.getLifecycleOwner()) != null) {
                Bj(lifecycleOwner2);
            }
            if (Jj() && (iLivePlayerClient = this.u) != null && (eventHub2 = iLivePlayerClient.getEventHub()) != null && (firstFrame2 = eventHub2.getFirstFrame()) != null) {
                firstFrame2.setValue(Boolean.TRUE);
            }
        } else {
            C0ZV0 c0zv0Ri = Ri();
            if (c0zv0Ri != null && c0zv0Ri.isPreload()) {
                ILivePlayerClient iLivePlayerClient6 = this.u;
                if (iLivePlayerClient6 != null) {
                    xj();
                    LiveRequest liveRequest2 = this.D;
                    if (liveRequest2 != null) {
                        Room room = this.o;
                        if (room != null && room.isMergeVSRoom()) {
                            iLivePlayerClient6.registerPlayerFeature(IPlayerFeature.LIZ.featureIntValue("is_vs", 1, 1));
                        }
                        iLivePlayerClient6.stream(liveRequest2, new ALambdaS906S0100000_22(this, 284));
                    }
                }
            } else {
                InterfaceC904850ZUy interfaceC904850ZUyQi = Qi();
                if (interfaceC904850ZUyQi != null && interfaceC904850ZUyQi.LIZIZ()) {
                    InterfaceC904850ZUy interfaceC904850ZUyQi2 = Qi();
                    if (interfaceC904850ZUyQi2 != null) {
                        interfaceC904850ZUyQi2.log("hit prepull");
                    }
                    Ii();
                    xj();
                    ILivePlayerClient iLivePlayerClient7 = this.u;
                    if (iLivePlayerClient7 != null && (lifecycleOwner = iLivePlayerClient7.getLifecycleOwner()) != null) {
                        Bj(lifecycleOwner);
                    }
                    if (Jj()) {
                        InterfaceC904850ZUy interfaceC904850ZUyQi3 = Qi();
                        if (interfaceC904850ZUyQi3 != null) {
                            interfaceC904850ZUyQi3.log("isPlaying");
                        }
                        ILivePlayerClient iLivePlayerClient8 = this.u;
                        if (iLivePlayerClient8 != null && (eventHub = iLivePlayerClient8.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null) {
                            firstFrame.setValue(Boolean.TRUE);
                        }
                    }
                } else {
                    InterfaceC904790ZUs interfaceC904790ZUsUi5 = Ui();
                    if (interfaceC904790ZUsUi5 != null) {
                        interfaceC904790ZUsUi5.log("player legacyStartStream");
                    }
                    C0ZV2 c0zv2 = C0ZV2.LIZ;
                    if (c0zv2.getValue().LIZIZ().LIZIZ() == 1) {
                        Ref.LongRef longRef = new Ref.LongRef();
                        long jLIZ = (long) (c0zv2.getValue().LIZIZ().LIZ() * 1000);
                        longRef.element = jLIZ;
                        long jMin = Math.min(jLIZ, 2000L);
                        longRef.element = jMin;
                        ThreadExtensionKt.LIZLLL(jMin, new ALambdaS547S0200000_22(longRef, this, 116));
                    } else {
                        rj();
                    }
                }
            }
        }
        ILivePlayerClient iLivePlayerClient9 = this.u;
        if (iLivePlayerClient9 != null && (liveRequest = iLivePlayerClient9.getLiveRequest()) != null) {
            liveRequest.LJJIJL = false;
        }
        InterfaceC904790ZUs interfaceC904790ZUsUi6 = Ui();
        if (interfaceC904790ZUsUi6 != null) {
            interfaceC904790ZUsUi6.LIZ();
        }
        C0ZV0 c0zv0Ri2 = Ri();
        if (c0zv0Ri2 != null) {
            c0zv0Ri2.LIZ();
        }
        InterfaceC904850ZUy interfaceC904850ZUyQi4 = Qi();
        if (interfaceC904850ZUyQi4 != null) {
            interfaceC904850ZUyQi4.LIZ();
        }
        if (Ci()) {
            long j = this.E;
            if (j == 1) {
                LivePlayerView livePlayerView3 = this.f7909t;
                if (livePlayerView3 != null && (liveStatusController2 = livePlayerView3.getLiveStatusController()) != null) {
                    liveStatusController2.LIZIZ("pause");
                }
            } else if (j == 2 && (livePlayerView2 = this.f7909t) != null && (liveStatusController = livePlayerView2.getLiveStatusController()) != null) {
                liveStatusController.LIZLLL();
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("room_id:");
        Room room2 = this.o;
        String idStr = null;
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        } else {
            lValueOf = null;
        }
        sb2.append(lValueOf);
        sb2.append(" startPreview");
        C1EWF.LIZIZ(4, "PreviewPlayer", StringBuilderCache.release(sb2));
        LivePlayerView livePlayerView4 = this.f7909t;
        if (livePlayerView4 != null && livePlayerView4.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            LivePlayerView livePlayerView5 = this.f7909t;
            if (livePlayerView5 != null) {
                livePlayerView5.setVisibility(0);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("room_id:");
            Room room3 = this.o;
            if (room3 != null) {
                lValueOf3 = Long.valueOf(room3.getId());
            } else {
                lValueOf3 = null;
            }
            sb3.append(lValueOf3);
            sb3.append(" mLivePlayerView?.visibility!= View.VISIBLE");
            C1EWF.LIZIZ(4, "PlayerJudge", StringBuilderCache.release(sb3));
        }
        LivePlayerView livePlayerView6 = this.f7909t;
        if (livePlayerView6 == null || (renderView3 = livePlayerView6.getRenderView()) == null || (selfView2 = renderView3.getSelfView()) == null || selfView2.getVisibility() != 0) {
            LivePlayerView livePlayerView7 = this.f7909t;
            if (livePlayerView7 != null && (renderView = livePlayerView7.getRenderView()) != null && (selfView = renderView.getSelfView()) != null) {
                selfView.setVisibility(0);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("room_id:");
            Room room4 = this.o;
            if (room4 != null) {
                lValueOf2 = Long.valueOf(room4.getId());
            } else {
                lValueOf2 = null;
            }
            sb4.append(lValueOf2);
            sb4.append(" renderView?.visibility!= View.VISIBLE");
            C1EWF.LIZIZ(4, "PlayerJudge", StringBuilderCache.release(sb4));
        }
        if (LivePreviewSurfaceviewHeightOpt.LIZ() && (livePlayerView = this.f7909t) != null && (renderView2 = livePlayerView.getRenderView()) != null && (renderView2 instanceof SurfaceRenderView)) {
            zi((SurfaceRenderView) renderView2);
        }
        InterfaceC904770ZUq interfaceC904770ZUqPi = Pi();
        if (interfaceC904770ZUqPi != null) {
            Room room5 = this.o;
            if (room5 != null) {
                idStr = room5.getIdStr();
            }
            interfaceC904770ZUqPi.LIZLLL(idStr);
        }
        ILivePlayerClient iLivePlayerClient10 = this.u;
        if (iLivePlayerClient10 != null) {
            iLivePlayerClient10.registerMuteAudioCheck(this.R);
        }
    }

    public final void rj() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        IPlayerLogger iPlayerLoggerLogger;
        InterfaceC903910ZRi interfaceC903910ZRiAppLog;
        C0ZVG c0zvg;
        InterfaceC1616790s4A<C0ZO6> interfaceC1616790s4ABl1;
        ILivePlayerClient iLivePlayerClient;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> playPrepared;
        ILivePlayerClient iLivePlayerClient2;
        IRoomEventHub eventHub2;
        MutableLiveData<Boolean> playPrepared2;
        IRoomEventHub eventHub3;
        MutableLiveData<Boolean> startPullStream;
        IPlayerLogger iPlayerLoggerLogger2;
        InterfaceC903910ZRi interfaceC903910ZRiAppLog2;
        PicoInfo picoInfo;
        Context context = this.context;
        if (context == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.y);
        sb.append("legacyStartStream");
        this.y = StringBuilderCache.release(sb);
        LivePlayerView livePlayerView = this.f7909t;
        if (livePlayerView != null) {
            livePlayerView.directRunningDelayStopOrRelease();
        }
        Room room = this.o;
        if (room == null || (((iLivePlayerClient = this.u) != null && iLivePlayerClient.isPlaying()) || !Eh().ql1().getValue().booleanValue())) {
            if (this.o != null && Eh().ql1().getValue().booleanValue()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("");
                sb2.append('5');
                StringBuilderCache.release(sb2);
                Dj();
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("");
                sb3.append('6');
                String strRelease = StringBuilderCache.release(sb3);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(this.y);
                sb4.append("legacyinfo:");
                sb4.append(strRelease);
                sb4.append(' ');
                this.y = StringBuilderCache.release(sb4);
                ILivePlayerClient iLivePlayerClient3 = this.u;
                if (iLivePlayerClient3 != null && (iPlayerLoggerLogger = iLivePlayerClient3.logger()) != null && (interfaceC903910ZRiAppLog = iPlayerLoggerLogger.appLog()) != null) {
                    interfaceC903910ZRiAppLog.LJIIIIZZ("livesdk_abs_player_widget_room_error", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("error_code", "2"), TuplesKt.to("error_msg", this.y)), null);
                }
            }
            C0ZV4 c0zv4Mi = Mi();
            if (c0zv4Mi != null && c0zv4Mi.LIZIZ(this.u)) {
                C0ZV4 c0zv4Mi2 = Mi();
                if (c0zv4Mi2 != null) {
                    c0zv4Mi2.log("executePlayingEventAddition");
                }
                ILivePlayerClient iLivePlayerClient4 = this.u;
                if (iLivePlayerClient4 != null) {
                    xj();
                    Ii();
                    Bj(iLivePlayerClient4.getLifecycleOwner());
                    MutableLiveData<Boolean> startPullStream2 = iLivePlayerClient4.getEventHub().getStartPullStream();
                    Boolean bool = Boolean.TRUE;
                    startPullStream2.setValue(bool);
                    Pair<Integer, Integer> value = iLivePlayerClient4.getEventHub().getVideoSizeChanged().getValue();
                    if (value != null && (c0zvg = this.M) != null && c0zvg.g == 0) {
                        c0zvg.g = value.getFirst().intValue();
                        C0ZVG c0zvg2 = this.M;
                        if (c0zvg2 != null) {
                            c0zvg2.h = value.getSecond().intValue();
                        }
                        C0ZVG c0zvg3 = this.M;
                        if (c0zvg3 != null && (interfaceC1616790s4ABl1 = c0zvg3.bl1()) != null) {
                            interfaceC1616790s4ABl1.LIZ(new C0ZOA(value));
                        }
                        Lj("videoSizeChangedAddition", value);
                    }
                    iLivePlayerClient4.getEventHub().getPlayPrepared().setValue(bool);
                    iLivePlayerClient4.getEventHub().getFirstFrame().setValue(bool);
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("");
        sb5.append('1');
        String strRelease2 = StringBuilderCache.release(sb5);
        if (Kj()) {
            ij(context, room);
        }
        this.A = true;
        String strCj = cj(room);
        if (strCj == null) {
            tj(room, Eh().j, "stream info null");
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(strRelease2);
            sb6.append('2');
            StringBuilderCache.release(sb6);
            return;
        }
        LiveRequest.Builder builder = new LiveRequest.Builder();
        builder.streamData(strCj);
        builder.getClass();
        builder.LIZJ = "legacy";
        LiveMode streamType = room.getStreamType();
        Intrinsics.checkNotNullExpressionValue(streamType, "getStreamType(...)");
        builder.LIZJ(C0ZTC.LIZ(streamType));
        builder.LJI = true;
        builder.mute(true);
        builder.LJIILJJIL = Li();
        String strKi = Ki(strCj, Yi());
        if (strKi.length() > 0) {
            builder.LIZIZ = strKi;
        }
        Ai(builder);
        Room room2 = this.o;
        if (room2 != null && (picoInfo = room2.picoInfo) != null) {
            builder.LJIILLIIL = picoInfo.toJsonObj();
        }
        Gj(builder);
        LiveRequest liveRequestBuild = builder.build();
        liveRequestBuild.LJJIFFI = fj(room);
        liveRequestBuild.LJJIIZI = bj();
        liveRequestBuild.LJJIJ = Xi(liveRequestBuild.LIZJ);
        liveRequestBuild.LJJIJIIJI = aj();
        if (this.x == null) {
            this.x = new VrPerviewEffectInitilizer();
        }
        VrPerviewEffectInitilizer vrPerviewEffectInitilizer = this.x;
        if (vrPerviewEffectInitilizer != null) {
            vrPerviewEffectInitilizer.LIZ(this.u, liveRequestBuild, this.o);
        }
        xj();
        ILivePlayerClient iLivePlayerClient5 = this.u;
        if (iLivePlayerClient5 != null) {
            HashMap<String, String> mapWi = Wi();
            if ((!mapWi.isEmpty()) && (iPlayerLoggerLogger2 = iLivePlayerClient5.logger()) != null && (interfaceC903910ZRiAppLog2 = iPlayerLoggerLogger2.appLog()) != null) {
                interfaceC903910ZRiAppLog2.LJIIL(mapWi);
            }
            if (room.isMergeVSRoom()) {
                iLivePlayerClient5.registerPlayerFeature(IPlayerFeature.LIZ.featureIntValue("is_vs", 1, 1));
            }
            iLivePlayerClient5.stream(liveRequestBuild, new ALambdaS245S0300000_22(this, liveRequestBuild, iLivePlayerClient5, 24));
        }
        C0ZV4 c0zv4Mi3 = Mi();
        if (c0zv4Mi3 != null && c0zv4Mi3.LIZ(this.u)) {
            C0ZV4 c0zv4Mi4 = Mi();
            if (c0zv4Mi4 != null) {
                c0zv4Mi4.log("executePullingEventAddition");
            }
            ILivePlayerClient iLivePlayerClient6 = this.u;
            if (iLivePlayerClient6 != null && (eventHub3 = iLivePlayerClient6.getEventHub()) != null && (startPullStream = eventHub3.getStartPullStream()) != null) {
                startPullStream.setValue(Boolean.TRUE);
            }
            ILivePlayerClient iLivePlayerClient7 = this.u;
            if (iLivePlayerClient7 != null && (eventHub = iLivePlayerClient7.getEventHub()) != null && (playPrepared = eventHub.getPlayPrepared()) != null && Intrinsics.areEqual(playPrepared.getValue(), Boolean.TRUE) && (iLivePlayerClient2 = this.u) != null && (eventHub2 = iLivePlayerClient2.getEventHub()) != null && (playPrepared2 = eventHub2.getPlayPrepared()) != null) {
                playPrepared2.setValue(Boolean.TRUE);
            }
        }
        C908540Zdp.LIZ(WormholePreview.LiveIoDemandEvent.ENTER_LIVE_FEED_TIGHT_EVENT);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Th(int i) {
        this.G = true;
        super.Th(i);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Vh(int i) {
        this.G = false;
        super.Vh(i);
    }

    public static C0ZP5 Ni(Room room) {
        if (room.isCompoundScene()) {
            LivePlayerScene.LIZ.getClass();
            return LivePlayerScene.LJIJJ;
        }
        LivePlayerScene.LIZ.getClass();
        return LivePlayerScene.LJIIIZ;
    }

    public static StreamUrl dj(Room room) {
        StreamUrl streamUrlLIZIZ;
        if (C907960Zct.LIZLLL(room) && (streamUrlLIZIZ = C907960Zct.LIZIZ(room)) != null) {
            return streamUrlLIZIZ;
        }
        if (room != null) {
            return room.getStreamUrl();
        }
        return null;
    }

    public static int fj(Room room) {
        StreamUrl streamUrlLIZIZ;
        Intrinsics.checkNotNullParameter(room, "room");
        if (C907960Zct.LIZLLL(room) && (streamUrlLIZIZ = C907960Zct.LIZIZ(room)) != null) {
            return streamUrlLIZIZ.vrType;
        }
        return room.getVRType();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public void Sh(int i) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        super.Sh(i);
        if (pj() && !Eh().l) {
            xg("onHolderPause");
            yi("onHolderPause_add", false);
        }
    }

    public final void Hj(int i) {
        LivePlayerView livePlayerView;
        InterfaceC903780ZQv extraRenderView;
        ILivePlayerClient iLivePlayerClient = this.u;
        if (iLivePlayerClient != null) {
            if ((iLivePlayerClient.gameExtraRenderController().isEnable() || iLivePlayerClient.multiRenderController().isEnable()) && (livePlayerView = this.f7909t) != null && (extraRenderView = livePlayerView.getExtraRenderView()) != null) {
                extraRenderView.setVisibility(i);
            }
        }
    }

    public String cj(Room room) {
        String compoundStreamData;
        if (C907960Zct.LIZLLL(room)) {
            StreamUrl streamUrlLIZIZ = C907960Zct.LIZIZ(room);
            if (streamUrlLIZIZ != null) {
                compoundStreamData = streamUrlLIZIZ.getCompoundStreamData();
            } else {
                compoundStreamData = null;
            }
            if (StringExtKt.isNotNullOrEmpty(compoundStreamData)) {
                return compoundStreamData;
            }
        }
        if (room == null) {
            return null;
        }
        return room.getCompoundStreamData();
    }

    public final String uj(String defaultSei) {
        String strLIZ;
        C903530ZPw c903530ZPwContext;
        Intrinsics.checkNotNullParameter(defaultSei, "defaultSei");
        InterfaceC904770ZUq interfaceC904770ZUqPi = Pi();
        if (interfaceC904770ZUqPi != null && interfaceC904770ZUqPi.enable()) {
            ILivePlayerClient iLivePlayerClient = this.u;
            String idStr = null;
            if (iLivePlayerClient == null || (c903530ZPwContext = iLivePlayerClient.context()) == null || (strLIZ = c903530ZPwContext.LJIIL) == null || strLIZ.length() == 0) {
                InterfaceC904770ZUq interfaceC904770ZUqPi2 = Pi();
                if (interfaceC904770ZUqPi2 != null) {
                    Room room = this.o;
                    if (room != null) {
                        idStr = room.getIdStr();
                    }
                    strLIZ = interfaceC904770ZUqPi2.LIZ(idStr);
                    if (strLIZ == null) {
                    }
                }
                return defaultSei;
            }
            return strLIZ;
        }
        return defaultSei;
    }

    public final void wj(String it) {
        LiveMode streamType;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        ILivePlayerClient iLivePlayerClient;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController2;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(C05GZ.LIZ.getValue(), Boolean.FALSE)) {
            return;
        }
        LiveMode streamType2 = null;
        if (StringsKt__StringsKt.contains$default((CharSequence) it, (CharSequence) "\\\"ver\\\":6", false, 2, (Object) null)) {
            Room room = this.o;
            if (room != null) {
                streamType = room.getStreamType();
            } else {
                streamType = null;
            }
            if (streamType != LiveMode.SCREEN_RECORD) {
                Room room2 = this.o;
                if (room2 != null) {
                    streamType2 = room2.getStreamType();
                }
                if (streamType2 != LiveMode.THIRD_PARTY) {
                    return;
                }
            }
            PlayerExtraRenderInfo playerExtraRenderInfo = new PlayerExtraRenderInfo(0);
            playerExtraRenderInfo.LJIIIIZZ = it;
            ILivePlayerClient iLivePlayerClient2 = this.u;
            if (iLivePlayerClient2 != null && (iLivePlayerExtraRenderControllerExtraRenderController = iLivePlayerClient2.extraRenderController(1)) != null && !iLivePlayerExtraRenderControllerExtraRenderController.isEnable() && (iLivePlayerClient = this.u) != null && (iLivePlayerExtraRenderControllerExtraRenderController2 = iLivePlayerClient.extraRenderController(1)) != null) {
                iLivePlayerExtraRenderControllerExtraRenderController2.LJIILL(playerExtraRenderInfo);
            }
        }
    }

    public final void zj(LivePlayerView livePlayerView) {
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        InterfaceC1616790s4A<C0ZO6> interfaceC1616790s4ABl1;
        if (Eh().l && Fj() && !mj()) {
            Eh().l = false;
        }
        C0ZVG c0zvg = this.M;
        if (c0zvg != null && (interfaceC1616790s4ABl1 = c0zvg.bl1()) != null) {
            interfaceC1616790s4ABl1.LIZ(C0ZOO.LIZ);
        }
        livePlayerView.resumePlay(new ALambdaS906S0100000_22(this, 285));
        ILivePlayerClient iLivePlayerClient = this.u;
        if (iLivePlayerClient != null && (eventHub = iLivePlayerClient.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null) {
            firstFrame.setValue(Boolean.TRUE);
        }
    }

    public static void Gj(LiveRequest.Builder builder) {
        C904730ZUm c904730ZUm = (C904730ZUm) Oi(new C904730ZUm(), "live_adaptive_grading_config");
        if (c904730ZUm == null) {
            c904730ZUm = new C904730ZUm();
        }
        if (c904730ZUm.LIZLLL()) {
            builder.LJIJJ = true;
            int iLJFF = c904730ZUm.LJFF();
            int i = -1;
            if (iLJFF < 0 || iLJFF > 255) {
                iLJFF = -1;
            }
            builder.LJIIZILJ = iLJFF;
            int iLJI = c904730ZUm.LJI();
            if (iLJI < 0 || iLJI > 100) {
                iLJI = -1;
            }
            builder.LJIJ = iLJI;
            int iLJII = c904730ZUm.LJII();
            if (iLJII >= 0 && iLJII <= 100) {
                i = iLJII;
            }
            builder.LJIJI = i;
            float fLJIIIIZZ = c904730ZUm.LJIIIIZZ();
            float[] fArr = {c904730ZUm.LJIIJJI(), fLJIIIIZZ};
            float[] fArr2 = null;
            if (fArr[0] >= fLJIIIIZZ) {
                fArr = null;
            }
            builder.LJIL = fArr;
            float fLJIIIZ = c904730ZUm.LJIIIZ();
            float[] fArr3 = {c904730ZUm.LJIIL(), fLJIIIZ};
            if (fArr3[0] >= fLJIIIZ) {
                fArr3 = null;
            }
            builder.LJJ = fArr3;
            float fLJIIJ = c904730ZUm.LJIIJ();
            float[] fArr4 = {c904730ZUm.LJIILIIL(), fLJIIJ};
            if (fArr4[0] < fLJIIJ) {
                fArr2 = fArr4;
            }
            builder.LJJI = fArr2;
            int iLJ = c904730ZUm.LJ();
            if (iLJ <= 0) {
                iLJ = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            }
            builder.LJIJJLI = iLJ;
            return;
        }
        builder.LJIJJ = false;
    }

    public final void Aj(boolean z) {
        ILivePlayerClient client;
        IRenderView renderView;
        LivePlayerView livePlayerView;
        IRenderView renderView2;
        ILivePlayerClient iLivePlayerClient;
        IRoomEventHub eventHub;
        MutableLiveData<IRenderView> bindRenderView;
        long roomId;
        if (!((Boolean) Oi(Boolean.TRUE, "live_preview_inner_LivePlayActivity_leak_fix")).booleanValue()) {
            C1EWF.LIZIZ(4, FunctoolsKt.LIZIZ(this), "LivePlayerClient will not try to rebind with LivePlayerView#renderView, because setting is not true.");
            return;
        }
        if (mj()) {
            return;
        }
        IRenderView renderView3 = null;
        if ((this instanceof C0ZUR) && ((Boolean) LivePreviewRebindRenderViewFixOpt.LIZ.getValue()).booleanValue()) {
            Room room = this.o;
            if (room != null) {
                roomId = room.getRoomId();
            } else {
                roomId = 0;
            }
            if (LivePlatformPlayerManager.findRoomPlayer(roomId, false) != null) {
                return;
            }
        }
        LivePlayerView livePlayerView2 = this.f7909t;
        if (livePlayerView2 != null) {
            client = livePlayerView2.getClient();
        } else {
            client = null;
        }
        if (Intrinsics.areEqual(client, this.u)) {
            LivePlayerView livePlayerView3 = this.f7909t;
            if (livePlayerView3 != null) {
                renderView = livePlayerView3.getRenderView();
            } else {
                renderView = null;
            }
            ILivePlayerClient iLivePlayerClient2 = this.u;
            if (iLivePlayerClient2 != null) {
                renderView3 = iLivePlayerClient2.getRenderView();
            }
            if (!Intrinsics.areEqual(renderView, renderView3) && (livePlayerView = this.f7909t) != null && (renderView2 = livePlayerView.getRenderView()) != null) {
                C1EWF.LIZIZ(4, FunctoolsKt.LIZIZ(this), "LivePlayerClient has wrong renderView, ready to rebind with LivePlayerView#renderView!");
                ILivePlayerClient iLivePlayerClient3 = this.u;
                if (iLivePlayerClient3 != null) {
                    iLivePlayerClient3.bindRenderView(renderView2);
                }
                if (z && (iLivePlayerClient = this.u) != null && (eventHub = iLivePlayerClient.getEventHub()) != null && (bindRenderView = eventHub.getBindRenderView()) != null) {
                    bindRenderView.setValue(renderView2);
                }
            }
        }
    }

    public final void Hi(boolean z) {
        LivePlayerView livePlayerView;
        ViewParent parent;
        ViewGroup viewGroup;
        if (!this.C && !this.B) {
            InterfaceC904860ZUz interfaceC904860ZUzTi = Ti();
            if (interfaceC904860ZUzTi != null) {
                interfaceC904860ZUzTi.LIZ(this.o, this.u);
            }
            InterfaceC904800ZUt interfaceC904800ZUtSi = Si();
            if (interfaceC904800ZUtSi != null) {
                interfaceC904800ZUtSi.LIZ(this.o, this.u);
            }
            Context context = this.context;
            if (context != null) {
                LivePlayerView livePlayerView2 = this.f7909t;
                if (livePlayerView2 != null) {
                    livePlayerView2.release();
                } else {
                    ILivePlayerClient iLivePlayerClient = this.u;
                    if (iLivePlayerClient != null) {
                        iLivePlayerClient.stopAndRelease(context);
                    }
                }
                LivePlayerView livePlayerView3 = this.f7909t;
                if (livePlayerView3 != null) {
                    livePlayerView3.setVisibility(8);
                }
                Long lValueOf = null;
                if (!oj()) {
                    LivePlayerView livePlayerView4 = this.f7909t;
                    if (livePlayerView4 != null) {
                        parent = livePlayerView4.getParent();
                    } else {
                        parent = null;
                    }
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.f7909t);
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("exitWormhole：room_id:");
                Room room = this.o;
                if (room != null) {
                    lValueOf = Long.valueOf(room.getId());
                }
                sb.append(lValueOf);
                C1EWF.LIZIZ(3, "LAI-Wor", StringBuilderCache.release(sb));
            }
            if (z) {
                C0ZV5 c0zv5 = C904820ZUv.LIZ;
                if (c0zv5.LIZIZ() > 0 && (livePlayerView = this.f7909t) != null) {
                    TimonTransmit.android_view_View_postDelayed(livePlayerView, new Runnable() { // from class: X.0ZUf
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C0ZV0 c0zv0Ri;
                            AbsPlayerWidget absPlayerWidget = this.a;
                            if (absPlayerWidget.o != null && (c0zv0Ri = absPlayerWidget.Ri()) != null && !c0zv0Ri.isPreload()) {
                                C1EWF.LIZIZ(4, "LivePlayerWidget", "start pre prepare from exit wormhole");
                                this.a.yj();
                            }
                        }
                    }, c0zv5.LIZIZ());
                }
            }
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public void Qh(Room room) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Aweme aweme;
        Long lValueOf;
        Room room2;
        C920120ZwV c920120ZwV;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.y);
        sb.append("onBind");
        this.y = StringBuilderCache.release(sb);
        VHPreviewContext vHPreviewContextEh = Eh();
        String idStr = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        } else {
            aweme = null;
        }
        this.p = aweme;
        if (room != null && room.subMicRoom != null) {
            if (room != null) {
                room2 = room.subMicRoom;
            } else {
                room2 = null;
            }
            this.o = room2;
        } else {
            this.o = room;
        }
        Room room3 = this.o;
        if (room3 != null) {
            room3.setAdStrategyFeatures(CommonAdUtilsKt.LIZJ(aweme));
        }
        if (nj()) {
            Context context = this.context;
            Room room4 = this.o;
            if (context != null && room4 != null) {
                ij(context, room4);
            }
        }
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.setGyroInitialStatus(VrPreviewUtils.getGyroInitialStatusForRoom(this.o));
        }
        if (Ci()) {
            Kg(PreviewSyncDataType.PREVIEW_CONTROL_SYNC_DATA, this.K, false);
        }
        C0ZVG c0zvg = this.M;
        if (c0zvg != null) {
            c0zvg.d = this;
        }
        Lazy lazy = ServiceCache.LIZ;
        long jLongValue = ((Number) ((InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class)).getLiveSettingValue("live_preview_background_check_time", -1L)).longValue();
        this.Q = jLongValue;
        if (jLongValue > 0) {
            ActivityStack.addAppBackGroundListener(this.H);
            String strLIZIZ = FunctoolsKt.LIZIZ(this);
            StringBuilder sb2 = StringBuilderCache.get();
            Room room5 = this.o;
            if (room5 != null) {
                lValueOf = Long.valueOf(room5.getRoomId());
            } else {
                lValueOf = null;
            }
            sb2.append(lValueOf);
            sb2.append(",add app background listener: ");
            C1EWF.LIZIZ(4, strLIZIZ, StringBuilderCache.release(sb2));
        }
        ILivePlayerClient iLivePlayerClient = this.u;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.callLog("onBind");
        }
        InterfaceC904770ZUq interfaceC904770ZUqPi = Pi();
        if (interfaceC904770ZUqPi != null) {
            Room room6 = this.o;
            if (room6 != null) {
                idStr = room6.getIdStr();
            }
            interfaceC904770ZUqPi.LIZIZ(idStr);
        }
    }

    public final void sj(String str) {
        String idString;
        Long lValueOf;
        Long asyncAuthAB;
        Long lNeedRefreshStream;
        Integer numValueOf;
        String str2;
        PaidLiveData paidLiveData;
        ITicketData ticketSession;
        PaidLiveData paidLiveData2;
        PaidLiveData paidLiveData3;
        PaidLiveData paidLiveData4;
        PaidLiveData paidLiveData5;
        User owner;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", Eh().j);
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        Room room = this.o;
        if (room == null || (owner = room.getOwner()) == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", idString);
        Room room2 = this.o;
        Long lValueOf2 = null;
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", lValueOf);
        Room room3 = this.o;
        if (room3 != null && (paidLiveData5 = room3.paidLiveData) != null) {
            asyncAuthAB = paidLiveData5.getAsyncAuthAB();
        } else {
            asyncAuthAB = null;
        }
        eventMapBuilderNewBuilder.appendParam("async_auth_ab", asyncAuthAB);
        Room room4 = this.o;
        if (room4 != null && (paidLiveData4 = room4.paidLiveData) != null) {
            lNeedRefreshStream = paidLiveData4.needRefreshStream();
        } else {
            lNeedRefreshStream = null;
        }
        eventMapBuilderNewBuilder.appendParam("async_auth_operate", lNeedRefreshStream);
        Room room5 = this.o;
        if (room5 != null && (paidLiveData3 = room5.paidLiveData) != null) {
            numValueOf = Integer.valueOf(paidLiveData3.viewRight);
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("view_right", numValueOf);
        eventMapBuilderNewBuilder.appendParam("is_preview", ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParam("refresh_action", str);
        Room room6 = this.o;
        if (room6 != null && (paidLiveData2 = room6.paidLiveData) != null && paidLiveData2.viewRight != 0) {
            str2 = "buy_ticket";
        } else {
            str2 = "invalid_keep_alive_time";
        }
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, str2);
        Room room7 = this.o;
        if (room7 != null && (paidLiveData = room7.paidLiveData) != null && (ticketSession = paidLiveData.getTicketSession()) != null) {
            lValueOf2 = Long.valueOf(ticketSession.getTicketId());
        }
        eventMapBuilderNewBuilder.appendParam("ticket_id", lValueOf2);
        eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
        eventMapBuilderNewBuilder.appendParam("turing_status", "live_cell");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_paidlive_switch_stream_data", eventMapBuilderNewBuilder.builder(), "com.bytedance.livesdk.preview.widgets.AbsPlayerWidget", "com.bytedance.livesdk.preview.widgets.AbsPlayerWidget", "mobChangeStreamEvent", "(Ljava/lang/String;)V", "0");
    }

    public final LiveRequest vi(String triggerType) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Room room;
        Context context = this.context;
        if (context == null || (room = this.o) == null) {
            return null;
        }
        if (Kj()) {
            ij(context, room);
        }
        this.A = true;
        String strCj = cj(room);
        if (strCj == null) {
            tj(room, Eh().j, "buildPlayerContext stream info null");
            return null;
        }
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("buildPlayerContext, stream data is ");
        sb.append(strCj);
        C1EWF.LIZIZ(4, strLIZIZ, StringBuilderCache.release(sb));
        LiveRequest.Builder builder = new LiveRequest.Builder();
        builder.streamData(strCj);
        LiveMode streamType = room.getStreamType();
        Intrinsics.checkNotNullExpressionValue(streamType, "getStreamType(...)");
        builder.LIZJ(C0ZTC.LIZ(streamType));
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        builder.LIZJ = triggerType;
        builder.LJI = true;
        builder.mute(true);
        builder.LJIILJJIL = Li();
        String strKi = Ki(strCj, Yi());
        if (strKi.length() > 0) {
            builder.LIZIZ = strKi;
        }
        Gj(builder);
        LiveRequest liveRequestBuild = builder.build();
        liveRequestBuild.LJJIFFI = fj(room);
        liveRequestBuild.LJJIIZI = bj();
        liveRequestBuild.LJJIJ = Xi(triggerType);
        liveRequestBuild.LJJIJIIJI = aj();
        if (this.x == null) {
            this.x = new VrPerviewEffectInitilizer();
        }
        VrPerviewEffectInitilizer vrPerviewEffectInitilizer = this.x;
        if (vrPerviewEffectInitilizer != null) {
            vrPerviewEffectInitilizer.LIZ(this.u, liveRequestBuild, room);
        }
        return liveRequestBuild;
    }

    @Override // X.InterfaceC927730a8m
    public final void xg(final String msg) {
        boolean z;
        IRenderView renderView;
        View selfView;
        ILivePlayerClient iLivePlayerClient;
        Intrinsics.checkNotNullParameter(msg, "msg");
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && liveService.shouldUseNewLivePlayerLayout()) {
            z = true;
        } else {
            z = false;
        }
        Long lValueOf = null;
        if (z) {
            LivePlayerView livePlayerView = this.f7909t;
            if (livePlayerView != null && qj()) {
                float screenWidth = DeviceUtils.getScreenWidth(this.context) * 6.0f;
                if (livePlayerView.getTranslationX() != screenWidth) {
                    if (!Intrinsics.areEqual(msg, "init") && (iLivePlayerClient = this.u) != null) {
                        iLivePlayerClient.callLog("detachSurfaceViewFromWindow new");
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(msg);
                    sb.append(":detachSurfaceViewFromWindow,room_id:");
                    Room room = this.o;
                    if (room != null) {
                        lValueOf = Long.valueOf(room.getId());
                    }
                    sb.append(lValueOf);
                    C1EWF.LIZIZ(4, "AbsPlayerWidget", StringBuilderCache.release(sb));
                    livePlayerView.setTranslationX(screenWidth);
                    if (pj()) {
                        TimonTransmit.android_view_View_postDelayed(livePlayerView, new Runnable() { // from class: X.0ZUo
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws IllegalAccessException, SecurityException, IllegalArgumentException {
                                if (((Boolean) CheckAbnormalSurfaceViewCaseSwitchFix.LIZ.getValue()).booleanValue()) {
                                    AbsPlayerWidget absPlayerWidget = this.a;
                                    if (absPlayerWidget.B && absPlayerWidget.C) {
                                        return;
                                    }
                                }
                                AbsPlayerWidget absPlayerWidget2 = this.a;
                                String str = msg;
                                boolean z2 = AbsPlayerWidget.f7906X;
                                absPlayerWidget2.yi(str, false);
                            }
                        }, 100L);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        LivePlayerView livePlayerView2 = this.f7909t;
        if (livePlayerView2 == null || (renderView = livePlayerView2.getRenderView()) == null || (selfView = renderView.getSelfView()) == null || !qj()) {
            return;
        }
        float screenWidth2 = DeviceUtils.getScreenWidth(this.context) * 6.0f;
        if (selfView.getTranslationX() == screenWidth2) {
            return;
        }
        ILivePlayerClient iLivePlayerClient2 = this.u;
        if (iLivePlayerClient2 != null) {
            iLivePlayerClient2.callLog("detachSurfaceViewFromWindow old");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(msg);
        sb2.append(":detachSurfaceViewFromWindow,room_id:");
        Room room2 = this.o;
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        }
        sb2.append(lValueOf);
        C1EWF.LIZIZ(4, "AbsPlayerWidget", StringBuilderCache.release(sb2));
        selfView.setTranslationX(screenWidth2);
        if (!pj()) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(selfView, new Runnable() { // from class: X.0ZUp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, SecurityException, IllegalArgumentException {
                if (((Boolean) CheckAbnormalSurfaceViewCaseSwitchFix.LIZ.getValue()).booleanValue()) {
                    AbsPlayerWidget absPlayerWidget = this.a;
                    if (absPlayerWidget.B && absPlayerWidget.C) {
                        return;
                    }
                }
                AbsPlayerWidget absPlayerWidget2 = this.a;
                String str = msg;
                boolean z2 = AbsPlayerWidget.f7906X;
                absPlayerWidget2.yi(str, false);
            }
        }, 100L);
    }

    public final void zi(SurfaceRenderView surfaceRenderView) {
        ViewGroup viewGroup;
        Long lValueOf;
        if (surfaceRenderView.getSurfaceHolder().getSurface().isValid() && (viewGroup = this.containerView) != null) {
            Object parent = viewGroup.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            View view = (View) parent;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clipSurface—judge ");
            sb.append(surfaceRenderView.getWidth());
            sb.append(" ,");
            sb.append(viewGroup.getWidth());
            sb.append(" ,");
            sb.append(surfaceRenderView.getHeight());
            sb.append(" ,");
            sb.append(view.getHeight());
            sb.append("\"，");
            Room room = this.o;
            if (room != null) {
                lValueOf = Long.valueOf(room.getRoomId());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            StringBuilderCache.release(sb);
            if (surfaceRenderView.getHeight() > view.getHeight()) {
                int iAbs = Math.abs(surfaceRenderView.getTop());
                Rect rect = new Rect(0, iAbs, surfaceRenderView.getWidth(), view.getHeight() + iAbs);
                surfaceRenderView.setWindowCrop(rect);
                this.s = rect;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("clipSurface  ,");
                sb2.append(rect);
                StringBuilderCache.release(sb2);
                return;
            }
            Lazy lazy = LivePreviewSurfaceviewHeightOptV2.LIZ;
            if (!((Boolean) LivePreviewSurfaceviewHeightOptV2.LIZ.getValue()).booleanValue() || this.s == null) {
                return;
            }
            surfaceRenderView.setWindowCrop(new Rect());
            this.s = null;
        }
    }

    public final void Bj(LifecycleOwner owner) {
        IRoomEventHub eventHub;
        Intrinsics.checkNotNullParameter(owner, "owner");
        ILivePlayerClient iLivePlayerClient = this.u;
        if (iLivePlayerClient != null && (eventHub = iLivePlayerClient.getEventHub()) != null) {
            eventHub.getStartPullStream().observe(owner, new AObjectS126S0300000_22(this, eventHub, owner, 1));
            eventHub.getPlayResume().observe(owner, new AObjectS78S0200000_22(eventHub, this, 7));
            eventHub.getFirstFrame().observe(owner, new AObjectS160S0100000_22(this, 180));
            eventHub.getSwitchResolutionResult().observe(owner, new AObjectS160S0100000_22(this, 181));
            eventHub.getPlaying().observe(owner, new AObjectS160S0100000_22(this, 182));
            eventHub.getPlayPrepared().observe(owner, new AObjectS160S0100000_22(this, 183));
            eventHub.getSeiUpdate().observe(owner, new AObjectS160S0100000_22(this, 184));
            eventHub.getVideoSizeChanged().observe(owner, new AObjectS160S0100000_22(this, 185));
            eventHub.getStopped().observe(owner, new AObjectS160S0100000_22(this, 186));
            eventHub.getPlayComplete().observe(owner, new AObjectS160S0100000_22(this, 174));
            eventHub.getPlayerMediaError().observe(owner, new AObjectS160S0100000_22(this, 175));
            eventHub.getSurfaceReady().observe(owner, new AObjectS160S0100000_22(this, 176));
            eventHub.getPlayMonitorLog().observe(owner, new AObjectS160S0100000_22(this, 177));
            eventHub.getVideoRenderStall().observe(owner, new AObjectS160S0100000_22(this, 178));
            eventHub.getVideoRenderStallNew().observe(owner, new C506960Jnf(new ALambdaS906S0100000_22(this, 286)));
            eventHub.getStallStart().observe(owner, new C506960Jnf(new ALambdaS906S0100000_22(this, 287)));
            eventHub.getStallEnd().observe(owner, new C506960Jnf(new ALambdaS906S0100000_22(this, 288)));
            eventHub.getVrEffectEvent().observe(owner, new C506960Jnf(AFLambdaS380S0000000_22.get$arr$(131)));
            eventHub.observeException(owner, new AObjectS160S0100000_22(this, 179));
            jj();
        }
    }

    public final Pair<String, Long> xi(Room room) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String compoundStreamData;
        Boolean boolValueOf;
        String strCj;
        Boolean boolValueOf2;
        ILivePlayerClient iLivePlayerClient;
        C0ZV8 c0zv8 = IPaidLiveTraceMonitor.LIZ;
        String strLIZIZ = FunctoolsKt.LIZIZ(c0zv8);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbsPlayerWidget changeStreamUrl: start change url ");
        if (room != null) {
            compoundStreamData = room.getCompoundStreamData();
        } else {
            compoundStreamData = null;
        }
        sb.append(compoundStreamData);
        sb.append(", isPlaying ");
        ILivePlayerClient iLivePlayerClient2 = this.u;
        if (iLivePlayerClient2 != null) {
            boolValueOf = Boolean.valueOf(iLivePlayerClient2.isPlaying());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append("，isPreviewing ");
        sb.append(this.C);
        C1EWF.LIZIZ(4, strLIZIZ, StringBuilderCache.release(sb));
        if (room != null && (this.C || ((iLivePlayerClient = this.u) != null && iLivePlayerClient.isPlaying()))) {
            if (!Eh().ql1().getValue().booleanValue()) {
                String strLIZIZ2 = FunctoolsKt.LIZIZ(c0zv8);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("AbsPlayerWidget changeStreamUrl: fail because isPlaying ");
                ILivePlayerClient iLivePlayerClient3 = this.u;
                if (iLivePlayerClient3 != null) {
                    boolValueOf2 = Boolean.valueOf(iLivePlayerClient3.isPlaying());
                } else {
                    boolValueOf2 = null;
                }
                sb2.append(boolValueOf2);
                sb2.append(", isAlive ");
                sb2.append(Eh().ql1().getValue().booleanValue());
                C1EWF.LIZIZ(4, strLIZIZ2, StringBuilderCache.release(sb2));
                return null;
            }
            ILivePlayerClient iLivePlayerClient4 = this.u;
            if (iLivePlayerClient4 != null && iLivePlayerClient4.isPlaying()) {
                ILivePlayerClient iLivePlayerClient5 = this.u;
                if (iLivePlayerClient5 == null || (strCj = cj(room)) == null) {
                    return null;
                }
                try {
                    iLivePlayerClient5.switchStreamData(strCj);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.li.pre2.wid.abs11", "chastr1ur", "java/lang/Exception", ProfileManager.VERSION);
                    String strLIZIZ3 = FunctoolsKt.LIZIZ(IPaidLiveTraceMonitor.LIZ);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("feed preview switchStreamData: ");
                    sb3.append(e.getMessage());
                    C1EWF.LIZIZ(4, strLIZIZ3, StringBuilderCache.release(sb3));
                }
                sj("switch_stream_data");
                Bj(iLivePlayerClient5.getLifecycleOwner());
                C1EWF.LIZIZ(4, FunctoolsKt.LIZIZ(IPaidLiveTraceMonitor.LIZ), "AbsPlayerWidget changeStreamUrl: playing, switch stream data");
                return new Pair<>("switch_stream_data", Long.valueOf(System.currentTimeMillis()));
            }
            LivePlayerView livePlayerView = this.f7909t;
            if (livePlayerView != null) {
                livePlayerView.disableDelayStopOrRelease();
            }
            ILivePlayerClient iLivePlayerClient6 = this.u;
            if (iLivePlayerClient6 != null) {
                iLivePlayerClient6.stop();
            }
            LiveRequest liveRequestVi = vi("refresh_stream");
            if (liveRequestVi == null) {
                return null;
            }
            C1EWF.LIZIZ(4, FunctoolsKt.LIZIZ(c0zv8), "AbsPlayerWidget changeStreamUrl: not playing, restart pull stream");
            ILivePlayerClient iLivePlayerClient7 = this.u;
            if (iLivePlayerClient7 != null) {
                iLivePlayerClient7.stream(liveRequestVi, new ALambdaS906S0100000_22(this, 278));
            }
            sj("start_pull");
            return new Pair<>("start_pull", Long.valueOf(System.currentTimeMillis()));
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x020c, code lost:
    
        if (r10.LIZIZ != false) goto L170;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02ba A[PHI: r7 r9
      0x02ba: PHI (r7v10 boolean) = (r7v9 boolean), (r7v13 boolean), (r7v13 boolean) binds: [B:158:0x02b5, B:143:0x0297, B:145:0x02a1] A[DONT_GENERATE, DONT_INLINE]
      0x02ba: PHI (r9v10 java.lang.Comparable) = (r9v9 java.lang.Comparable), (r9v15 java.lang.Comparable), (r9v15 java.lang.Comparable) binds: [B:158:0x02b5, B:143:0x0297, B:145:0x02a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02ec A[PHI: r7 r9
      0x02ec: PHI (r7v17 boolean) = (r7v7 boolean), (r7v18 boolean) binds: [B:167:0x02e4, B:170:0x02ea] A[DONT_GENERATE, DONT_INLINE]
      0x02ec: PHI (r9v19 java.lang.Comparable) = (r9v7 java.lang.Comparable), (r9v20 java.lang.Comparable) binds: [B:167:0x02e4, B:170:0x02ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0098 A[PHI: r7 r9
      0x0098: PHI (r7v4 boolean) = (r7v0 boolean), (r7v7 boolean), (r7v17 boolean) binds: [B:29:0x0096, B:167:0x02e4, B:175:0x02f8] A[DONT_GENERATE, DONT_INLINE]
      0x0098: PHI (r9v4 java.lang.Comparable) = (r9v0 java.lang.Comparable), (r9v7 java.lang.Comparable), (r9v19 java.lang.Comparable) binds: [B:29:0x0096, B:167:0x02e4, B:175:0x02f8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0157 A[PHI: r8
      0x0157: PHI (r8v3 X.0ZUl) = (r8v4 X.0ZUl), (r8v4 X.0ZUl), (r8v4 X.0ZUl), (r8v6 X.0ZUl) binds: [B:24:0x0086, B:26:0x008e, B:28:0x0094, B:20:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.C903750ZQs Vi(com.bytedance.android.livesdkapi.depend.model.live.Room r30) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 865
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.livesdk.preview.widgets.AbsPlayerWidget.Vi(com.bytedance.android.livesdkapi.depend.model.live.Room):X.0ZQs");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0020 A[PHI: r0
      0x0020: PHI (r0v5 java.lang.Object) = (r0v4 java.lang.Object), (r0v10 java.lang.Object) binds: [B:12:0x002b, B:7:0x001e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object Oi(java.lang.Object r1, java.lang.String r2) {
        /*
            java.lang.String r0 = "settingKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "defaultValue"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = X.C903890ZRg.LIZ
            if (r0 == 0) goto L21
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.base.common.ServiceCache.LIZ
            java.lang.Class<X.0a5L> r0 = X.InterfaceC925600a5L.class
            X.0698 r0 = com.ss.android.ugc.aweme.base.common.ServiceCache.LIZIZ(r0)
            X.0a5L r0 = (X.InterfaceC925600a5L) r0
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r0.getLiveSettingValue(r2, r1)
            if (r0 == 0) goto L2e
        L20:
            return r0
        L21:
            com.bytedance.android.livesdkapi.service.ILiveService r0 = com.bytedance.android.livesdkapi.TTLiveService.getLiveService()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r0.getLiveSettingValue(r2, r1)
            if (r0 != 0) goto L20
            return r1
        L2e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.livesdk.preview.widgets.AbsPlayerWidget.Oi(java.lang.Object, java.lang.String):java.lang.Object");
    }

    public final void Lj(String str, Pair pair) {
        InterfaceC1616790s4A<C0ZO6> interfaceC1616790s4ABl1;
        C0ZVG c0zvg = this.M;
        if (c0zvg != null) {
            c0zvg.g = ((Number) pair.getFirst()).intValue();
        }
        C0ZVG c0zvg2 = this.M;
        if (c0zvg2 != null) {
            c0zvg2.h = ((Number) pair.getSecond()).intValue();
        }
        C0ZVG c0zvg3 = this.M;
        if (c0zvg3 != null && (interfaceC1616790s4ABl1 = c0zvg3.bl1()) != null) {
            interfaceC1616790s4ABl1.LIZ(new C0ZOA(pair));
        }
        ui(str);
    }

    @Override // X.InterfaceC927730a8m
    public final void Z7(String msg, boolean z) {
        Float fValueOf;
        IRenderView renderView;
        View selfView;
        IRenderView renderView2;
        View selfView2;
        LivePlayerView livePlayerView;
        LivePlayerView livePlayerView2;
        IRenderView renderView3;
        IRenderView renderView4;
        ILivePlayerClient iLivePlayerClient;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (this.B || (((Boolean) LivePreviewSurfaceviewScrollingShowOpt.LIZ.getValue()).booleanValue() && LivePreviewSurfaceviewHeightOpt.LIZ())) {
            if (z && !this.P) {
                return;
            }
            if (((Boolean) LivePreviewSurfaceviewScrollingShowOpt.LIZ.getValue()).booleanValue() && LivePreviewSurfaceviewHeightOpt.LIZ() && !isVisible()) {
                return;
            }
            LivePlayerView livePlayerView3 = this.f7909t;
            Long lValueOf = null;
            if (livePlayerView3 != null) {
                fValueOf = Float.valueOf(livePlayerView3.getTranslationX());
            } else {
                fValueOf = null;
            }
            if (!Intrinsics.areEqual(fValueOf, 0.0f) && (iLivePlayerClient = this.u) != null) {
                iLivePlayerClient.callLog("attachSurfaceViewFromWindow");
            }
            LivePlayerView livePlayerView4 = this.f7909t;
            if (livePlayerView4 != null && (renderView = livePlayerView4.getRenderView()) != null && (selfView = renderView.getSelfView()) != null && (selfView instanceof SurfaceView)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(msg);
                sb.append(":attachSurfaceViewFromWindow,room_id:");
                Room room = this.o;
                if (room != null) {
                    lValueOf = Long.valueOf(room.getId());
                }
                sb.append(lValueOf);
                C1EWF.LIZIZ(4, "AbsPlayerWidget", StringBuilderCache.release(sb));
                ILiveService liveService = TTLiveService.getLiveService();
                if (liveService != null && liveService.shouldUseNewLivePlayerLayout()) {
                    LivePlayerView livePlayerView5 = this.f7909t;
                    if (livePlayerView5 != null) {
                        livePlayerView5.setTranslationX(0.0f);
                    }
                } else {
                    LivePlayerView livePlayerView6 = this.f7909t;
                    if (livePlayerView6 != null && (renderView2 = livePlayerView6.getRenderView()) != null && (selfView2 = renderView2.getSelfView()) != null) {
                        selfView2.setTranslationX(0.0f);
                    }
                }
                if (Build.VERSION.SDK_INT >= 33 && C209200kZ.LIZ && (((livePlayerView = this.f7909t) == null || (renderView4 = livePlayerView.getRenderView()) == null || renderView4.getVisibility() != 0) && (livePlayerView2 = this.f7909t) != null && (renderView3 = livePlayerView2.getRenderView()) != null)) {
                    renderView3.setVisibility(0);
                }
                if (LivePreviewSurfaceviewHeightOpt.LIZ()) {
                    zi((SurfaceRenderView) selfView);
                }
            }
        }
    }

    public final void yi(String str, boolean z) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Rect rect;
        IRenderView renderView;
        IRenderView renderView2;
        View selfView;
        IRenderView renderView3;
        IRenderView renderView4;
        View selfView2;
        Object obj;
        Field declaredField;
        Lazy lazy = LivePreviewSurfaceCheckConfigExp.LIZIZ;
        if (!((C904740ZUn) lazy.getValue()).LIZJ()) {
            return;
        }
        if (((C904740ZUn) lazy.getValue()).LIZIZ() && this.C) {
            return;
        }
        LivePlayerView livePlayerView = this.f7909t;
        Long lValueOf = null;
        if (livePlayerView != null && (renderView4 = livePlayerView.getRenderView()) != null && (selfView2 = renderView4.getSelfView()) != null && (selfView2 instanceof SurfaceView)) {
            try {
                Class<? super Object> superclass = selfView2.getClass().getSuperclass();
                if (superclass != null && (declaredField = superclass.getDeclaredField("mRTLastReportedPosition")) != null) {
                    declaredField.setAccessible(true);
                    obj = declaredField.get(selfView2);
                } else {
                    obj = null;
                }
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.graphics.Rect");
                rect = (Rect) obj;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.li.pre2.wid.abs11", "gsurvpos1", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            rect = null;
        }
        int screenWidth = DeviceUtils.getScreenWidth(this.context);
        if (rect == null) {
            return;
        }
        if ((!((Boolean) LivePreviewSurfaceViewCheckAbnormalHeightOpt.LIZ.getValue()).booleanValue() || (rect.centerX() > 0 && rect.centerY() > 0)) && rect.centerX() < screenWidth) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(',');
            Room room = this.o;
            if (room != null) {
                lValueOf = Long.valueOf(room.getId());
            }
            sb.append(lValueOf);
            sb.append(",abnormal case, unselected SurfaceView still on screen, try set INVISIBLE/VISIBLE ");
            sb.append(rect);
            C1EWF.LIZIZ(6, "AbsPlayerWidget", StringBuilderCache.release(sb));
            LivePlayerView livePlayerView2 = this.f7909t;
            if (livePlayerView2 != null && (renderView3 = livePlayerView2.getRenderView()) != null) {
                renderView3.setVisibility(4);
            }
            Hj(8);
            if (((Boolean) LivePreviewSurfaceViewCheckAbnormalVisibleOpt.LIZ.getValue()).booleanValue() && !z) {
                LivePlayerView livePlayerView3 = this.f7909t;
                if (livePlayerView3 != null && (renderView2 = livePlayerView3.getRenderView()) != null && (selfView = renderView2.getSelfView()) != null) {
                    TimonTransmit.android_view_View_postDelayed(selfView, new Runnable() { // from class: X.0ZMR
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IRenderView renderView5;
                            LivePlayerView livePlayerView4 = this.a.f7909t;
                            if (livePlayerView4 != null && (renderView5 = livePlayerView4.getRenderView()) != null) {
                                renderView5.setVisibility(0);
                            }
                            this.a.Hj(0);
                        }
                    }, 100L);
                    return;
                }
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                return;
            }
            LivePlayerView livePlayerView4 = this.f7909t;
            if (livePlayerView4 != null && (renderView = livePlayerView4.getRenderView()) != null) {
                renderView.setVisibility(0);
            }
            Hj(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x028a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ij(final android.content.Context r10, com.bytedance.android.livesdkapi.depend.model.live.Room r11) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.livesdk.preview.widgets.AbsPlayerWidget.ij(android.content.Context, com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }
}
