package com.bytedance.android.livesdk.player;

import X.AbstractC909510ZfO;
import X.C0ZXV;
import X.C0ZXW;
import X.C0ZYA;
import X.C0ZYB;
import X.C0ZYG;
import X.C0ZYS;
import X.C0ZYT;
import X.C0ZYW;
import X.C0ZYX;
import X.C903550ZPy;
import X.C903600ZQd;
import X.C905480ZXj;
import X.C905560ZXr;
import X.C905610ZXw;
import X.C905650ZYa;
import X.C905660ZYb;
import X.C905670ZYc;
import X.C905680ZYd;
import X.C905720ZYh;
import X.C905790ZYo;
import X.C906560Zad;
import X.C906630Zak;
import X.C909460ZfJ;
import X.C909480ZfL;
import X.C909490ZfM;
import X.InterfaceC905830ZYs;
import X.InterfaceC906570Zae;
import android.content.Context;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.android.livesdk.player.Event;
import com.bytedance.android.livesdk.player.PlayerStateMachine;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.monitor.LivePlayerExceptionLogger;
import com.bytedance.android.livesdk.player.statehandler.BackgroundStateHandler;
import com.bytedance.android.livesdk.player.statehandler.BindRenderViewStateHandler;
import com.bytedance.android.livesdk.player.statehandler.PlayingStateHandler;
import com.bytedance.android.livesdk.player.statehandler.PreparingStateHandler;
import com.bytedance.android.livesdkapi.model.PlayerBlackScreenMonitorConfig;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerModularizationConfig;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.android.livesdkapi.view.TextureRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.xiaomi.push.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS598S0200000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS959S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LivePlayerStateMachine {
    public final C905480ZXj LIZ;
    public InterfaceC906570Zae LIZIZ;
    public final BindRenderViewStateHandler LIZJ;
    public final PreparingStateHandler LIZLLL;
    public final PlayingStateHandler LJ;
    public final BackgroundStateHandler LJFF;
    public final C0ZYW LJI;
    public final C0ZXW LJII;
    public final C0ZYX LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final PlayerStateMachine<State, Event, C0ZYG> LJIIJ;

    public final State LIZIZ() {
        State state = this.LJIIJ.LIZIZ.get();
        Intrinsics.checkNotNullExpressionValue(state, "get(...)");
        return state;
    }

    public static void LIZJ(final PlayerStateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder) {
        stateDefinitionBuilder.LIZIZ(C906560Zad.LIZ(Event.Prepare.Reset.class), new Function2<Object, Event.Prepare.Reset, C909480ZfL<? extends State, ? extends C0ZYG>>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$onResetPrepare$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ C909480ZfL<? extends State, ? extends C0ZYG> invoke(Object obj, Event.Prepare.Reset reset) {
                State on = (State) obj;
                Event.Prepare.Reset it = reset;
                Intrinsics.checkNotNullParameter(on, "$this$on");
                Intrinsics.checkNotNullParameter(it, "it");
                PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<Object> stateDefinitionBuilder2 = stateDefinitionBuilder;
                State.Preparing preparing = new State.Preparing(true, true, false, false);
                C0ZXV c0zxv = new C0ZXV(true, true, false, false, true, false, 224);
                stateDefinitionBuilder2.getClass();
                return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, preparing, c0zxv);
            }
        });
    }

    public static C0ZXV LIZ(State.Preparing preparing) {
        return new C0ZXV(preparing.getRenderViewBound(), preparing.getSurfaceReady(), preparing.getPlayerPrepared(), preparing.getFirstFrame(), false, false, ReportExperiment.MASK_REPORT);
    }

    public static void LIZLLL(final PlayerStateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder) {
        stateDefinitionBuilder.LIZIZ(C906560Zad.LIZ(Event.Stop.class), new Function2<Object, Event.Stop, C909480ZfL<? extends State, ? extends C0ZYG>>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$onStopOrRelease$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ C909480ZfL<? extends State, ? extends C0ZYG> invoke(Object obj, Event.Stop stop) {
                State on = (State) obj;
                Event.Stop it = stop;
                Intrinsics.checkNotNullParameter(on, "$this$on");
                Intrinsics.checkNotNullParameter(it, "it");
                PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<Object> stateDefinitionBuilder2 = stateDefinitionBuilder;
                State.Stopped stopped = State.Stopped.INSTANCE;
                C0ZYG c0zyg = new C0ZYG() { // from class: X.0ZYd
                };
                stateDefinitionBuilder2.getClass();
                return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, stopped, c0zyg);
            }
        });
        stateDefinitionBuilder.LIZIZ(C906560Zad.LIZ(Event.Release.class), new Function2<Object, Event.Release, C909480ZfL<? extends State, ? extends C0ZYG>>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$onStopOrRelease$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ C909480ZfL<? extends State, ? extends C0ZYG> invoke(Object obj, Event.Release release) {
                State on = (State) obj;
                Event.Release it = release;
                Intrinsics.checkNotNullParameter(on, "$this$on");
                Intrinsics.checkNotNullParameter(it, "it");
                PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<Object> stateDefinitionBuilder2 = stateDefinitionBuilder;
                State.Released released = State.Released.INSTANCE;
                C905670ZYc c905670ZYc = new C905670ZYc();
                stateDefinitionBuilder2.getClass();
                return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, released, c905670ZYc);
            }
        });
    }

    public LivePlayerStateMachine(C905480ZXj context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        BindRenderViewStateHandler bindRenderViewStateHandler = new BindRenderViewStateHandler(context, this);
        this.LIZJ = bindRenderViewStateHandler;
        this.LIZLLL = new PreparingStateHandler(context, this, bindRenderViewStateHandler);
        this.LJ = new PlayingStateHandler(context, this);
        this.LJFF = new BackgroundStateHandler(context, this);
        this.LJI = new C0ZYW(context);
        this.LJII = new C0ZXW(context);
        this.LJIIIIZZ = new C0ZYX(context);
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new Function0<C905560ZXr>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$applicationBackgroundObserver$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [X.0ZXr] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C905560ZXr invoke() {
                final LivePlayerStateMachine livePlayerStateMachine = this.this$0;
                return new ByteXGenericLifecycleObserver() { // from class: X.0ZXr
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_STOP) {
                            onBackground();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
                    public final void onBackground() {
                        BackgroundStateHandler backgroundStateHandler;
                        C905480ZXj c905480ZXj;
                        LiveRequest liveRequest;
                        if ((livePlayerStateMachine.LIZIZ() instanceof State.Background) && (liveRequest = (c905480ZXj = (backgroundStateHandler = livePlayerStateMachine.LJFF).LIZ).i) != null && liveRequest.LIZLLL != null && c905480ZXj.q) {
                            c905480ZXj.LIZIZ("stop player on background 4g", true);
                            backgroundStateHandler.LIZIZ.LJ(Event.Stop.INSTANCE);
                            backgroundStateHandler.LIZ.g.getEventHub().getBackgroundStopIn4G().setValue(Boolean.TRUE);
                        }
                    }
                };
            }
        });
        Function1<PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>, Unit> function1 = new Function1<PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>, Unit>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$stateMachine$1
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [STATE, com.bytedance.android.livesdk.player.State$Preparing] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PlayerStateMachine.GraphBuilder<State, Event, C0ZYG> graphBuilder) {
                PlayerStateMachine.GraphBuilder<State, Event, C0ZYG> create = graphBuilder;
                Intrinsics.checkNotNullParameter(create, "$this$create");
                ?? preparing = new State.Preparing(false, false, false, false);
                create.getClass();
                create.LIZ = preparing;
                final LivePlayerStateMachine livePlayerStateMachine = this.this$0;
                livePlayerStateMachine.getClass();
                create.LIZ(C906560Zad.LIZ(State.Preparing.class), new Function1<PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Preparing>, Unit>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$statePrepare$1
                    {
                        super(1);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Preparing> stateDefinitionBuilder) {
                        final PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Preparing> state = stateDefinitionBuilder;
                        Intrinsics.checkNotNullParameter(state, "$this$state");
                        state.LIZIZ(C906560Zad.LIZ(Event.Prepare.Reset.class), new Function2<State.Preparing, Event.Prepare.Reset, C909480ZfL<? extends State, ? extends C0ZYG>>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$statePrepare$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ C909480ZfL<? extends State, ? extends C0ZYG> invoke(State.Preparing preparing2, Event.Prepare.Reset reset) {
                                State.Preparing on = preparing2;
                                Event.Prepare.Reset it = reset;
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Preparing> stateDefinitionBuilder2 = state;
                                State.Preparing preparing3 = new State.Preparing(on.getRenderViewBound(), on.getSurfaceReady(), false, false);
                                C0ZXV c0zxv = new C0ZXV(on.getRenderViewBound(), on.getSurfaceReady(), false, false, true, false, 224);
                                stateDefinitionBuilder2.getClass();
                                return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, preparing3, c0zxv);
                            }
                        });
                        state.LIZIZ(C906560Zad.LIZ(Event.Prepare.PreCreateSurface.class), new Function2<State.Preparing, Event.Prepare.PreCreateSurface, C909480ZfL<? extends State, ? extends C0ZYG>>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$statePrepare$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ C909480ZfL<? extends State, ? extends C0ZYG> invoke(State.Preparing preparing2, Event.Prepare.PreCreateSurface preCreateSurface) {
                                State.Preparing on = preparing2;
                                Event.Prepare.PreCreateSurface it = preCreateSurface;
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Preparing> stateDefinitionBuilder2 = state;
                                C0ZXV c0zxv = new C0ZXV(false, false, false, false, false, true, 223);
                                stateDefinitionBuilder2.getClass();
                                return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, on, c0zxv);
                            }
                        });
                        final LivePlayerStateMachine livePlayerStateMachine2 = livePlayerStateMachine;
                        state.LIZIZ(C906560Zad.LIZ(Event.Prepare.RenderViewBound.class), new Function2<State.Preparing, Event.Prepare.RenderViewBound, C909480ZfL<? extends State, ? extends C0ZYG>>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$statePrepare$1.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ C909480ZfL<? extends State, ? extends C0ZYG> invoke(State.Preparing preparing2, Event.Prepare.RenderViewBound renderViewBound) {
                                State.Preparing on = preparing2;
                                Event.Prepare.RenderViewBound it = renderViewBound;
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                State.Preparing preparing3 = new State.Preparing(true, on.getSurfaceReady(), on.getPlayerPrepared(), on.getFirstFrame());
                                PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Preparing> stateDefinitionBuilder2 = state;
                                livePlayerStateMachine2.getClass();
                                C0ZXV c0zxvLIZ = LivePlayerStateMachine.LIZ(preparing3);
                                stateDefinitionBuilder2.getClass();
                                return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, preparing3, c0zxvLIZ);
                            }
                        });
                        final LivePlayerStateMachine livePlayerStateMachine3 = livePlayerStateMachine;
                        state.LIZIZ(C906560Zad.LIZ(Event.Prepare.SurfaceReady.class), new Function2<State.Preparing, Event.Prepare.SurfaceReady, C909480ZfL<? extends State, ? extends C0ZYG>>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$statePrepare$1.4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ C909480ZfL<? extends State, ? extends C0ZYG> invoke(State.Preparing preparing2, Event.Prepare.SurfaceReady surfaceReady) {
                                State.Preparing on = preparing2;
                                Event.Prepare.SurfaceReady it = surfaceReady;
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                State.Preparing preparing3 = new State.Preparing(on.getRenderViewBound(), true, on.getPlayerPrepared(), on.getFirstFrame());
                                PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Preparing> stateDefinitionBuilder2 = state;
                                livePlayerStateMachine3.getClass();
                                C0ZXV c0zxvLIZ = LivePlayerStateMachine.LIZ(preparing3);
                                stateDefinitionBuilder2.getClass();
                                return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, preparing3, c0zxvLIZ);
                            }
                        });
                        final LivePlayerStateMachine livePlayerStateMachine4 = livePlayerStateMachine;
                        state.LIZIZ(C906560Zad.LIZ(Event.Prepare.PlayerPrepared.class), new Function2<State.Preparing, Event.Prepare.PlayerPrepared, C909480ZfL<? extends State, ? extends C0ZYG>>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$statePrepare$1.5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ C909480ZfL<? extends State, ? extends C0ZYG> invoke(State.Preparing preparing2, Event.Prepare.PlayerPrepared playerPrepared) {
                                State.Preparing on = preparing2;
                                Event.Prepare.PlayerPrepared it = playerPrepared;
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                State.Preparing preparing3 = new State.Preparing(on.getRenderViewBound(), on.getSurfaceReady(), true, on.getFirstFrame());
                                PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Preparing> stateDefinitionBuilder2 = state;
                                livePlayerStateMachine4.getClass();
                                C0ZXV c0zxvLIZ = LivePlayerStateMachine.LIZ(preparing3);
                                stateDefinitionBuilder2.getClass();
                                return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, preparing3, c0zxvLIZ);
                            }
                        });
                        Event.Prepare.FirstFrame firstFrame = Event.Prepare.FirstFrame.INSTANCE;
                        final LivePlayerStateMachine livePlayerStateMachine5 = livePlayerStateMachine;
                        Function2<State.Preparing, Event.Prepare.FirstFrame, C909480ZfL<? extends State, ? extends C0ZYG>> function2 = new Function2<State.Preparing, Event.Prepare.FirstFrame, C909480ZfL<? extends State, ? extends C0ZYG>>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$statePrepare$1.6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ C909480ZfL<? extends State, ? extends C0ZYG> invoke(State.Preparing preparing2, Event.Prepare.FirstFrame firstFrame2) {
                                State.Preparing on = preparing2;
                                Event.Prepare.FirstFrame it = firstFrame2;
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                State.Preparing preparing3 = new State.Preparing(on.getRenderViewBound(), on.getSurfaceReady(), on.getPlayerPrepared(), true);
                                PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Preparing> stateDefinitionBuilder2 = state;
                                livePlayerStateMachine5.getClass();
                                C0ZXV c0zxvLIZ = LivePlayerStateMachine.LIZ(preparing3);
                                stateDefinitionBuilder2.getClass();
                                return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, preparing3, c0zxvLIZ);
                            }
                        };
                        PlayerStateMachine.Matcher<Event, ? extends E> matcherLIZ = C906560Zad.LIZ(Event.Prepare.FirstFrame.class);
                        matcherLIZ.LIZIZ.add(new ALambdaS885S0100000_1(new ALambdaS906S0100000_22(firstFrame, 248), (Function1<? super Boolean, Unit>) 22));
                        state.LIZIZ(matcherLIZ, function2);
                        final LivePlayerStateMachine livePlayerStateMachine6 = livePlayerStateMachine;
                        state.LIZIZ(C906560Zad.LIZ(Event.Start.class), new Function2<State.Preparing, Event.Start, C909480ZfL<? extends State, ? extends C0ZYG>>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$statePrepare$1.7
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ C909480ZfL<? extends State, ? extends C0ZYG> invoke(State.Preparing preparing2, Event.Start start) {
                                State.Preparing on = preparing2;
                                Event.Start it = start;
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Preparing> stateDefinitionBuilder2 = state;
                                boolean z = false;
                                State.Playing playing = new State.Playing(false);
                                LiveRequest liveRequest = livePlayerStateMachine6.LIZ.i;
                                if (liveRequest != null) {
                                    z = liveRequest.LJIIIZ;
                                }
                                C0ZYB c0zyb = new C0ZYB(z);
                                stateDefinitionBuilder2.getClass();
                                return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, playing, c0zyb);
                            }
                        });
                        livePlayerStateMachine.getClass();
                        LivePlayerStateMachine.LIZLLL(state);
                        return Unit.INSTANCE;
                    }
                });
                final LivePlayerStateMachine livePlayerStateMachine2 = this.this$0;
                livePlayerStateMachine2.getClass();
                create.LIZ(C906560Zad.LIZ(State.Playing.class), new Function1<PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Playing>, Unit>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$statePlaying$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Playing> stateDefinitionBuilder) {
                        final PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Playing> state = stateDefinitionBuilder;
                        Intrinsics.checkNotNullParameter(state, "$this$state");
                        final LivePlayerStateMachine livePlayerStateMachine3 = livePlayerStateMachine2;
                        state.LIZIZ(C906560Zad.LIZ(Event.Start.class), new Function2<State.Playing, Event.Start, C909480ZfL<? extends State, ? extends C0ZYG>>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$statePlaying$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ C909480ZfL<? extends State, ? extends C0ZYG> invoke(State.Playing playing, Event.Start start) {
                                boolean z;
                                State.Playing on = playing;
                                Event.Start it = start;
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Playing> stateDefinitionBuilder2 = state;
                                LiveRequest liveRequest = livePlayerStateMachine3.LIZ.i;
                                if (liveRequest != null) {
                                    z = liveRequest.LJIIIZ;
                                } else {
                                    z = false;
                                }
                                C0ZYB c0zyb = new C0ZYB(z);
                                stateDefinitionBuilder2.getClass();
                                return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, on, c0zyb);
                            }
                        });
                        state.LIZIZ(C906560Zad.LIZ(Event.Pause.class), new Function2<State.Playing, Event.Pause, C909480ZfL<? extends State, ? extends C0ZYG>>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$statePlaying$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ C909480ZfL<? extends State, ? extends C0ZYG> invoke(State.Playing playing, Event.Pause pause) {
                                State.Playing on = playing;
                                Event.Pause it = pause;
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Playing> stateDefinitionBuilder2 = state;
                                State.Paused paused = State.Paused.INSTANCE;
                                C0ZYG c0zyg = new C0ZYG() { // from class: X.0ZYa
                                };
                                stateDefinitionBuilder2.getClass();
                                return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, paused, c0zyg);
                            }
                        });
                        state.LIZIZ(C906560Zad.LIZ(Event.Mute.class), new Function2<State.Playing, Event.Mute, C909480ZfL<? extends State, ? extends C0ZYG>>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$statePlaying$1.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ C909480ZfL<? extends State, ? extends C0ZYG> invoke(State.Playing playing, Event.Mute mute) {
                                State.Playing on = playing;
                                Event.Mute it = mute;
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                if (on.getMuted()) {
                                    return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZ(state, on);
                                }
                                PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Playing> stateDefinitionBuilder2 = state;
                                State.Playing playing2 = new State.Playing(true);
                                C0ZYB c0zyb = new C0ZYB(true);
                                stateDefinitionBuilder2.getClass();
                                return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, playing2, c0zyb);
                            }
                        });
                        state.LIZIZ(C906560Zad.LIZ(Event.UnMute.class), new Function2<State.Playing, Event.UnMute, C909480ZfL<? extends State, ? extends C0ZYG>>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$statePlaying$1.4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ C909480ZfL<? extends State, ? extends C0ZYG> invoke(State.Playing playing, Event.UnMute unMute) {
                                State.Playing on = playing;
                                Event.UnMute it = unMute;
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                if (!on.getMuted()) {
                                    return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZ(state, on);
                                }
                                PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Playing> stateDefinitionBuilder2 = state;
                                State.Playing playing2 = new State.Playing(false);
                                C0ZYB c0zyb = new C0ZYB(false);
                                stateDefinitionBuilder2.getClass();
                                return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, playing2, c0zyb);
                            }
                        });
                        final LivePlayerStateMachine livePlayerStateMachine4 = livePlayerStateMachine2;
                        state.LIZIZ(C906560Zad.LIZ(Event.Background.class), new Function2<State.Playing, Event.Background, C909480ZfL<? extends State, ? extends C0ZYG>>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$statePlaying$1.5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ C909480ZfL<? extends State, ? extends C0ZYG> invoke(State.Playing playing, Event.Background background) {
                                boolean muted;
                                State.Playing on = playing;
                                Event.Background it = background;
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                if (((PlayerConfig) LivePlayerService.INSTANCE.getConfig(PlayerConfig.class)).getFixBackgroundMute()) {
                                    LiveRequest liveRequest = livePlayerStateMachine4.LIZ.i;
                                    if (liveRequest != null) {
                                        muted = liveRequest.LJIIIZ;
                                    } else {
                                        muted = false;
                                    }
                                } else {
                                    muted = on.getMuted();
                                }
                                PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Playing> stateDefinitionBuilder2 = state;
                                State.Background background2 = new State.Background(muted);
                                C0ZYA c0zya = new C0ZYA(muted);
                                stateDefinitionBuilder2.getClass();
                                return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, background2, c0zya);
                            }
                        });
                        state.LIZIZ(C906560Zad.LIZ(Event.Prepare.RenderViewBound.class), new ALambdaS959S0100000_22(state, (PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Background>) 21));
                        state.LIZIZ(C906560Zad.LIZ(Event.ChangeRenderView.class), new ALambdaS959S0100000_22(state, (PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Background>) 22));
                        livePlayerStateMachine2.getClass();
                        LivePlayerStateMachine.LIZJ(state);
                        livePlayerStateMachine2.getClass();
                        LivePlayerStateMachine.LIZLLL(state);
                        return Unit.INSTANCE;
                    }
                });
                final LivePlayerStateMachine livePlayerStateMachine3 = this.this$0;
                livePlayerStateMachine3.getClass();
                create.LIZ(C906560Zad.LIZ(State.Background.class), new Function1<PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Background>, Unit>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$stateBackground$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Background> stateDefinitionBuilder) {
                        final PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Background> state = stateDefinitionBuilder;
                        Intrinsics.checkNotNullParameter(state, "$this$state");
                        state.LIZIZ(C906560Zad.LIZ(Event.Foreground.class), new Function2<State.Background, Event.Foreground, C909480ZfL<? extends State, ? extends C0ZYG>>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$stateBackground$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ C909480ZfL<? extends State, ? extends C0ZYG> invoke(State.Background background, Event.Foreground foreground) {
                                State.Background on = background;
                                Event.Foreground it = foreground;
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Background> stateDefinitionBuilder2 = state;
                                State.Playing playing = new State.Playing(false);
                                C0ZYB c0zyb = new C0ZYB(false);
                                stateDefinitionBuilder2.getClass();
                                return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, playing, c0zyb);
                            }
                        });
                        state.LIZIZ(C906560Zad.LIZ(Event.Start.class), new Function2<State.Background, Event.Start, C909480ZfL<? extends State, ? extends C0ZYG>>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$stateBackground$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ C909480ZfL<? extends State, ? extends C0ZYG> invoke(State.Background background, Event.Start start) {
                                State.Background on = background;
                                Event.Start it = start;
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Background> stateDefinitionBuilder2 = state;
                                State.Playing playing = new State.Playing(false);
                                C0ZYB c0zyb = new C0ZYB(false);
                                stateDefinitionBuilder2.getClass();
                                return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, playing, c0zyb);
                            }
                        });
                        state.LIZIZ(C906560Zad.LIZ(Event.Mute.class), new Function2<State.Background, Event.Mute, C909480ZfL<? extends State, ? extends C0ZYG>>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$stateBackground$1.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ C909480ZfL<? extends State, ? extends C0ZYG> invoke(State.Background background, Event.Mute mute) {
                                State.Background on = background;
                                Event.Mute it = mute;
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                if (on.getMuted()) {
                                    return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZ(state, on);
                                }
                                PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Background> stateDefinitionBuilder2 = state;
                                State.Background background2 = new State.Background(true);
                                C0ZYA c0zya = new C0ZYA(true);
                                c0zya.LIZ = true;
                                stateDefinitionBuilder2.getClass();
                                return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, background2, c0zya);
                            }
                        });
                        state.LIZIZ(C906560Zad.LIZ(Event.UnMute.class), new Function2<State.Background, Event.UnMute, C909480ZfL<? extends State, ? extends C0ZYG>>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$stateBackground$1.4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ C909480ZfL<? extends State, ? extends C0ZYG> invoke(State.Background background, Event.UnMute unMute) {
                                State.Background on = background;
                                Event.UnMute it = unMute;
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                if (!on.getMuted()) {
                                    return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZ(state, on);
                                }
                                PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Background> stateDefinitionBuilder2 = state;
                                State.Background background2 = new State.Background(false);
                                C0ZYA c0zya = new C0ZYA(false);
                                c0zya.LIZ = true;
                                stateDefinitionBuilder2.getClass();
                                return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, background2, c0zya);
                            }
                        });
                        if (((PlayerModularizationConfig) LivePlayerService.INSTANCE.getConfig(PlayerModularizationConfig.class)).getEnableV2()) {
                            state.LIZIZ(C906560Zad.LIZ(Event.Prepare.RenderViewBound.class), new ALambdaS959S0100000_22(state, (PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Background>) 20));
                        }
                        livePlayerStateMachine3.getClass();
                        LivePlayerStateMachine.LIZJ(state);
                        livePlayerStateMachine3.getClass();
                        LivePlayerStateMachine.LIZLLL(state);
                        return Unit.INSTANCE;
                    }
                });
                final LivePlayerStateMachine livePlayerStateMachine4 = this.this$0;
                livePlayerStateMachine4.getClass();
                create.LIZ(C906560Zad.LIZ(State.Paused.class), new Function1<PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Paused>, Unit>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$statePaused$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Paused> stateDefinitionBuilder) {
                        final PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Paused> state = stateDefinitionBuilder;
                        Intrinsics.checkNotNullParameter(state, "$this$state");
                        final LivePlayerStateMachine livePlayerStateMachine5 = livePlayerStateMachine4;
                        state.LIZIZ(C906560Zad.LIZ(Event.Start.class), new Function2<State.Paused, Event.Start, C909480ZfL<? extends State, ? extends C0ZYG>>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$statePaused$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ C909480ZfL<? extends State, ? extends C0ZYG> invoke(State.Paused paused, Event.Start start) {
                                State.Paused on = paused;
                                Event.Start it = start;
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Paused> stateDefinitionBuilder2 = state;
                                boolean z = false;
                                State.Playing playing = new State.Playing(false);
                                LiveRequest liveRequest = livePlayerStateMachine5.LIZ.i;
                                if (liveRequest != null) {
                                    z = liveRequest.LJIIIZ;
                                }
                                C0ZYB c0zyb = new C0ZYB(z);
                                stateDefinitionBuilder2.getClass();
                                return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, playing, c0zyb);
                            }
                        });
                        livePlayerStateMachine4.getClass();
                        LivePlayerStateMachine.LIZJ(state);
                        livePlayerStateMachine4.getClass();
                        LivePlayerStateMachine.LIZLLL(state);
                        return Unit.INSTANCE;
                    }
                });
                final LivePlayerStateMachine livePlayerStateMachine5 = this.this$0;
                livePlayerStateMachine5.getClass();
                create.LIZ(C906560Zad.LIZ(State.Stopped.class), new Function1<PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Stopped>, Unit>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$stateStopped$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Stopped> stateDefinitionBuilder) {
                        final PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Stopped> state = stateDefinitionBuilder;
                        Intrinsics.checkNotNullParameter(state, "$this$state");
                        state.LIZIZ(C906560Zad.LIZ(Event.Start.class), new Function2<State.Stopped, Event.Start, C909480ZfL<? extends State, ? extends C0ZYG>>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$stateStopped$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ C909480ZfL<? extends State, ? extends C0ZYG> invoke(State.Stopped stopped, Event.Start start) {
                                State.Stopped on = stopped;
                                Event.Start it = start;
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Stopped> stateDefinitionBuilder2 = state;
                                State.Playing playing = new State.Playing(false);
                                C0ZYB c0zyb = new C0ZYB(false);
                                stateDefinitionBuilder2.getClass();
                                return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, playing, c0zyb);
                            }
                        });
                        state.LIZIZ(C906560Zad.LIZ(Event.Release.class), new Function2<State.Stopped, Event.Release, C909480ZfL<? extends State, ? extends C0ZYG>>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$stateStopped$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ C909480ZfL<? extends State, ? extends C0ZYG> invoke(State.Stopped stopped, Event.Release release) {
                                State.Stopped on = stopped;
                                Event.Release it = release;
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Stopped> stateDefinitionBuilder2 = state;
                                State.Released released = State.Released.INSTANCE;
                                C905670ZYc c905670ZYc = new C905670ZYc();
                                stateDefinitionBuilder2.getClass();
                                return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, released, c905670ZYc);
                            }
                        });
                        livePlayerStateMachine5.getClass();
                        LivePlayerStateMachine.LIZJ(state);
                        return Unit.INSTANCE;
                    }
                });
                final LivePlayerStateMachine livePlayerStateMachine6 = this.this$0;
                create.LIZ(C906560Zad.LIZ(State.Released.class), new Function1<PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Released>, Unit>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$stateMachine$1.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Released> stateDefinitionBuilder) {
                        PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Released> state = stateDefinitionBuilder;
                        Intrinsics.checkNotNullParameter(state, "$this$state");
                        state.LIZIZ(C906560Zad.LIZ(Event.Prepare.RenderViewBound.class), new ALambdaS598S0200000_22((PlayerStateMachine.GraphBuilder.StateDefinitionBuilder) state, (PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Released>) livePlayerStateMachine6, (LivePlayerStateMachine) 7));
                        state.LIZIZ(C906560Zad.LIZ(Event.Prepare.Reset.class), new ALambdaS598S0200000_22(livePlayerStateMachine6, (LivePlayerStateMachine) state, (PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Released>) 8));
                        state.LIZIZ(C906560Zad.LIZ(Event.Prepare.PrePrepare.class), new ALambdaS598S0200000_22(livePlayerStateMachine6, (LivePlayerStateMachine) state, (PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Released>) 9));
                        return Unit.INSTANCE;
                    }
                });
                final LivePlayerStateMachine livePlayerStateMachine7 = this.this$0;
                create.LIZJ.add(new Function1<AbstractC909510ZfO<? extends State, ? extends Event, ? extends C0ZYG>, Unit>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$stateMachine$1.2
                    {
                        super(1);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC909510ZfO<? extends State, ? extends Event, ? extends C0ZYG> abstractC909510ZfO) {
                        C909490ZfM c909490ZfM;
                        C0ZYG c0zyg;
                        C909490ZfM c909490ZfM2;
                        Event event;
                        SurfaceView surfaceView;
                        SurfaceHolder holder;
                        TextureView textureView;
                        C905720ZYh livePlayerLogger$live_player_impl_release;
                        LivePlayerExceptionLogger livePlayerExceptionLogger;
                        C906630Zak c906630Zak;
                        C905720ZYh livePlayerLogger$live_player_impl_release2;
                        C905790ZYo c905790ZYo;
                        InterfaceC905830ZYs interfaceC905830ZYs;
                        C905720ZYh livePlayerLogger$live_player_impl_release3;
                        LivePlayerExceptionLogger livePlayerExceptionLogger2;
                        C906630Zak c906630Zak2;
                        C905720ZYh livePlayerLogger$live_player_impl_release4;
                        C905790ZYo c905790ZYo2;
                        InterfaceC905830ZYs interfaceC905830ZYs2;
                        Event.Prepare.Reset reset;
                        String resolution;
                        Event.Prepare.PreCreateSurface preCreateSurface;
                        AbstractC909510ZfO<? extends State, ? extends Event, ? extends C0ZYG> it = abstractC909510ZfO;
                        Intrinsics.checkNotNullParameter(it, "it");
                        boolean z = it instanceof C909490ZfM;
                        Context activity = null;
                        if (z && (c909490ZfM = (C909490ZfM) it) != null && (c0zyg = (C0ZYG) c909490ZfM.LIZLLL) != null && z && (c909490ZfM2 = (C909490ZfM) it) != null && (event = (Event) c909490ZfM2.LIZIZ) != null) {
                            String str = "";
                            if (c0zyg instanceof C0ZXV) {
                                C0ZXV c0zxv = (C0ZXV) c0zyg;
                                if ((event instanceof Event.Prepare.PreCreateSurface) && (preCreateSurface = (Event.Prepare.PreCreateSurface) event) != null) {
                                    activity = preCreateSurface.getActivity();
                                }
                                c0zxv.LJII = activity;
                                if ((event instanceof Event.Prepare.Reset) && (reset = (Event.Prepare.Reset) event) != null && (resolution = reset.getResolution()) != null) {
                                    str = resolution;
                                }
                                c0zxv.LJIIIIZZ = str;
                                livePlayerStateMachine7.LIZLLL.LIZIZ(c0zyg);
                            } else if (c0zyg instanceof C0ZYB) {
                                livePlayerStateMachine7.LJ.LIZ(c0zyg);
                            } else if (c0zyg instanceof C0ZYA) {
                                livePlayerStateMachine7.LJFF.LIZ(c0zyg);
                            } else if (c0zyg instanceof C905650ZYa) {
                                C0ZYW c0zyw = livePlayerStateMachine7.LJI;
                                c0zyw.getClass();
                                C905480ZXj c905480ZXj = c0zyw.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("PausedStateHandler handle() ");
                                sb.append(c0zyg);
                                c905480ZXj.LIZIZ(StringBuilderCache.release(sb), false);
                                ITTLivePlayer iTTLivePlayer = c0zyw.LIZ.f2671m;
                                if (iTTLivePlayer != null) {
                                    iTTLivePlayer.pause();
                                }
                                C903550ZPy.LJ(0L, false, false, new ALambdaS853S0100000_22(c0zyw, 439), 7);
                            } else if (c0zyg instanceof C905680ZYd) {
                                C0ZXW c0zxw = livePlayerStateMachine7.LJII;
                                c0zxw.getClass();
                                C905480ZXj c905480ZXj2 = c0zxw.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("StoppedStateHandler handle() ");
                                sb2.append(c0zyg);
                                c905480ZXj2.LIZIZ(StringBuilderCache.release(sb2), false);
                                if (Intrinsics.areEqual(c0zxw.LIZ.f.LIZJ.getValue(), Boolean.FALSE) && (livePlayerLogger$live_player_impl_release4 = c0zxw.LIZ.g.getLivePlayerLogger$live_player_impl_release()) != null && (c905790ZYo2 = livePlayerLogger$live_player_impl_release4.LJFF) != null && (interfaceC905830ZYs2 = c905790ZYo2.LIZIZ) != null) {
                                    interfaceC905830ZYs2.LIZLLL();
                                }
                                c0zxw.LIZ.g.getEventController().onStop();
                                c0zxw.LIZ.g.getOuterPlayerContext().LJI = null;
                                LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
                                if (((PlayerBlackScreenMonitorConfig) livePlayerService.getConfig(PlayerBlackScreenMonitorConfig.class)).getCheckInStopOrRelease() && !((PlayerBlackScreenMonitorConfig) livePlayerService.getConfig(PlayerBlackScreenMonitorConfig.class)).getCheckBeforeStopOrRelease() && (livePlayerLogger$live_player_impl_release3 = c0zxw.LIZ.g.getLivePlayerLogger$live_player_impl_release()) != null && (livePlayerExceptionLogger2 = livePlayerLogger$live_player_impl_release3.LIZLLL) != null && (c906630Zak2 = livePlayerExceptionLogger2.LIZLLL) != null) {
                                    c906630Zak2.LIZ("stop", false);
                                }
                                C905480ZXj c905480ZXj3 = c0zxw.LIZ;
                                c905480ZXj3.o = true;
                                C0ZYS c0zys = c905480ZXj3.e;
                                if (c0zys != null) {
                                    c0zys.LIZJ();
                                }
                                C905480ZXj c905480ZXj4 = c0zxw.LIZ;
                                c905480ZXj4.e = null;
                                c905480ZXj4.s = "";
                                C905480ZXj c905480ZXj5 = c0zxw.LIZ;
                                c905480ZXj5.f2672t = 0;
                                c905480ZXj5.LJFF();
                                C905480ZXj c905480ZXj6 = c0zxw.LIZ;
                                ITTLivePlayer iTTLivePlayer2 = c905480ZXj6.f2671m;
                                if (iTTLivePlayer2 != null) {
                                    c905480ZXj6.LIZIZ("StoppedStateHandler release player", true);
                                    c0zxw.LIZ.g.setSurfaceDisplay(null);
                                    iTTLivePlayer2.release();
                                }
                                C905480ZXj c905480ZXj7 = c0zxw.LIZ;
                                if (c905480ZXj7.f2671m == null) {
                                    c905480ZXj7.LIZIZ("StoppedStateHandler  release player failed ! cur player is null!", true);
                                }
                                c0zxw.LIZ.LIZLLL(null);
                                C903550ZPy.LJ(0L, true, false, new ALambdaS853S0100000_22(c0zxw, 444), 5);
                            } else if (c0zyg instanceof C905670ZYc) {
                                C0ZYX c0zyx = livePlayerStateMachine7.LJIIIIZZ;
                                c0zyx.getClass();
                                C905480ZXj c905480ZXj8 = c0zyx.LIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("ReleasedStateHandler handle() ");
                                sb3.append(c0zyg);
                                c905480ZXj8.LIZIZ(StringBuilderCache.release(sb3), false);
                                if (Intrinsics.areEqual(c0zyx.LIZ.f.LIZJ.getValue(), Boolean.FALSE) && (livePlayerLogger$live_player_impl_release2 = c0zyx.LIZ.g.getLivePlayerLogger$live_player_impl_release()) != null && (c905790ZYo = livePlayerLogger$live_player_impl_release2.LJFF) != null && (interfaceC905830ZYs = c905790ZYo.LIZIZ) != null) {
                                    interfaceC905830ZYs.LIZLLL();
                                }
                                c0zyx.LIZ.g.getEventController().onRelease();
                                c0zyx.LIZ.g.getOuterPlayerContext().LJI = null;
                                LivePlayerService livePlayerService2 = LivePlayerService.INSTANCE;
                                if (((PlayerBlackScreenMonitorConfig) livePlayerService2.getConfig(PlayerBlackScreenMonitorConfig.class)).getCheckInStopOrRelease() && !((PlayerBlackScreenMonitorConfig) livePlayerService2.getConfig(PlayerBlackScreenMonitorConfig.class)).getCheckBeforeStopOrRelease() && (livePlayerLogger$live_player_impl_release = c0zyx.LIZ.g.getLivePlayerLogger$live_player_impl_release()) != null && (livePlayerExceptionLogger = livePlayerLogger$live_player_impl_release.LIZLLL) != null && (c906630Zak = livePlayerExceptionLogger.LIZLLL) != null) {
                                    c906630Zak.LIZ(BuildConfig.BUILD_TYPE, false);
                                }
                                C905480ZXj c905480ZXj9 = c0zyx.LIZ;
                                c905480ZXj9.o = true;
                                C0ZYS c0zys2 = c905480ZXj9.e;
                                if (c0zys2 != null) {
                                    c0zys2.LIZJ();
                                }
                                C905480ZXj c905480ZXj10 = c0zyx.LIZ;
                                c905480ZXj10.e = null;
                                c905480ZXj10.s = "";
                                C905480ZXj c905480ZXj11 = c0zyx.LIZ;
                                c905480ZXj11.f2672t = 0;
                                c905480ZXj11.LJFF();
                                C905480ZXj c905480ZXj12 = c0zyx.LIZ;
                                ITTLivePlayer iTTLivePlayer3 = c905480ZXj12.f2671m;
                                if (iTTLivePlayer3 != null) {
                                    c905480ZXj12.g.setSurfaceDisplay(null);
                                    c0zyx.LIZ.g.setDisplay(null);
                                    iTTLivePlayer3.release();
                                }
                                C905480ZXj c905480ZXj13 = c0zyx.LIZ;
                                if (c905480ZXj13.f2671m == null) {
                                    c905480ZXj13.LIZIZ("ReleasedStateHandler player release failed! cur not create player?", true);
                                }
                                c0zyx.LIZ.LIZLLL(null);
                                Object objLIZ = c0zyx.LIZ.LIZ();
                                if ((objLIZ instanceof TextureRenderView) && (textureView = (TextureView) objLIZ) != null) {
                                    textureView.setSurfaceTextureListener(null);
                                }
                                IRenderView iRenderViewLIZ = c0zyx.LIZ.LIZ();
                                if ((iRenderViewLIZ instanceof C903600ZQd) && iRenderViewLIZ != null) {
                                    throw null;
                                }
                                Object objLIZ2 = c0zyx.LIZ.LIZ();
                                if ((objLIZ2 instanceof SurfaceRenderView) && (surfaceView = (SurfaceView) objLIZ2) != null && (holder = surfaceView.getHolder()) != null) {
                                    holder.removeCallback(c0zyx.LIZ.l);
                                }
                                if (!((PlayerModularizationConfig) livePlayerService2.getConfig(PlayerModularizationConfig.class)).getEnableV1()) {
                                    c0zyx.LIZ.LJ(null);
                                }
                                if (((C0ZYT) livePlayerService2.getConfig(C0ZYT.class)).LIZ()) {
                                    c0zyx.LIZ.LJ(null);
                                    c0zyx.LIZ.f.LJJJI.setValue(null);
                                }
                                Surface surface = c0zyx.LIZ.d;
                                if (surface != null) {
                                    surface.release();
                                }
                                C905480ZXj c905480ZXj14 = c0zyx.LIZ;
                                c905480ZXj14.d = null;
                                c905480ZXj14.c = null;
                                c905480ZXj14.x = null;
                                c905480ZXj14.l = null;
                                C903550ZPy.LJ(0L, true, false, new ALambdaS853S0100000_22(c0zyx, 443), 5);
                            } else if (c0zyg instanceof C905660ZYb) {
                                livePlayerStateMachine7.LIZJ.LIZJ(c0zyg);
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        };
        PlayerStateMachine.GraphBuilder<State, Event, C0ZYG> graphBuilder = new PlayerStateMachine.GraphBuilder<>(null);
        function1.invoke(graphBuilder);
        State state = graphBuilder.LIZ;
        if (state != null) {
            this.LJIIJ = new PlayerStateMachine<>(new C909460ZfJ(state, MapsKt__MapsKt.toMap(graphBuilder.LIZIZ), CollectionsKt___CollectionsKt.toList(graphBuilder.LIZJ)));
        } else {
            "Required value was null.".toString();
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJ(Event event) {
        AbstractC909510ZfO<? extends State, ? extends Event, ? extends C0ZYG> abstractC909510ZfOLIZIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        State state = this.LJIIJ.LIZIZ.get();
        Intrinsics.checkNotNullExpressionValue(state, "get(...)");
        final String name = state.getName();
        final String name2 = event.getName();
        State state2 = this.LJIIJ.LIZIZ.get();
        Intrinsics.checkNotNullExpressionValue(state2, "get(...)");
        final State state3 = state2;
        C905610ZXw costTracer = this.LIZ.g.getCostTracer();
        if (costTracer != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("state_transition_");
            sb.append(name2);
            costTracer.LIZLLL(StringBuilderCache.release(sb));
        }
        PlayerStateMachine<State, Event, C0ZYG> playerStateMachine = this.LJIIJ;
        Function1<AbstractC909510ZfO<? extends State, ? extends Event, ? extends C0ZYG>, Unit> function1 = new Function1<AbstractC909510ZfO<? extends State, ? extends Event, ? extends C0ZYG>, Unit>() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$transition$transition$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC909510ZfO<? extends State, ? extends Event, ? extends C0ZYG> abstractC909510ZfO) {
                IPlayerLogger iPlayerLoggerLogger;
                AbstractC909510ZfO<? extends State, ? extends Event, ? extends C0ZYG> newTransition = abstractC909510ZfO;
                Intrinsics.checkNotNullParameter(newTransition, "newTransition");
                if (newTransition instanceof C909490ZfM) {
                    C909490ZfM c909490ZfM = (C909490ZfM) newTransition;
                    if (!Intrinsics.areEqual(c909490ZfM.LIZJ, state3)) {
                        String name3 = ((State) c909490ZfM.LIZJ).getName();
                        LivePlayerStateMachine livePlayerStateMachine = this;
                        State state4 = state3;
                        STATE state5 = c909490ZfM.LIZJ;
                        livePlayerStateMachine.getClass();
                        boolean z = state5 instanceof State.Background;
                        if (z) {
                            ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver((C905560ZXr) livePlayerStateMachine.LJIIIZ.getValue());
                        }
                        if ((state4 instanceof State.Background) && !z) {
                            ProcessLifecycleOwner.Companion.get().getLifecycle().removeObserver((C905560ZXr) livePlayerStateMachine.LJIIIZ.getValue());
                        }
                        LivePlayerStateMachine livePlayerStateMachine2 = this;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("receive <");
                        sb2.append(name2);
                        sb2.append("> event, transition to <");
                        sb2.append(name3);
                        sb2.append("> from <");
                        sb2.append(name);
                        sb2.append('>');
                        String strRelease = StringBuilderCache.release(sb2);
                        LivePlayerClient livePlayerClient = livePlayerStateMachine2.LIZ.g;
                        if (livePlayerClient != null && (iPlayerLoggerLogger = livePlayerClient.logger()) != null) {
                            iPlayerLoggerLogger.logLifeCycle(strRelease, null, true);
                        }
                        InterfaceC906570Zae interfaceC906570Zae = this.LIZIZ;
                        if (interfaceC906570Zae != null) {
                            interfaceC906570Zae.LIZ();
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        };
        playerStateMachine.getClass();
        synchronized (playerStateMachine) {
            Object obj = playerStateMachine.LIZIZ.get();
            Intrinsics.checkNotNull(obj);
            abstractC909510ZfOLIZIZ = playerStateMachine.LIZIZ(obj, event);
            function1.invoke(abstractC909510ZfOLIZIZ);
            if (abstractC909510ZfOLIZIZ instanceof C909490ZfM) {
                playerStateMachine.LIZIZ.set(((C909490ZfM) abstractC909510ZfOLIZIZ).LIZJ);
            }
        }
        Iterator it = playerStateMachine.LIZ.LIZJ.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(abstractC909510ZfOLIZIZ);
        }
        boolean z = abstractC909510ZfOLIZIZ instanceof C909490ZfM;
        if (z) {
            C909490ZfM c909490ZfM = (C909490ZfM) abstractC909510ZfOLIZIZ;
            STATE state4 = c909490ZfM.LIZ;
            Iterator it2 = ((ArrayList) playerStateMachine.LIZ(state4).LIZIZ).iterator();
            while (it2.hasNext()) {
                ((Function2) it2.next()).invoke(state4, event);
            }
            STATE state5 = c909490ZfM.LIZJ;
            Iterator it3 = ((ArrayList) playerStateMachine.LIZ(state5).LIZ).iterator();
            while (it3.hasNext()) {
                ((Function2) it3.next()).invoke(state5, event);
            }
        }
        C905610ZXw costTracer2 = this.LIZ.g.getCostTracer();
        if (costTracer2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("state_transition_");
            sb2.append(name2);
            costTracer2.LIZIZ(StringBuilderCache.release(sb2));
        }
        return z;
    }
}
