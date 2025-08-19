package com.ss.android.ugc.aweme.listen.v2.player;

import X.AbstractC20140113kS;
import X.AbstractC20195513tO;
import X.C1324100kS5;
import X.C1351180l9l;
import X.C1358350lLK;
import X.C13MB;
import X.C1653650t1c;
import X.C1670610tSy;
import X.C1670660tT3;
import X.C1684210tou;
import X.C1693360u3f;
import X.C1698550uC2;
import X.C16EO;
import X.C20055213Sh;
import X.C20073313Zg;
import X.C20106213ez;
import X.C20138713kE;
import X.C20139113kI;
import X.C20139313kK;
import X.C20139813kP;
import X.C20140013kR;
import X.C20140813kZ;
import X.C20202513uW;
import X.C20210613vp;
import X.C21629519e6;
import X.C783850UiC;
import X.InterfaceC1324110kS6;
import X.InterfaceC1684230tow;
import X.InterfaceC1685040tqF;
import X.InterfaceC1689720txn;
import X.InterfaceC20176913qO;
import Y.AConsumerS106S0100000_19;
import Y.AObjectS177S0100000_40;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayTimeMobExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.listen.datasource.ListenFeedCompilationItem;
import com.ss.android.ugc.aweme.listen.player.AudioPlayMode;
import com.ss.android.ugc.aweme.listen.v2.experiment.KeepSpeedExperiment;
import com.ss.android.ugc.aweme.listen.v2.experiment.ListenPreRenderVideoExperiments;
import com.ss.android.ugc.aweme.listen.v2.experiment.ListenPreloadNextVideoExperiments;
import com.ss.android.ugc.aweme.listen.v2.experiment.ListenUseDPlayerExperiments;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.util.ListenAwemePlayerMonitor;
import com.ss.android.ugc.aweme.listen.v2.util.PlayMethod;
import com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeFragment;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.simkit.picker.portrait.parser.VideoWidthParser;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.SimPlayOption;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.AFLambdaS467S0000000_53;
import kotlin.jvm.internal.ALambdaS263S0300000_40;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class ListenAwemeNewPlayer {
    public static final C20202513uW LJJIJIIJIL = new C20202513uW();
    public static final C1358350lLK<Boolean> LJJIJIL = new C1358350lLK<>(Boolean.TYPE, Boolean.valueOf(KeepSpeedExperiment.LIZIZ));
    public final ListenAwemeFragment LIZ;
    public final IPlayerManager LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final Lazy LJ;
    public final ISimPlayer LJFF;
    public final InterfaceC1684230tow LJI;
    public final ListenAwemeFragmentVM LJII;
    public final Lazy LJIIIIZZ;
    public final C1324100kS5 LJIIIZ;
    public AudioPlayMode LJIIJ;
    public float LJIIJJI;
    public int LJIIL;
    public PlayMethod LJIILIIL;
    public C20140813kZ LJIILJJIL;
    public Aweme LJIILL;
    public C20139113kI LJIILLIIL;
    public Disposable LJIIZILJ;
    public VideoSurfaceHolder LJIJ;
    public C20139313kK LJIJI;
    public Pair<String, Boolean> LJIJJ;
    public boolean LJIJJLI;
    public final C20140013kR LJIL;
    public int LJJ;
    public long LJJI;
    public long LJJIFFI;
    public long LJJII;
    public State LJJIII;
    public final AObjectS177S0100000_40 LJJIIJ;
    public final C1670610tSy LJJIIJZLJL;
    public InterfaceC20176913qO LJJIIZ;
    public final C20138713kE LJJIIZI;
    public boolean LJJIJ;
    public final LRUCache<String, String> LJJIJIIJI;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State FAILED;
        public static final State NONE;
        public static final State PAUSED;
        public static final State PLAYING;
        public static final State STOPPED;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("NONE", 0);
            NONE = state;
            State state2 = new State("STOPPED", 1);
            STOPPED = state2;
            State state3 = new State("PAUSED", 2);
            PAUSED = state3;
            State state4 = new State("PLAYING", 3);
            PLAYING = state4;
            State state5 = new State("FAILED", 4);
            FAILED = state5;
            State[] stateArr = {state, state2, state3, state4, state5};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    public final boolean LJI() {
        if (this.LJJIII == State.PAUSED) {
            return true;
        }
        return false;
    }

    public final boolean LJII() {
        if (this.LJJIII == State.PLAYING) {
            return true;
        }
        return false;
    }

    public final String LJJIIJ() {
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        IResolution currentResolution;
        String string;
        ISimPlayer iSimPlayerLLIIJLIL = this.LIZIZ.LLIIJLIL();
        if (iSimPlayerLLIIJLIL == null || (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) == null || (currentResolution = videoInfoProvider.getCurrentResolution()) == null || (string = currentResolution.toString()) == null) {
            return "";
        }
        return string;
    }

    public final long LIZJ() {
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        if (this.LIZJ) {
            InterfaceC1684230tow interfaceC1684230tow = this.LJI;
            if (interfaceC1684230tow == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                interfaceC1684230tow = null;
            }
            return interfaceC1684230tow.getPlayer().getCurrentPosition();
        }
        ISimPlayer iSimPlayer = this.LJFF;
        if (iSimPlayer != null && (videoInfoProvider = iSimPlayer.getVideoInfoProvider()) != null) {
            return videoInfoProvider.getCurrentPosition();
        }
        return 0L;
    }

    public final boolean LJ() {
        AbstractC20140113kS abstractC20140113kS;
        AbstractC20195513tO abstractC20195513tO = this.LJII.c;
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends C20140813kZ>) abstractC20195513tO.nl1(), this.LJIILJJIL);
        if (iIndexOf != -1 && (iIndexOf > 0 || abstractC20195513tO.w.LIZIZ())) {
            return true;
        }
        C20140813kZ c20140813kZ = this.LJIILJJIL;
        if ((c20140813kZ instanceof AbstractC20140113kS) && (abstractC20140113kS = (AbstractC20140113kS) c20140813kZ) != null && abstractC20140113kS.LIZIZ()) {
            return true;
        }
        return false;
    }

    public final void LJIIJJI() {
        this.LJJIII = State.PLAYING;
        String aid = null;
        if (this.LIZJ) {
            InterfaceC1684230tow interfaceC1684230tow = this.LJI;
            if (interfaceC1684230tow == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                interfaceC1684230tow = null;
            }
            interfaceC1684230tow.getPlayer().resume();
        } else {
            this.LJFF.resume();
        }
        Aweme aweme = this.LJIILL;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        C20210613vp.LIZ(aid, "ListenAwemeNewPlayer resume play");
    }

    public final void LJJII() {
        this.LJJIII = State.STOPPED;
        String aid = null;
        if (this.LIZJ) {
            InterfaceC1684230tow interfaceC1684230tow = this.LJI;
            if (interfaceC1684230tow == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                interfaceC1684230tow = null;
            }
            interfaceC1684230tow.getPlayer().stop();
        } else {
            ISimPlayer iSimPlayer = this.LJFF;
            if (iSimPlayer != null) {
                iSimPlayer.stop();
            }
        }
        Aweme aweme = this.LJIILL;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        C20210613vp.LIZ(aid, "ListenAwemeNewPlayer stop play");
    }

    public final void LJIIL() {
        if (this.LIZJ) {
            C20140813kZ c20140813kZ = this.LJIILJJIL;
            InterfaceC1684230tow interfaceC1684230tow = null;
            if (c20140813kZ != null) {
                InterfaceC1684230tow interfaceC1684230tow2 = this.LJI;
                if (interfaceC1684230tow2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                    interfaceC1684230tow2 = null;
                }
                c20140813kZ.b = (int) interfaceC1684230tow2.getPlayer().getCurrentPosition();
            }
            InterfaceC1684230tow interfaceC1684230tow3 = this.LJI;
            if (interfaceC1684230tow3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            } else {
                interfaceC1684230tow = interfaceC1684230tow3;
            }
            interfaceC1684230tow.getPlayer().stop();
        } else {
            C20140813kZ c20140813kZ2 = this.LJIILJJIL;
            if (c20140813kZ2 != null) {
                c20140813kZ2.b = (int) this.LJFF.getVideoInfoProvider().getCurrentPosition();
            }
            this.LJFF.stop();
        }
        this.LJIJJ = new Pair<>("", Boolean.FALSE);
    }

    public final void LJIIJ(InterfaceC1324110kS6 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1324100kS5 c1324100kS5 = this.LJIIIZ;
        c1324100kS5.getClass();
        c1324100kS5.a.remove(listener);
    }

    public final void LJIILIIL(float f) {
        if (this.LIZJ) {
            InterfaceC1684230tow interfaceC1684230tow = this.LJI;
            if (interfaceC1684230tow == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                interfaceC1684230tow = null;
            }
            interfaceC1684230tow.getPlayer().seek(f);
            return;
        }
        ISimPlayer iSimPlayer = this.LJFF;
        if (iSimPlayer == null) {
            return;
        }
        iSimPlayer.seek(f);
    }

    public final void LJIILJJIL(int i) {
        if (this.LJIIL == -1) {
            this.LJII.c.ol1().observeForever(this.LJJIIJ);
        }
        this.LJIIL = i;
    }

    public final void LJIIZILJ(boolean z) {
        this.LJJIJ = z;
        if (this.LIZJ) {
            InterfaceC1684230tow interfaceC1684230tow = this.LJI;
            if (interfaceC1684230tow == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                interfaceC1684230tow = null;
            }
            interfaceC1684230tow.getPlayer().setRadioModeEnable(z);
            return;
        }
        this.LJFF.setRadioModeEnable(z);
    }

    public final String LIZIZ(String str) {
        Aweme aweme;
        Video video;
        if (str == null) {
            return "NotInEnum";
        }
        String strLIZIZ = this.LJJIJIIJI.LIZIZ(str);
        if (strLIZIZ == null) {
            Aweme aweme2 = this.LJIILL;
            String aid = null;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            }
            if (!Intrinsics.areEqual(aid, str) || (aweme = this.LJIILL) == null || (video = aweme.getVideo()) == null || (strLIZIZ = video.format) == null) {
                return "NotInEnum";
            }
            this.LJJIJIIJI.LIZJ(str, strLIZIZ);
        }
        return strLIZIZ;
    }

    public final void LJIILLIIL(AudioPlayMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i = C1351180l9l.LIZ[mode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    LJIILL(true, false);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            LJIILL(false, true);
            return;
        }
        LJIILL(false, false);
    }

    public final void LJIJI(long j) {
        Aweme aweme;
        int iLIZ;
        PlayMethod playMethod;
        if (this.LJJII > 0 && j > 0) {
            return;
        }
        this.LJJII = j;
        C20140813kZ c20140813kZ = this.LJIILJJIL;
        if (c20140813kZ != null) {
            aweme = c20140813kZ.getAweme();
        } else {
            aweme = null;
        }
        C20140813kZ c20140813kZ2 = this.LJIILJJIL;
        if (c20140813kZ2 != null) {
            iLIZ = c20140813kZ2.LIZ();
        } else {
            iLIZ = 0;
        }
        C20139313kK c20139313kK = this.LJIJI;
        if (c20139313kK == null || (playMethod = c20139313kK.LIZIZ) == null) {
            playMethod = PlayMethod.DEFAULT;
        }
        this.LJIILLIIL = new C20139113kI(aweme, iLIZ, playMethod, this.LJIIJJI);
    }

    public final void LIZ(InterfaceC1324110kS6 listener) {
        Aweme aweme;
        Aweme aweme2;
        String aid;
        long duration;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1324100kS5 c1324100kS5 = this.LJIIIZ;
        c1324100kS5.getClass();
        c1324100kS5.a.add(listener);
        String aid2 = null;
        listener.Ii(null, this.LJIILJJIL);
        if (LJI()) {
            C20140813kZ c20140813kZ = this.LJIILJJIL;
            if (c20140813kZ != null && (aweme2 = c20140813kZ.getAweme()) != null && (aid = aweme2.getAid()) != null && aid.length() > 0) {
                long jLIZJ = LIZJ();
                Video video = aweme2.getVideo();
                if (video != null) {
                    duration = video.getDuration();
                } else {
                    duration = 0;
                }
                listener.onPlayProgressChange(aid, jLIZJ, duration);
                listener.onPausePlay(aid);
                listener.onPausePlay(aid, null);
                listener.onPlayPause(aid);
            } else {
                return;
            }
        }
        if (LJII()) {
            C20140813kZ c20140813kZ2 = this.LJIILJJIL;
            if (c20140813kZ2 != null && (aweme = c20140813kZ2.getAweme()) != null) {
                aid2 = aweme.getAid();
            }
            listener.onPlaying(aid2);
        }
    }

    public final void LJIIIZ(String source) {
        ListenAwemeNewPlayer listenAwemeNewPlayer;
        Intrinsics.checkNotNullParameter(source, "source");
        this.LJJIII = State.PAUSED;
        C783850UiC c783850UiC = ListenAwemePlayerMonitor.LIZ;
        C783850UiC c783850UiC2 = new C783850UiC(source, System.currentTimeMillis());
        WeakReference<ListenAwemeNewPlayer> weakReference = ListenAwemePlayerMonitor.LIZIZ;
        String aid = null;
        if (weakReference != null) {
            listenAwemeNewPlayer = weakReference.get();
        } else {
            listenAwemeNewPlayer = null;
        }
        if (Intrinsics.areEqual(this, listenAwemeNewPlayer)) {
            ListenAwemePlayerMonitor.LIZ = c783850UiC2;
        }
        if (this.LIZJ) {
            InterfaceC1684230tow interfaceC1684230tow = this.LJI;
            if (interfaceC1684230tow == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                interfaceC1684230tow = null;
            }
            interfaceC1684230tow.getPlayer().pause();
        } else {
            ISimPlayer iSimPlayer = this.LJFF;
            if (iSimPlayer != null) {
                iSimPlayer.pause();
            }
        }
        ListenAwemeFragmentVM vm = this.LJII;
        Intrinsics.checkNotNullParameter(vm, "vm");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_play_pause", C20139813kP.LJIIIZ(vm, null).builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "videoPauseEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;)V", ProfileManager.VERSION);
        Aweme aweme = this.LJIILL;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ListenAwemeNewPlayer pause play source = ");
        sb.append(source);
        C20210613vp.LIZ(aid, StringBuilderCache.release(sb));
    }

    public final void LJIJ(float f) {
        String aid;
        String aid2;
        C20139113kI c20139113kI;
        Aweme aweme;
        C20139113kI c20139113kI2 = this.LJIILLIIL;
        InterfaceC1684230tow interfaceC1684230tow = null;
        if (c20139113kI2 != null && (aweme = c20139113kI2.LIZ) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = this.LJIILL;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        if (Intrinsics.areEqual(aid, aid2) && (c20139113kI = this.LJIILLIIL) != null) {
            c20139113kI.LIZLLL = f;
        }
        if (this.LIZJ) {
            InterfaceC1684230tow interfaceC1684230tow2 = this.LJI;
            if (interfaceC1684230tow2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            } else {
                interfaceC1684230tow = interfaceC1684230tow2;
            }
            interfaceC1684230tow.getPlayer().setSpeed(f);
        } else {
            ISimPlayer iSimPlayer = this.LJFF;
            if (iSimPlayer != null) {
                iSimPlayer.setSpeed(f);
            }
        }
        this.LJIIJJI = f;
    }

    public final void LJIJJLI(PlayMethod playMethod) {
        Intrinsics.checkNotNullParameter(playMethod, "playMethod");
        C20140813kZ c20140813kZ = this.LJIILJJIL;
        if (c20140813kZ == null) {
            return;
        }
        if (c20140813kZ instanceof ListenFeedCompilationItem) {
            ListenFeedCompilationItem listenFeedCompilationItem = (ListenFeedCompilationItem) c20140813kZ;
            this.LJIIZILJ = listenFeedCompilationItem.LJ(((int) listenFeedCompilationItem.k) + 1).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS263S0300000_40(playMethod, this, c20140813kZ, 15), 166), new AConsumerS106S0100000_19((Function1) AFLambdaS356S0000000_4.get$arr$(396), 166));
        } else {
            LJIL(playMethod);
        }
        if (playMethod == PlayMethod.NOTIFICATION_PREVIOUS || playMethod == PlayMethod.NOTIFICATION_NEXT || playMethod == PlayMethod.DEVICE_PREVIOUS || playMethod == PlayMethod.DEVICE_NEXT) {
            ListenAwemeFragmentVM vm = this.LJII;
            Intrinsics.checkNotNullParameter(vm, "vm");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("background_play_click_right", C20139813kP.LJIIIZ(vm, null).builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "backgroundPlayClickRightEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;)V", ProfileManager.VERSION);
        }
    }

    public final void LJJ(PlayMethod playMethod) {
        Intrinsics.checkNotNullParameter(playMethod, "playMethod");
        C20140813kZ c20140813kZ = this.LJIILJJIL;
        if (c20140813kZ == null) {
            return;
        }
        if (c20140813kZ instanceof ListenFeedCompilationItem) {
            this.LJIIZILJ = ((ListenFeedCompilationItem) c20140813kZ).LJ(((int) r3.k) - 1).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS263S0300000_40(this, c20140813kZ, playMethod, 16), 166), new AConsumerS106S0100000_19((Function1) AFLambdaS356S0000000_4.get$arr$(397), 166));
        } else {
            LJJI(playMethod);
        }
        if (playMethod == PlayMethod.NOTIFICATION_PREVIOUS || playMethod == PlayMethod.NOTIFICATION_NEXT || playMethod == PlayMethod.DEVICE_PREVIOUS || playMethod == PlayMethod.DEVICE_NEXT) {
            ListenAwemeFragmentVM vm = this.LJII;
            Intrinsics.checkNotNullParameter(vm, "vm");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("background_play_click_left", C20139813kP.LJIIIZ(vm, null).builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "backgroundPlayClickLeftEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;)V", ProfileManager.VERSION);
        }
    }

    public final void LJJI(final PlayMethod playMethod) {
        String aid;
        Aweme aweme = this.LJIILL;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        C20210613vp.LIZ(aid, "ListenAwemeNewPlayer skipToPreviousItem");
        C20140813kZ c20140813kZ = this.LJIILJJIL;
        if (c20140813kZ == null) {
            return;
        }
        C20140813kZ c20140813kZ2 = (C20140813kZ) CollectionsKt___CollectionsKt.getOrNull(this.LJII.c.nl1(), CollectionsKt___CollectionsKt.indexOf((List<? extends C20140813kZ>) r0.nl1(), c20140813kZ) - 1);
        if (c20140813kZ2 != null) {
            LJJIFFI(new C20139313kK(c20140813kZ2, playMethod, false));
            return;
        }
        AbstractC20195513tO abstractC20195513tO = this.LJII.c;
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends C20140813kZ>) abstractC20195513tO.nl1(), c20140813kZ);
        if (iIndexOf == -1) {
            return;
        }
        if (iIndexOf <= 0 && !abstractC20195513tO.w.LIZIZ()) {
            return;
        }
        ((Handler) this.LJ.getValue()).post(new Runnable() { // from class: X.13kN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIILJJIL(0);
                ListenAwemeNewPlayer listenAwemeNewPlayer = this.a;
                listenAwemeNewPlayer.LJIILIIL = playMethod;
                listenAwemeNewPlayer.LJII.c.sl1(null);
            }
        });
    }

    public final void LJFF(C20139313kK c20139313kK) {
        boolean z;
        Surface surface;
        if (!Intrinsics.areEqual(c20139313kK, this.LJIJI)) {
            return;
        }
        final C20140813kZ c20140813kZ = c20139313kK.LIZ;
        final Aweme aweme = c20140813kZ.getAweme();
        this.LJJIII = State.PLAYING;
        Video video = aweme.getVideo();
        if (video != null) {
            video.setSourceId(aweme.getAid());
        }
        if (!C1670660tT3.LIZ(aweme)) {
            LJJII();
            return;
        }
        VideoSurfaceHolder videoSurfaceHolder = this.LJIJ;
        InterfaceC1684230tow interfaceC1684230tow = null;
        if (videoSurfaceHolder != null && (surface = videoSurfaceHolder.getSurface()) != null) {
            if (this.LIZJ) {
                InterfaceC1684230tow interfaceC1684230tow2 = this.LJI;
                if (interfaceC1684230tow2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                    interfaceC1684230tow2 = null;
                }
                interfaceC1684230tow2.getPlayer().setSurface(surface);
            } else {
                ISimPlayer iSimPlayer = this.LJFF;
                if (iSimPlayer != null) {
                    iSimPlayer.setSurface(surface);
                }
            }
        }
        if (this.LIZJ) {
            final float f = this.LJIIJJI;
            C20106213ez c20106213ezLIZIZ = InterfaceC1685040tqF.LIZIZ.LIZIZ(aweme, new Function1<InterfaceC1685040tqF, Unit>() { // from class: com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer$invokePlay$dPlayData$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1685040tqF interfaceC1685040tqF) {
                    boolean z2;
                    InterfaceC1685040tqF build = interfaceC1685040tqF;
                    Intrinsics.checkNotNullParameter(build, "$this$build");
                    build.LJIJJLI(false);
                    build.LJJJJL(c20140813kZ.b);
                    build.setSpeed(f);
                    build.LJIILLIIL(this.LJJIJ);
                    if (this.LJIIJ == AudioPlayMode.REPEAT) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    build.setLoop(z2);
                    build.setSubTag(this.LJII.e);
                    build.setTag("listen_aweme");
                    SimPlayOption simPlayOptionLIZ = C1653650t1c.LIZ("PlayRequest-DEF");
                    Aweme aweme2 = aweme;
                    simPlayOptionLIZ.LJ = C21629519e6.LJIIJ(aweme2);
                    simPlayOptionLIZ.LJIIJJI = C1698550uC2.LIZ(aweme2);
                    build.LJJJLIIL(simPlayOptionLIZ);
                    build.LJJIFFI(MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "listen_aweme")));
                    return Unit.INSTANCE;
                }
            });
            InterfaceC1684230tow interfaceC1684230tow3 = this.LJI;
            if (interfaceC1684230tow3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            } else {
                interfaceC1684230tow = interfaceC1684230tow3;
            }
            interfaceC1684230tow.getPlayer().LJJLJ(c20106213ezLIZIZ);
        } else {
            C20073313Zg c20073313Zg = new C20073313Zg();
            c20073313Zg.LIZ.setRequireSurface(false);
            SimVideo simVideoLJIIIZ = C20055213Sh.LJIIIZ(aweme.getVideo());
            PlayRequest playRequest = c20073313Zg.LIZ;
            playRequest.LIZJ = simVideoLJIIIZ;
            playRequest.setInitialStartTimeMs(c20140813kZ.b);
            float f2 = this.LJIIJJI;
            PlayRequest playRequest2 = c20073313Zg.LIZ;
            playRequest2.LJJIFFI = f2;
            playRequest2.LJJII = true;
            playRequest2.LJJJJL = this.LJJIJ;
            if (this.LJIIJ == AudioPlayMode.REPEAT) {
                z = true;
            } else {
                z = false;
            }
            playRequest2.setLoop(z);
            c20073313Zg.LJ(this.LJII.e);
            c20073313Zg.LJFF("listen_aweme");
            SimPlayOption simPlayOptionLIZ = C1653650t1c.LIZ("PlayRequest-DEF");
            simPlayOptionLIZ.LJ = C21629519e6.LJIIJ(aweme);
            simPlayOptionLIZ.LJIIJJI = C1698550uC2.LIZ(aweme);
            c20073313Zg.LIZLLL(simPlayOptionLIZ);
            c20073313Zg.LIZ.LJJJJJL = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "listen_aweme"));
            this.LJFF.prepare(c20073313Zg.LIZ());
        }
        c20140813kZ.b = 0;
        C20210613vp.LIZ(c20140813kZ.getAweme().getAid(), "invokePlay prepare play");
    }

    public final void LJIL(final PlayMethod playMethod) {
        String aid;
        ListenFeedCompilationItem listenFeedCompilationItem;
        CompilationFlow compilationFlow;
        Aweme aweme = this.LJIILL;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        C20210613vp.LIZ(aid, "ListenAwemeNewPlayer skipToNextItem");
        C20140813kZ c20140813kZ = this.LJIILJJIL;
        if (c20140813kZ == null) {
            return;
        }
        C20140813kZ c20140813kZFl1 = this.LJII.c.Fl1(c20140813kZ);
        if (c20140813kZFl1 != null) {
            LJJIFFI(new C20139313kK(c20140813kZFl1, playMethod, false));
            return;
        }
        AbstractC20195513tO abstractC20195513tO = this.LJII.c;
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends C20140813kZ>) abstractC20195513tO.nl1(), c20140813kZ);
        if (iIndexOf != -1 && (iIndexOf < ((ArrayList) abstractC20195513tO.nl1()).size() - 1 || abstractC20195513tO.w.LIZ())) {
            ((Handler) this.LJ.getValue()).post(new Runnable() { // from class: X.13kM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIILJJIL(1);
                    ListenAwemeNewPlayer listenAwemeNewPlayer = this.a;
                    listenAwemeNewPlayer.LJIILIIL = playMethod;
                    listenAwemeNewPlayer.LJII.c.rl1(null);
                }
            });
            return;
        }
        if (!(!((ArrayList) this.LJII.c.nl1()).isEmpty())) {
            return;
        }
        C20140813kZ c20140813kZ2 = (C20140813kZ) ((ArrayList) this.LJII.c.nl1()).get(0);
        if ((c20140813kZ2 instanceof ListenFeedCompilationItem) && (compilationFlow = (listenFeedCompilationItem = (ListenFeedCompilationItem) c20140813kZ2).i) != null) {
            listenFeedCompilationItem.LIZJ(compilationFlow.Ll1());
        }
        LJJIFFI(new C20139313kK(c20140813kZ2, playMethod, true));
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0097, code lost:
    
        if (r0 == null) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIFFI(final X.C20139313kK r10) {
        /*
            Method dump skipped, instructions count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer.LJJIFFI(X.13kK):void");
    }

    public final void LJIILL(boolean z, boolean z2) {
        AudioPlayMode audioPlayMode;
        if (this.LIZJ) {
            InterfaceC1684230tow interfaceC1684230tow = this.LJI;
            if (interfaceC1684230tow == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                interfaceC1684230tow = null;
            }
            interfaceC1684230tow.getPlayer().setLoop(z);
        } else {
            ISimPlayer iSimPlayer = this.LJFF;
            if (iSimPlayer != null) {
                iSimPlayer.setLoop(z);
            }
        }
        if (z) {
            audioPlayMode = AudioPlayMode.REPEAT;
        } else if (z2) {
            audioPlayMode = AudioPlayMode.PLAY_IN_REVERSE;
        } else {
            audioPlayMode = AudioPlayMode.PLAY_IN_ORDER;
        }
        this.LJIIJ = audioPlayMode;
        this.LJII.r.setValue(audioPlayMode);
    }

    public final void LJIJJ(final VideoSurfaceHolder videoSurfaceHolder, boolean z) {
        String aid;
        if (Intrinsics.areEqual(this.LJIJ, videoSurfaceHolder)) {
            if (z) {
                this.LIZIZ.LJIIJ(null);
            } else {
                return;
            }
        }
        VideoSurfaceHolder videoSurfaceHolder2 = this.LJIJ;
        if (videoSurfaceHolder2 != null) {
            videoSurfaceHolder2.LJII(this.LJJIIZ);
        }
        this.LJIJ = videoSurfaceHolder;
        if (videoSurfaceHolder == null) {
            return;
        }
        if (videoSurfaceHolder.isTextureAvailable()) {
            this.LIZIZ.LJIIJ(videoSurfaceHolder.getSurface());
            if (this.LJIJJ.getSecond().booleanValue()) {
                C1324100kS5 c1324100kS5 = this.LJIIIZ;
                Aweme aweme = this.LJIILL;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                c1324100kS5.jo(aid, null, true);
                return;
            }
            return;
        }
        InterfaceC20176913qO interfaceC20176913qO = new InterfaceC20176913qO() { // from class: X.0l9q
            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(int i, int i2) {
                VideoWidthParser.LIZ(i, i2, null, this.a.LJII.e);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
                String aid2;
                VideoWidthParser.LIZ(i, i2, null, this.a.LJII.e);
                this.a.LIZIZ.LJIIJ(videoSurfaceHolder.getSurface());
                if (this.a.LJIJJ.getSecond().booleanValue()) {
                    ListenAwemeNewPlayer listenAwemeNewPlayer = this.a;
                    C1324100kS5 c1324100kS52 = listenAwemeNewPlayer.LJIIIZ;
                    Aweme aweme2 = listenAwemeNewPlayer.LJIILL;
                    if (aweme2 != null) {
                        aid2 = aweme2.getAid();
                    } else {
                        aid2 = null;
                    }
                    c1324100kS52.jo(aid2, null, true);
                }
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceTextureSizeChanged(i, i2);
            }
        };
        this.LJJIIZ = interfaceC20176913qO;
        videoSurfaceHolder.LJ(interfaceC20176913qO);
    }

    public final void LIZLLL(int i, String str) {
        String str2;
        Object obj;
        String searchParams;
        Aweme aweme;
        if (str == null) {
            return;
        }
        long j = this.LJJI;
        long j2 = j - this.LJJIFFI;
        if (j > 0 && j2 > 0) {
            this.LJJIFFI = j;
            int i2 = this.LJJ;
            if (i2 > 0) {
                str2 = String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(j2 / i2)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            } else {
                str2 = "0";
            }
            ListenAwemeFragmentVM vm = this.LJII;
            Intrinsics.checkNotNullParameter(vm, "vm");
            EventMapBuilder eventMapBuilderLIZJ = C20139813kP.LIZJ(C20139813kP.LJIIIZ(vm, null), this);
            C20140813kZ c20140813kZYk1 = vm.Yk1();
            String str3 = "";
            if (c20140813kZYk1 == null || (aweme = c20140813kZYk1.getAweme()) == null || (obj = aweme.authorUserId) == null) {
                obj = "";
            }
            eventMapBuilderLIZJ.appendParam("author_id", obj);
            eventMapBuilderLIZJ.appendParam("is_background", i);
            eventMapBuilderLIZJ.appendParam("video_over_status", str);
            eventMapBuilderLIZJ.appendParam("duration", j2);
            eventMapBuilderLIZJ.appendParam("duration_pct", str2);
            FeedParam feedParam = vm.d;
            if (feedParam != null && (searchParams = feedParam.getSearchParams()) != null) {
                str3 = searchParams;
            }
            eventMapBuilderLIZJ.appendParam("search_params", str3);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("listen_video_play_over", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "listenVideoPlayerOverEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/player/ListenAwemeNewPlayer;Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;ILjava/lang/String;JLjava/lang/String;)V", ProfileManager.VERSION);
        }
    }

    public ListenAwemeNewPlayer(ListenAwemeFragment fragment, IPlayerManager playerManager) {
        State state;
        State state2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(playerManager, "playerManager");
        this.LIZ = fragment;
        this.LIZIZ = playerManager;
        boolean zBooleanValue = ((Boolean) ListenUseDPlayerExperiments.LIZ.getValue()).booleanValue();
        this.LIZJ = zBooleanValue;
        this.LIZLLL = ((Boolean) ListenPreloadNextVideoExperiments.LIZ.getValue()).booleanValue();
        boolean zLIZ = ListenPreRenderVideoExperiments.LIZ();
        this.LJ = LazyKt__LazyJVMKt.lazy((ListenAwemeNewPlayer$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ListenAwemeNewPlayer$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        ISimPlayer iSimPlayerLLIIJLIL = playerManager.LLIIJLIL();
        this.LJFF = iSimPlayerLLIIJLIL;
        ListenAwemeFragmentVM listenAwemeFragmentVM = (ListenAwemeFragmentVM) new ViewModelProvider(fragment).get(ListenAwemeFragmentVM.class);
        this.LJII = listenAwemeFragmentVM;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 437));
        C1324100kS5 c1324100kS5 = new C1324100kS5();
        this.LJIIIZ = c1324100kS5;
        this.LJIIJ = AudioPlayMode.PLAY_IN_ORDER;
        this.LJIIJJI = listenAwemeFragmentVM.a.e;
        this.LJIIL = -1;
        this.LJIILIIL = PlayMethod.DEFAULT;
        this.LJIJJ = new Pair<>("", Boolean.FALSE);
        this.LJIL = new C20140013kR();
        this.LJJIII = State.NONE;
        ByteXGenericLifecycleObserver byteXGenericLifecycleObserver = new ByteXGenericLifecycleObserver() { // from class: X.13kH
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                String aid;
                Aweme aweme;
                this.a.LJII.c.ol1().removeObserver(this.a.LJJIIJ);
                try {
                    Aweme aweme2 = this.a.LJIILL;
                    if (aweme2 != null) {
                        C2266291DgO.LIZIZ(aweme2.getAid(), 42200, aweme2.getAwemeType(), aweme2);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lis1.v2.pl.ListenAwemeNewPlayer$lifecycleObserver$1", "odes", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                ListenAwemeNewPlayer listenAwemeNewPlayer = this.a;
                C20138713kE c20138713kE = listenAwemeNewPlayer.LJJIIZI;
                C20140813kZ c20140813kZ = listenAwemeNewPlayer.LJIILJJIL;
                if (c20140813kZ != null && (aweme = c20140813kZ.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                c20138713kE.onPausePlay(aid);
            }
        };
        this.LJJIIJ = new AObjectS177S0100000_40(this, 60);
        this.LJJIIJZLJL = new C1670610tSy();
        C20138713kE c20138713kE = new C20138713kE(this);
        this.LJJIIZI = c20138713kE;
        this.LJJIJIIJI = new LRUCache<>(4);
        if (zBooleanValue) {
            DClientConfig.BuilderDSL builderDSL = new DClientConfig.BuilderDSL(DPlayerScene.LISTEN_PLAYER);
            builderDSL.LJFF(new ALambdaS917S0100000_33(this, 330));
            builderDSL.LJI(AFLambdaS391S0000000_33.get$arr$(161));
            builderDSL.LJII(AFLambdaS467S0000000_53.get$arr$(3));
            this.LJI = C1684210tou.LIZLLL(builderDSL.LIZJ());
        }
        InterfaceC1684230tow interfaceC1684230tow = null;
        if (zBooleanValue) {
            InterfaceC1684230tow interfaceC1684230tow2 = this.LJI;
            if (interfaceC1684230tow2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                interfaceC1684230tow2 = null;
            }
            interfaceC1684230tow2.getPlayer().LLIIZ(c1324100kS5);
            if (zLIZ) {
                InterfaceC1684230tow interfaceC1684230tow3 = this.LJI;
                if (interfaceC1684230tow3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                    interfaceC1684230tow3 = null;
                }
                interfaceC1684230tow3.getPlayer().LJJJZ(new InterfaceC1689720txn() { // from class: X.13kL
                    @Override // X.InterfaceC1689720txn
                    public final boolean LIZJ() {
                        return true;
                    }

                    @Override // X.InterfaceC1689720txn
                    public final boolean LJ() {
                        return true;
                    }

                    @Override // X.InterfaceC1689720txn
                    public final boolean LJFF() {
                        return true;
                    }

                    @Override // X.InterfaceC1689720txn
                    public final boolean LJIJJ() {
                        return true;
                    }

                    @Override // X.InterfaceC1689720txn
                    public final boolean LJJIII() {
                        return true;
                    }

                    @Override // X.InterfaceC1689720txn
                    public final boolean LJJIIJZLJL() {
                        return true;
                    }

                    @Override // X.InterfaceC1689720txn
                    public final void LJJIIZ() {
                    }

                    @Override // X.InterfaceC1689720txn
                    public final void LJJIJIIJIL(HashMap map) {
                        Intrinsics.checkNotNullParameter(map, "map");
                    }

                    @Override // X.InterfaceC1689720txn
                    public final void LJJIJIL(HashMap map) {
                        Intrinsics.checkNotNullParameter(map, "map");
                    }

                    @Override // X.InterfaceC1689720txn
                    public final void LJJIIZI(String str, HashMap map) {
                        Intrinsics.checkNotNullParameter(map, "map");
                    }

                    @Override // X.InterfaceC1689720txn
                    public final void LJJIJ(String str, HashMap map) {
                        Intrinsics.checkNotNullParameter(map, "map");
                    }

                    @Override // X.InterfaceC1689720txn
                    public final void LJJIJL(String str, HashMap map, JSONObject jSONObject) {
                        Intrinsics.checkNotNullParameter(map, "map");
                    }

                    @Override // X.InterfaceC1689720txn
                    public final void LJJIJIIJI(String str, HashMap map, boolean z) {
                        Intrinsics.checkNotNullParameter(map, "map");
                        if (Intrinsics.areEqual(str, this.a.LJIL.LIZ)) {
                            map.put("had_prepare", Integer.valueOf(this.a.LJIL.LIZIZ));
                            C20140013kR c20140013kR = this.a.LJIL;
                            c20140013kR.LIZ = null;
                            c20140013kR.LIZIZ = -1;
                        }
                    }
                });
            }
            InterfaceC1684230tow interfaceC1684230tow4 = this.LJI;
            if (interfaceC1684230tow4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                interfaceC1684230tow4 = null;
            }
            interfaceC1684230tow4.getPlayer().LJJI();
        } else if (iSimPlayerLLIIJLIL != null) {
            iSimPlayerLLIIJLIL.setOnUIPlayListener(c1324100kS5);
        }
        LJIILLIIL(this.LJIIJ);
        c1324100kS5.a.add(c20138713kE);
        fragment.getLifecycle().addObserver(byteXGenericLifecycleObserver);
        if (zBooleanValue) {
            InterfaceC1684230tow interfaceC1684230tow5 = this.LJI;
            if (interfaceC1684230tow5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            } else {
                interfaceC1684230tow = interfaceC1684230tow5;
            }
            if (interfaceC1684230tow.getPlayer().LJJLIIIJL()) {
                state2 = State.PLAYING;
            } else {
                state2 = State.PAUSED;
            }
            this.LJJIII = state2;
            return;
        }
        if (iSimPlayerLLIIJLIL.getPlayState().isPlaying()) {
            state = State.PLAYING;
        } else {
            state = State.PAUSED;
        }
        this.LJJIII = state;
    }

    public final void LJJIII(final C20140813kZ c20140813kZ, final Surface surface, int i) {
        if (!this.LIZJ || c20140813kZ == null) {
            return;
        }
        if (surface != null && !surface.isValid()) {
            return;
        }
        final Aweme aweme = c20140813kZ.getAweme();
        this.LJIL.LIZ = aweme.getAid();
        this.LJIL.LIZIZ = i;
        final float f = this.LJIIJJI;
        InterfaceC1684230tow interfaceC1684230tow = this.LJI;
        if (interfaceC1684230tow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            interfaceC1684230tow = null;
        }
        interfaceC1684230tow.getPlayer().LJJJJZI(InterfaceC1685040tqF.LIZIZ.LIZIZ(aweme, new Function1<InterfaceC1685040tqF, Unit>() { // from class: com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer$tryPreRender$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1685040tqF interfaceC1685040tqF) {
                boolean z;
                InterfaceC1685040tqF build = interfaceC1685040tqF;
                Intrinsics.checkNotNullParameter(build, "$this$build");
                build.setSurface(surface);
                build.LJIJJLI(false);
                build.LJJJJL(c20140813kZ.b);
                build.setSpeed(f);
                build.LJIILLIIL(this.LJJIJ);
                if (this.LJIIJ == AudioPlayMode.REPEAT) {
                    z = true;
                } else {
                    z = false;
                }
                build.setLoop(z);
                build.setSubTag(this.LJII.e);
                build.setTag("listen_aweme");
                SimPlayOption simPlayOptionLIZ = C1653650t1c.LIZ("PlayRequest-DEF");
                Aweme aweme2 = aweme;
                simPlayOptionLIZ.LJ = C21629519e6.LJIIJ(aweme2);
                simPlayOptionLIZ.LJIIJJI = C1698550uC2.LIZ(aweme2);
                build.LJJJLIIL(simPlayOptionLIZ);
                build.LJJIFFI(MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "listen_aweme")));
                return Unit.INSTANCE;
            }
        }));
    }

    public static void LJIIIIZZ(ListenAwemeNewPlayer listenAwemeNewPlayer, String str, String str2, int i) {
        long jElapsedRealtime;
        String aid;
        long currentPosition;
        long j;
        String uid;
        String searchParams;
        Long lValueOf;
        Long lValueOf2;
        Aweme aweme;
        String isBackground = str2;
        String aid2 = str;
        if ((i & 1) != 0) {
            Aweme aweme2 = listenAwemeNewPlayer.LJIILL;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
        }
        if ((i & 2) != 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            jElapsedRealtime = 0;
        }
        if ((i & 4) != 0) {
            if (AppMonitor.INSTANCE.isAppBackground()) {
                isBackground = ProfileManager.VERSION;
            } else {
                isBackground = "0";
            }
        }
        listenAwemeNewPlayer.getClass();
        Intrinsics.checkNotNullParameter(isBackground, "isBackground");
        if (listenAwemeNewPlayer.LJJII > 0) {
            C20139113kI c20139113kI = listenAwemeNewPlayer.LJIILLIIL;
            if (c20139113kI != null && (aweme = c20139113kI.LIZ) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid, aid2)) {
                if (ContinuePlayTimeMobExp.LIZ()) {
                    if (listenAwemeNewPlayer.LIZJ) {
                        InterfaceC1684230tow interfaceC1684230tow = listenAwemeNewPlayer.LJI;
                        if (interfaceC1684230tow == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                            interfaceC1684230tow = null;
                        }
                        currentPosition = interfaceC1684230tow.getPlayer().getCurrentPosition();
                    } else {
                        currentPosition = listenAwemeNewPlayer.LJFF.getVideoInfoProvider().getCurrentPosition();
                    }
                    if (currentPosition <= 0 && aid2 != null) {
                        Aweme awemeById = AwemeService.LJIJI().getAwemeById(aid2);
                        String str3 = C1693360u3f.LIZ;
                        currentPosition = ((Number) C1693360u3f.LJ(awemeById, listenAwemeNewPlayer.LJII.e).getFirst()).longValue();
                    }
                } else {
                    currentPosition = -1;
                }
                C20139113kI c20139113kI2 = listenAwemeNewPlayer.LJIILLIIL;
                if (c20139113kI2 != null) {
                    ListenAwemeFragmentVM vm = listenAwemeNewPlayer.LJII;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - listenAwemeNewPlayer.LJJII;
                    String strLJJIIJ = listenAwemeNewPlayer.LJJIIJ();
                    String strLIZIZ = listenAwemeNewPlayer.LIZIZ(aid2);
                    Intrinsics.checkNotNullParameter(vm, "vm");
                    Aweme aweme3 = c20139113kI2.LIZ;
                    if (aweme3 != null) {
                        EventMapBuilder eventMapBuilder = new EventMapBuilder();
                        Pair[] pairArr = new Pair[14];
                        pairArr[0] = TuplesKt.to("previous_page", vm.a.a);
                        pairArr[1] = TuplesKt.to("enter_from", vm.e);
                        pairArr[2] = TuplesKt.to("previous_method", vm.a.b);
                        pairArr[3] = TuplesKt.to("group_id", aweme3.getAid());
                        User author = aweme3.getAuthor();
                        if (author != null) {
                            uid = author.getUid();
                        } else {
                            uid = null;
                        }
                        pairArr[4] = TuplesKt.to("author_id", uid);
                        pairArr[5] = TuplesKt.to("is_recommend", String.valueOf(c20139113kI2.LIZIZ));
                        pairArr[6] = TuplesKt.to("impr_id", aweme3.getRequestId());
                        pairArr[7] = TuplesKt.to("is_background_mode", isBackground);
                        pairArr[8] = TuplesKt.to("aweme_type", String.valueOf(aweme3.getAwemeType()));
                        pairArr[9] = TuplesKt.to("model_name", vm.a.f10979m);
                        pairArr[10] = TuplesKt.to("action_type", C20139813kP.LIZ(vm, aweme3));
                        pairArr[11] = TuplesKt.to("video_resolution", strLJJIIJ);
                        pairArr[12] = TuplesKt.to("format", strLIZIZ);
                        pairArr[13] = TuplesKt.to("from_group_id", vm.a.g);
                        HashMap<? extends String, ? extends String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                        MixStruct mixInfo = aweme3.getMixInfo();
                        if (mixInfo != null) {
                            mapHashMapOf.put("compilation_id", mixInfo.mixId);
                            MixStatisStruct mixStatisStruct = mixInfo.statis;
                            if (mixStatisStruct != null) {
                                lValueOf = Long.valueOf(mixStatisStruct.currentEpisode);
                            } else {
                                lValueOf = null;
                            }
                            mapHashMapOf.put("compilation_order", String.valueOf(lValueOf));
                            MixStatisStruct mixStatisStruct2 = mixInfo.statis;
                            if (mixStatisStruct2 != null) {
                                lValueOf2 = Long.valueOf(mixStatisStruct2.updatedToEpisode);
                            } else {
                                lValueOf2 = null;
                            }
                            mapHashMapOf.put("compilation_all", String.valueOf(lValueOf2));
                            mapHashMapOf.put("mix_id", mixInfo.mixId);
                            mapHashMapOf.put("from_mix_id", vm.a.u);
                            mapHashMapOf.put("listen_rank", String.valueOf(vm.x));
                        }
                        if (ContinuePlayTimeMobExp.LIZ()) {
                            mapHashMapOf.put("end_moment", String.valueOf(currentPosition));
                        }
                        FeedParam feedParam = vm.d;
                        if (feedParam == null || (searchParams = feedParam.getSearchParams()) == null) {
                            searchParams = "";
                        }
                        mapHashMapOf.put("search_params", searchParams);
                        mapHashMapOf.put("g_duration", C16EO.LJ(aweme3));
                        eventMapBuilder.appendParam(mapHashMapOf);
                        EventMapBuilder eventMapBuilderLIZIZ = C20139813kP.LIZIZ(eventMapBuilder, listenAwemeNewPlayer, c20139113kI2.LIZJ, c20139113kI2.LIZLLL);
                        for (Map.Entry<String, Object> entry : C13MB.LIZ(AppContextManager.INSTANCE.getApplicationContext()).entrySet()) {
                            eventMapBuilderLIZIZ.appendParam(entry.getKey(), entry.getValue());
                        }
                        eventMapBuilderLIZIZ.appendParam("duration", jElapsedRealtime2);
                        eventMapBuilderLIZIZ.appendParam("background_type", "listen_video");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("play_time", eventMapBuilderLIZIZ.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "playTimeEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;Lcom/ss/android/ugc/aweme/listen/v2/player/ListenAwemeNewPlayer;Lcom/ss/android/ugc/aweme/listen/v2/mob/PlayTimeParam;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
                    }
                    j = 0;
                } else {
                    j = 0;
                }
                listenAwemeNewPlayer.LJIJI(j);
                listenAwemeNewPlayer.LJIJI(jElapsedRealtime);
            }
        }
    }
}
