package com.ss.android.ugc.aweme.discover.helper;

import X.AnonymousClass0206;
import X.C0VSS;
import X.C1181120gjT;
import X.C1216110hdu;
import X.C1216400heN;
import X.C1216410heO;
import X.C1216430heQ;
import X.C1217950hgs;
import X.C1335550kkY;
import X.C1345550l0g;
import X.C1DRP;
import X.C2189241AfP;
import X.C2193291Alw;
import X.C2194511Anu;
import X.C2194521Anv;
import X.C2194541Anx;
import X.C2194581Ao1;
import X.C2195781Apx;
import X.C2197471Asg;
import X.C890410Ypg;
import X.CountDownTimerC1216390heM;
import X.InterfaceC1216280heB;
import X.InterfaceC2192231AkE;
import X.InterfaceC2194211AnQ;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2194801AoN;
import X.InterfaceC2195411ApM;
import X.InterfaceC2199061AvF;
import Y.ACListenerS63S0100000_26;
import Y.ACListenerS82S0100000_46;
import android.app.Activity;
import android.app.Application;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.util.LongSparseArray;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.dsp.entrance.DspHelper;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.RecommendPlaylist;
import com.ss.android.ugc.aweme.external.AggregatedParams;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.miniluna.AbsLunaMinibarView;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.minibar.IMiniBarService;
import com.ss.android.ugc.aweme.music.MusicServiceController;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.service.MusicAbilityServiceImpl;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musiclist.PlaylistProvider;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService;
import com.ss.android.ugc.aweme.player.plugin.IExternalAudioLogService;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.MusicBackgroundPlayEvent;
import com.ss.android.ugc.aweme.search.mob.PlayMusicMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS56S1300000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class MusicPlayHelper extends ViewModel {
    public static final /* synthetic */ int z = 0;
    public C1DRP c;
    public Music d;
    public CountDownTimerC1216390heM e;
    public boolean i;
    public boolean k;

    /* renamed from: m, reason: collision with root package name */
    public Integer f9400m;
    public volatile boolean n;
    public boolean o;
    public boolean p;
    public InterfaceC1216280heB r;
    public boolean u;
    public final C1217950hgs v;
    public final C2194511Anu w;
    public final C1216430heQ x;
    public final LongSparseArray<Observer<Pair<Integer, Long>>> y;
    public List<Track> a = CollectionsKt__CollectionsKt.emptyList();
    public final NextLiveData<Pair<Integer, Long>> b = new NextLiveData<>();
    public final HashMap<String, MusicServiceController> f = new HashMap<>();
    public MusicServiceController g = tl1("search", false);
    public final NextLiveData<C1345550l0g> h = new NextLiveData<>();
    public String j = "search";
    public boolean l = true;
    public String q = "";
    public final Lazy s = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(170));

    /* renamed from: t, reason: collision with root package name */
    public final C1216410heO f9401t = new ActivityStack.OnAppBackGroundListener() { // from class: X.0heO
        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppForeground() {
        }

        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppBackground() {
            MusicPlayHelper musicPlayHelper = this.a;
            C1216400heN c1216400heNGl1 = musicPlayHelper.gl1();
            if (musicPlayHelper.ll1(musicPlayHelper.dl1())) {
                MusicBackgroundPlayEvent musicBackgroundPlayEvent = new MusicBackgroundPlayEvent();
                musicBackgroundPlayEvent.LJJLL(c1216400heNGl1.LIZLLL);
                musicBackgroundPlayEvent.LJLI(c1216400heNGl1.LJ);
                musicBackgroundPlayEvent.LJJIL(String.valueOf(musicPlayHelper.dl1()));
                musicBackgroundPlayEvent.LJJIJIIJI(c1216400heNGl1.LIZIZ);
                musicBackgroundPlayEvent.post();
            }
        }
    };

    public final C2194581Ao1 cl1() {
        return this.g.LIZJ();
    }

    public final void sl1() {
        ul1(true, false);
    }

    public final PlaybackState el1() {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJ = this.g.LJ();
        if (interfaceC2194661Ao9LJ != null) {
            return interfaceC2194661Ao9LJ.LIZ();
        }
        return null;
    }

    public final C1216110hdu fl1() {
        return (C1216110hdu) this.s.getValue();
    }

    public final long dl1() throws NumberFormatException {
        String id;
        long j = -1;
        try {
            C2194581Ao1 c2194581Ao1Cl1 = cl1();
            if (c2194581Ao1Cl1 != null && (id = c2194581Ao1Cl1.getId()) != null) {
                j = Long.parseLong(id);
                return j;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.h.MusicPlayHelper", "getCurrentPlayId", "java/lang/Exception", ProfileManager.VERSION);
        }
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1216400heN gl1() {
        C1216400heN c1216400heN = this.g.LIZLLL;
        if (c1216400heN == null) {
            return new C1216400heN(0, (String) null, (boolean) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (JSONObject) (0 == true ? 1 : 0), 1023);
        }
        return c1216400heN;
    }

    public final PageContext hl1() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("search_");
        sb.append(System.currentTimeMillis());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("search_");
        sb2.append(System.currentTimeMillis());
        PageContext pageContext = new PageContext(new MDPageKey(StringBuilderCache.release(sb2)), strRelease);
        MobParam mobParam = pageContext.c;
        if (mobParam != null) {
            al1(mobParam);
        }
        return pageContext;
    }

    public final void ql1() {
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            Observer<Pair<Integer, Long>> observerValueAt = this.y.valueAt(i);
            Intrinsics.checkNotNullExpressionValue(observerValueAt, "valueAt(...)");
            rl1(observerValueAt);
        }
        this.y.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0heO] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.1Anu] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0heQ] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0hgs, android.app.Application$ActivityLifecycleCallbacks] */
    public MusicPlayHelper() {
        ?? r1 = new Application.ActivityLifecycleCallbacks() { // from class: X.0hgs
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (!(activity instanceof SearchResultActivity)) {
                    MusicPlayHelper musicPlayHelper = this.a;
                    if (!musicPlayHelper.u) {
                        musicPlayHelper.ul1(true, false);
                    }
                }
            }
        };
        this.v = r1;
        EventBusWrapper.register(this);
        ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(r1);
        this.w = new GenericLifecycleObserver() { // from class: X.1Anu
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                InterfaceC2194801AoN interfaceC2194801AoNLJFF;
                C2194581Ao1 current;
                IExternalAudioLogService iExternalAudioLogService;
                PlaybackState playbackStateEl1;
                InterfaceC2195411ApM interfaceC2195411ApMLIZLLL;
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                MusicPlayHelper musicPlayHelper = this.a;
                if (event == Lifecycle.Event.ON_STOP) {
                    musicPlayHelper.n = Intrinsics.areEqual(ActivityStack.getTopActivity(), source);
                    musicPlayHelper.ul1(true, false);
                }
                if (event == Lifecycle.Event.ON_RESUME) {
                    musicPlayHelper.n = false;
                    musicPlayHelper.o = false;
                    C2194581Ao1 c2194581Ao1Cl1 = musicPlayHelper.cl1();
                    String id = null;
                    if (c2194581Ao1Cl1 != null) {
                        id = c2194581Ao1Cl1.getId();
                    }
                    if (Intrinsics.areEqual(id, musicPlayHelper.q) && (playbackStateEl1 = musicPlayHelper.el1()) != null && playbackStateEl1.isPlayingState() && (interfaceC2195411ApMLIZLLL = musicPlayHelper.g.LIZLLL()) != null) {
                        interfaceC2195411ApMLIZLLL.LJJIII(true);
                    }
                    MusicServiceController musicServiceController = musicPlayHelper.g;
                    if (musicServiceController.LIZIZ.LIZ) {
                        ServiceCenter serviceCenter = ServiceCenter.LIZ;
                        String str = musicServiceController.LIZ;
                        serviceCenter.getClass();
                        InterfaceC2199861AwX interfaceC2199861AwXLIZLLL = ServiceCenter.LIZLLL(InterfaceC2192231AkE.class, str);
                        if ((interfaceC2199861AwXLIZLLL instanceof IExternalAudioLogService) && (iExternalAudioLogService = (IExternalAudioLogService) interfaceC2199861AwXLIZLLL) != null) {
                            iExternalAudioLogService.onPageChangeToExternal();
                        }
                    } else {
                        ServiceCenter serviceCenter2 = ServiceCenter.LIZ;
                        String str2 = musicServiceController.LIZ;
                        serviceCenter2.getClass();
                        IAudioLoggerEventService iAudioLoggerEventService = (IAudioLoggerEventService) ServiceCenter.LIZLLL(InterfaceC2192231AkE.class, str2);
                        if (iAudioLoggerEventService != null) {
                            iAudioLoggerEventService.LJ();
                        }
                    }
                    C1216400heN c1216400heN = musicServiceController.LJ;
                    if (c1216400heN != null) {
                        musicServiceController.LIZLLL = c1216400heN;
                    }
                    if (musicServiceController.LJIIL) {
                        String str3 = musicServiceController.LIZ;
                        InterfaceC2191971Ajo interfaceC2191971Ajo = musicServiceController.LJFF;
                        if (interfaceC2191971Ajo != null) {
                            ServiceCenter.LIZ.LIZIZ(str3, InterfaceC2191971Ajo.class, interfaceC2191971Ajo);
                        }
                        InterfaceC2192601Akp interfaceC2192601Akp = musicServiceController.LJIILLIIL;
                        if (interfaceC2192601Akp != null) {
                            ServiceCenter.LIZ.LIZIZ(str3, InterfaceC2192601Akp.class, interfaceC2192601Akp);
                        }
                        InterfaceC2195411ApM interfaceC2195411ApM = musicServiceController.LJI;
                        if (interfaceC2195411ApM != null) {
                            ServiceCenter.LIZ.LIZIZ(str3, InterfaceC2195411ApM.class, interfaceC2195411ApM);
                            InterfaceC2194801AoN interfaceC2194801AoNLJFF2 = musicServiceController.LJFF();
                            if (interfaceC2194801AoNLJFF2 != null && (current = interfaceC2194801AoNLJFF2.getCurrent()) != null) {
                                interfaceC2195411ApM.LJIJJ(current);
                                interfaceC2195411ApM.LJJIII(true);
                            }
                        }
                        InterfaceC2197461Asf interfaceC2197461Asf = musicServiceController.LJII;
                        if (interfaceC2197461Asf != null) {
                            ServiceCenter.LIZ.LIZIZ(str3, InterfaceC2197461Asf.class, interfaceC2197461Asf);
                        }
                        InterfaceC2197421Asb interfaceC2197421Asb = musicServiceController.LJIIIIZZ;
                        if (interfaceC2197421Asb != null) {
                            ServiceCenter.LIZ.LIZIZ(str3, InterfaceC2197421Asb.class, interfaceC2197421Asb);
                        }
                        InterfaceC2197451Ase interfaceC2197451Ase = musicServiceController.LJIIIZ;
                        if (interfaceC2197451Ase != null) {
                            ServiceCenter.LIZ.LIZIZ(str3, InterfaceC2197451Ase.class, interfaceC2197451Ase);
                        }
                        musicServiceController.LJIIL = false;
                    }
                    if (!musicServiceController.LIZIZ.LIZ && (interfaceC2194801AoNLJFF = musicServiceController.LJFF()) != null) {
                        PlayMode playMode = PlayMode.SINGLE_LOOP;
                        musicServiceController.LJIILIIL = playMode;
                        interfaceC2194801AoNLJFF.LJJIZ(playMode);
                        InterfaceC2195061Aon interfaceC2195061AonLJIILIIL = interfaceC2194801AoNLJFF.LJIILIIL();
                        if (interfaceC2195061AonLJIILIIL != null) {
                            interfaceC2195061AonLJIILIIL.setHasMore(false);
                        }
                    }
                    musicPlayHelper.u = true;
                }
                if (event == Lifecycle.Event.ON_PAUSE) {
                    musicPlayHelper.u = false;
                }
            }
        };
        this.x = new InterfaceC2199061AvF() { // from class: X.0heQ
            @Override // X.InterfaceC2199061AvF
            public final void onBufferingUpdate(float f) {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onCompletion() {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPlaybackTimeChangedFast(long j) {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPrepare() {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPrepared() {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onVideoSizeChanged(int i, int i2) {
            }

            /* JADX WARN: Type inference failed for: r0v27, types: [X.0heM, android.os.CountDownTimer, java.lang.Object] */
            @Override // X.InterfaceC2199061AvF
            public final void onRenderStart() {
                String strLIZLLL;
                String str;
                SearchCommonMobParam searchCommonMobParamLIZ;
                final MusicPlayHelper musicPlayHelper = this.a;
                Music music = musicPlayHelper.d;
                if (music != null) {
                    CountDownTimerC1216390heM countDownTimerC1216390heM = musicPlayHelper.e;
                    if (countDownTimerC1216390heM != null) {
                        countDownTimerC1216390heM.cancel();
                    }
                    if (music.getDuration() != music.getRealAuditionDuration()) {
                        final long realAuditionDuration = music.getRealAuditionDuration() * 1000;
                        if (realAuditionDuration <= 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("MusicPlayHelper: audition_duration is zero, music id: ");
                            sb.append(music.getId());
                            C1181120gjT.LIZLLL("MusicPlayHelper", StringBuilderCache.release(sb));
                        } else {
                            ?? r0 = new CountDownTimer(realAuditionDuration) { // from class: X.0heM
                                public AsyncContext _async_context;

                                @Override // android.os.CountDownTimer
                                public final void onTick(long j) {
                                }

                                @Override // android.os.CountDownTimer
                                public final void onFinish() {
                                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                    try {
                                        musicPlayHelper.sl1();
                                    } finally {
                                        CallbackContextCarrier.restore(zReplay);
                                    }
                                }
                            };
                            musicPlayHelper.e = r0;
                            CallbackContextCarrier.captureAndSet(r0);
                            r0.start();
                        }
                    }
                }
                if (!this.a.gl1().LIZJ) {
                    String strValueOf = String.valueOf(this.a.dl1());
                    int i = this.a.gl1().LIZ;
                    String str2 = this.a.gl1().LIZIZ;
                    if (Intrinsics.areEqual(str2, "general_search")) {
                        strLIZLLL = C1176270gbe.LIZLLL();
                    } else {
                        strLIZLLL = C1176270gbe.LIZLLL();
                    }
                    PlayMusicMobEvent playMusicMobEvent = new PlayMusicMobEvent();
                    playMusicMobEvent.LJJIL(strValueOf);
                    playMusicMobEvent.LJJIJIIJI(str2);
                    playMusicMobEvent.LJJJLZIJ("click_play_music");
                    playMusicMobEvent.LJJLIIIJLJLI(Integer.valueOf(i));
                    playMusicMobEvent.LJJLIIIJL(C1972707hK.LIZ.LIZIZ(strLIZLLL));
                    ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
                    if (iSearchCommonMobParamProviderLIZ == null || (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) == null || (str = searchCommonMobParamLIZ.LIZIZ) == null) {
                        str = "";
                    }
                    playMusicMobEvent.LJJZ(str);
                    playMusicMobEvent.post();
                }
            }

            @Override // X.InterfaceC2199061AvF
            public final void onError(C2195581Apd errorCode) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            }

            @Override // X.InterfaceC2199061AvF
            public final void onLoadStateChanged(LoadingState loadingState) {
                Intrinsics.checkNotNullParameter(loadingState, "loadingState");
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPlayableChanged(C2194581Ao1 playable) {
                Intrinsics.checkNotNullParameter(playable, "playable");
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPlayerInfoSet(IPlayable playable) {
                Intrinsics.checkNotNullParameter(playable, "playable");
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPlaybackTimeChanged(long j) {
                this.a.wl1(Long.valueOf(j));
            }

            @Override // X.InterfaceC2199061AvF
            public final void onSeekStateChanged(SeekState seekState) {
                Long lValueOf;
                Intrinsics.checkNotNullParameter(seekState, "seekState");
                if (seekState == SeekState.SEEK_SUCCESS) {
                    MusicPlayHelper musicPlayHelper = this.a;
                    InterfaceC2194661Ao9 interfaceC2194661Ao9LJ = musicPlayHelper.g.LJ();
                    if (interfaceC2194661Ao9LJ != null) {
                        lValueOf = Long.valueOf(interfaceC2194661Ao9LJ.getCurrentPlaybackTime());
                    } else {
                        lValueOf = null;
                    }
                    musicPlayHelper.wl1(lValueOf);
                }
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPlaybackStateChanged(PlaybackState currentState) {
                Intrinsics.checkNotNullParameter(currentState, "currentState");
                int i = C1216450heS.LIZ[currentState.ordinal()];
                if (i != 1 && i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            ActivityStack.addAppBackGroundListener(this.a.f9401t);
                            this.a.b.setValue(new Pair<>(2, Long.valueOf(this.a.dl1())));
                            return;
                        }
                        return;
                    }
                    ActivityStack.removeAppBackGroundListener(this.a.f9401t);
                    this.a.b.setValue(new Pair<>(0, Long.valueOf(this.a.dl1())));
                    return;
                }
                this.a.b.setValue(new Pair<>(3, Long.valueOf(this.a.dl1())));
                ActivityStack.removeAppBackGroundListener(this.a.f9401t);
            }
        };
        this.y = new LongSparseArray<>();
    }

    public final boolean jl1() {
        Pair<Integer, Long> value;
        Long second;
        Pair<Integer, Long> value2;
        if (this.b.getValue() == null) {
            return false;
        }
        Pair<Integer, Long> value3 = this.b.getValue();
        if ((value3 == null || value3.getFirst().intValue() != 2) && ((value = this.b.getValue()) == null || value.getFirst().intValue() != 1)) {
            return false;
        }
        Pair<Integer, Long> value4 = this.b.getValue();
        Long lValueOf = null;
        if (value4 != null) {
            second = value4.getSecond();
        } else {
            second = null;
        }
        Music music = this.d;
        if (music != null) {
            lValueOf = Long.valueOf(music.getId());
        }
        if (!Intrinsics.areEqual(second, lValueOf) && ((value2 = this.b.getValue()) == null || value2.getSecond().longValue() != dl1())) {
            return false;
        }
        return true;
    }

    public final void ml1() {
        AbsLunaMinibarView absLunaMinibarView;
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        IMiniBarService iMiniBarService;
        MusicServiceController musicServiceController = this.g;
        PageContext pageContext = hl1();
        musicServiceController.getClass();
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        if (musicServiceController.LJIJ && (absLunaMinibarView = musicServiceController.LJIIZILJ) != null && absLunaMinibarView.isShowing()) {
            musicServiceController.LJIJ = false;
            C2194581Ao1 c2194581Ao1LIZJ = musicServiceController.LIZJ();
            if ((c2194581Ao1LIZJ instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194581Ao1LIZJ) != null && (lunaOriginData = mDLunaDataSource.getLunaOriginData()) != null && (iMiniBarService = (IMiniBarService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IMiniBarService.class))) != null) {
                iMiniBarService.LIZJ(lunaOriginData, pageContext);
            }
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        EventBusWrapper.unregister(this);
        ActivityStack.removeAppBackGroundListener(this.f9401t);
        ApplicationHolder.getApplication().unregisterActivityLifecycleCallbacks(this.v);
        CountDownTimerC1216390heM countDownTimerC1216390heM = this.e;
        if (countDownTimerC1216390heM != null) {
            countDownTimerC1216390heM.cancel();
        }
        sl1();
        Collection<MusicServiceController> collectionValues = this.f.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (MusicServiceController musicServiceController : collectionValues) {
            musicServiceController.LJIIJJI(null);
            C1216430heQ listener = this.x;
            Intrinsics.checkNotNullParameter(listener, "listener");
            InterfaceC2194661Ao9 interfaceC2194661Ao9LJ = musicServiceController.LJ();
            if (interfaceC2194661Ao9LJ != null) {
                interfaceC2194661Ao9LJ.LJJJJZ(listener);
            }
            musicServiceController.LJIIJ();
        }
        this.f.clear();
        C1DRP c1drp = this.c;
        if (c1drp != null) {
            c1drp.LIZLLL();
        }
    }

    public final void rl1(Observer<Pair<Integer, Long>> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.b.removeObserver(observer);
    }

    public final void vl1(C1216400heN musicMobParam) {
        Intrinsics.checkNotNullParameter(musicMobParam, "musicMobParam");
        this.g.LIZIZ(musicMobParam);
        if (this.g.LIZIZ.LIZ) {
            fl1().LIZ = musicMobParam;
        }
    }

    public final void Zk1(AbsLunaMinibarView absLunaMinibarView) {
        boolean z2;
        this.g.LJIIJJI(absLunaMinibarView);
        MusicServiceController musicServiceController = this.g;
        if (absLunaMinibarView == null) {
            z2 = true;
        } else {
            z2 = musicServiceController.LJIJ;
        }
        musicServiceController.LJIJ = z2;
        if (absLunaMinibarView != null) {
            absLunaMinibarView.showPlayList(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(absLunaMinibarView, new ACListenerS82S0100000_46(this, 9));
            absLunaMinibarView.setPlayButtonClickListener(new ACListenerS63S0100000_26(this, 7));
            absLunaMinibarView.setGuideUseClickListener(new ACListenerS82S0100000_46(this, 10));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void al1(MobParam mobParam) {
        MiniLunaEnterData miniLunaEnterData;
        if (mobParam.getMiniLunaEnterData() == null || (miniLunaEnterData = mobParam.getMiniLunaEnterData()) == null || miniLunaEnterData.a == null) {
            mobParam.setMiniLunaEnterData(new MiniLunaEnterData(gl1().LIZIZ, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 14));
        }
    }

    public final Track il1(String trackId) {
        Object next;
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Iterator<T> it = this.a.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Track) next).getId(), trackId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (Track) next;
    }

    public final boolean kl1(long j) {
        Pair<Integer, Long> value;
        Pair<Integer, Long> value2;
        if (this.b.getValue() == null || (value = this.b.getValue()) == null || value.getFirst().intValue() != 1 || (value2 = this.b.getValue()) == null || value2.getSecond().longValue() != j) {
            return false;
        }
        return true;
    }

    public final boolean ll1(long j) {
        Pair<Integer, Long> value;
        Pair<Integer, Long> value2;
        if (this.b.getValue() == null || (value = this.b.getValue()) == null || value.getFirst().intValue() != 2 || (value2 = this.b.getValue()) == null || value2.getSecond().longValue() != j) {
            return false;
        }
        return true;
    }

    @Subscribe
    public final void onReceiveMusicCollectEvent(C1335550kkY event) {
        String id;
        C2194521Anv c2194521Anv;
        CollectStatus collectStatus;
        Intrinsics.checkNotNullParameter(event, "event");
        C2194581Ao1 c2194581Ao1Cl1 = cl1();
        if (!(c2194581Ao1Cl1 instanceof C2194521Anv) || c2194581Ao1Cl1 == null || (id = c2194581Ao1Cl1.getId()) == null || !Intrinsics.areEqual(id, event.LIZIZ.getMusicId())) {
            return;
        }
        C2194581Ao1 c2194581Ao1Cl12 = cl1();
        if ((c2194581Ao1Cl12 instanceof C2194521Anv) && (c2194521Anv = (C2194521Anv) c2194581Ao1Cl12) != null) {
            C2195781Apx c2195781Apx = CollectStatus.Companion;
            int i = event.LIZ;
            c2195781Apx.getClass();
            if (i == 0) {
                collectStatus = CollectStatus.UNCOLLECTED;
            } else {
                collectStatus = CollectStatus.COLLECTED;
            }
            c2194521Anv.LJIILJJIL = collectStatus;
        }
    }

    public final void wl1(Long l) {
        if (l != null) {
            l.longValue();
            if (!Intrinsics.areEqual(String.valueOf(dl1()), this.q)) {
                return;
            }
            double dLongValue = l.longValue() / 1000.0d;
            InterfaceC1216280heB interfaceC1216280heB = this.r;
            if (interfaceC1216280heB != null) {
                interfaceC1216280heB.LIZ(dLongValue, this.q);
            }
        }
    }

    public final void Yk1(FragmentActivity lifecycleOwner, Observer observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.b.observe(lifecycleOwner, observer, false);
    }

    public final void ul1(boolean z2, boolean z3) {
        boolean z4;
        if ((!this.n || !this.l) && !this.o && !this.p) {
            z4 = false;
        } else {
            z4 = true;
        }
        this.p = false;
        if (z4) {
            return;
        }
        CountDownTimerC1216390heM countDownTimerC1216390heM = this.e;
        if (countDownTimerC1216390heM != null) {
            countDownTimerC1216390heM.cancel();
        }
        this.g.LJIIIIZZ();
        if (z2) {
            InterfaceC2195411ApM interfaceC2195411ApMLIZLLL = this.g.LIZLLL();
            if (interfaceC2195411ApMLIZLLL != null) {
                interfaceC2195411ApMLIZLLL.LJJIII(false);
            }
            if (z3 || !this.g.LJIIJ) {
                this.g.LJIIL();
            }
        }
    }

    public final MusicServiceController tl1(String str, boolean z2) {
        String str2;
        MusicServiceController musicServiceController = this.f.get(str);
        if (musicServiceController == null) {
            musicServiceController = new MusicServiceController(str, new C890410Ypg(z2));
            this.f.put(str, musicServiceController);
        }
        if (!Intrinsics.areEqual(musicServiceController, this.g)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switch music controller: from ");
            MusicServiceController musicServiceController2 = this.g;
            String str3 = null;
            if (musicServiceController2 != null) {
                str2 = musicServiceController2.LIZ;
            } else {
                str2 = null;
            }
            sb.append(str2);
            sb.append(" to ");
            sb.append(musicServiceController.LIZ);
            C1181120gjT.LIZLLL("MusicPlayHelper", StringBuilderCache.release(sb));
            MusicServiceController musicServiceController3 = this.g;
            if (musicServiceController3 != null) {
                str3 = musicServiceController3.LIZ;
            }
            if (Intrinsics.areEqual(str3, this.j)) {
                MusicServiceController musicServiceController4 = this.g;
                if (musicServiceController4 != null) {
                    musicServiceController4.LJIIIIZZ();
                }
            } else {
                MusicServiceController musicServiceController5 = this.g;
                if (musicServiceController5 != null) {
                    musicServiceController5.LJIIL();
                }
            }
        }
        this.g = musicServiceController;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("currentMusicController: ");
        sb2.append(this.g.LIZ);
        C1181120gjT.LIZLLL("MusicPlayHelper", StringBuilderCache.release(sb2));
        MusicServiceController musicServiceController6 = this.g;
        if (musicServiceController6 != null) {
            musicServiceController6.LJIJJ = hl1();
        }
        return musicServiceController;
    }

    public final void bl1(FragmentActivity context, Music music, String enterFrom, String str) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (this.c == null) {
            this.c = new C1DRP(true, true, true, "MusicPlayHelper");
        }
        if (!NetworkUtils.isNetworkAvailable(context)) {
            DmtToast.makeNegativeToast(context, R.string.network_unavailable).show();
            return;
        }
        if (AvOutsideServiceImpl.LIZ().abTestService().needLoginBeforeRecord()) {
            String string = context.getResources().getString(R.string.__res_0x7f1181fe);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("login_title", string);
            AccountProxyService.showLogin(context, enterFrom, "click_music_shoot", c0vss.LIZ);
            return;
        }
        this.i = true;
        ServiceManagerExt.loadPlugin("m.l.plugin.tools_plugin", null).then(new ALambdaS56S1300000_28(context, music, this, str, 0)).onFailure(new ALambdaS912S0100000_28(this, 95));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void nl1(FragmentActivity context, String namespace, MobParam mobParam, boolean z2) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        MusicServiceController musicServiceControllerTl1 = tl1(namespace, false);
        PageParam pageParam = new PageParam();
        if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            str = "抖音搜索推荐";
        } else {
            str = "抖音搜索";
        }
        pageParam.buildPageTitle(str);
        pageParam.buildReleaseWhenExit(z2);
        pageParam.buildEnablePreload(false);
        HashMap<String, String> map = musicServiceControllerTl1.LJJ;
        if (map == null) {
            map = new HashMap<>();
        }
        AggregatedParams aggregatedParams = new AggregatedParams(null, map, true, true);
        EnterMiniMethod.Companion.getClass();
        DiversionEntranceParam diversionEntranceParam = new DiversionEntranceParam(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, false, AnonymousClass0206.LIZ(EnterMiniMethod.SEARCH), 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 3967);
        DspParam.CREATOR.getClass();
        C2193291Alw c2193291Alw = new C2193291Alw();
        c2193291Alw.LIZIZ(pageParam);
        al1(mobParam);
        c2193291Alw.LIZ = mobParam;
        c2193291Alw.LJFF = aggregatedParams;
        c2193291Alw.LIZJ = diversionEntranceParam;
        DspParam dspParam = new DspParam(c2193291Alw);
        this.q = String.valueOf(dl1());
        this.o = true;
        musicServiceControllerTl1.LJII();
        DspHelper.LJIIJ().openDspPlayPage(context, namespace, null, null, dspParam, true);
    }

    public static void pl1(MusicPlayHelper musicPlayHelper, FragmentActivity context, MDMediaStruct media, boolean z2, C1216400heN mobParam) throws NumberFormatException {
        long j;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(media, "media");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        musicPlayHelper.l = z2;
        MusicServiceController musicServiceControllerTl1 = musicPlayHelper.tl1("search", false);
        musicServiceControllerTl1.LIZIZ(mobParam);
        musicServiceControllerTl1.LIZ(musicPlayHelper.x);
        media.getId();
        String id = media.getId();
        if (id != null) {
            j = Long.parseLong(id);
        } else {
            j = -1;
        }
        musicPlayHelper.b.setValue(new Pair<>(1, Long.valueOf(j)));
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJ = musicServiceControllerTl1.LJ();
        if (interfaceC2194661Ao9LJ != null) {
            interfaceC2194661Ao9LJ.stop(null);
        }
        InterfaceC2192231AkE interfaceC2192231AkE = musicServiceControllerTl1.LJIILJJIL;
        if (interfaceC2192231AkE != null) {
            ServiceCenter.LIZ.LIZIZ(musicServiceControllerTl1.LIZ, InterfaceC2192231AkE.class, interfaceC2192231AkE);
        }
        InterfaceC2194211AnQ interfaceC2194211AnQ = musicServiceControllerTl1.LJIILL;
        if (interfaceC2194211AnQ != null) {
            ServiceCenter.LIZ.LIZIZ(musicServiceControllerTl1.LIZ, InterfaceC2194211AnQ.class, interfaceC2194211AnQ);
        }
        C2194521Anv c2194521AnvLIZ = C2194541Anx.LIZ(media, C2189241AfP.LJIIIIZZ);
        if (c2194521AnvLIZ != null) {
            c2194521AnvLIZ.setSourceQueue("single");
            try {
                C1216400heN c1216400heN = musicServiceControllerTl1.LIZLLL;
                if (c1216400heN != null) {
                    str = c1216400heN.LIZLLL;
                    str2 = c1216400heN.LJ;
                } else {
                    str = null;
                    str2 = null;
                }
                if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("search_id", str);
                    jSONObject.put("search_result_id", str2);
                    c2194521AnvLIZ.LJIJJLI.put("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.mus12", "pl", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            InterfaceC2194801AoN interfaceC2194801AoNLJFF = musicServiceControllerTl1.LJFF();
            if (interfaceC2194801AoNLJFF != null) {
                RecommendPlaylist recommendPlaylistLIZIZ = PlaylistProvider.LIZJ().LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(c2194521AnvLIZ));
                recommendPlaylistLIZIZ.setHasMore(false);
                interfaceC2194801AoNLJFF.LJJJJZI(recommendPlaylistLIZIZ);
                interfaceC2194801AoNLJFF.LJJIZ(musicServiceControllerTl1.LJIILIIL);
                InterfaceC2194661Ao9 interfaceC2194661Ao9LJ2 = musicServiceControllerTl1.LJ();
                if (interfaceC2194661Ao9LJ2 != null) {
                    interfaceC2194661Ao9LJ2.play(null);
                }
            }
            InterfaceC2195411ApM interfaceC2195411ApMLIZLLL = musicServiceControllerTl1.LIZLLL();
            if (interfaceC2195411ApMLIZLLL != null) {
                interfaceC2195411ApMLIZLLL.LJJIII(musicServiceControllerTl1.LJIIJJI);
            }
        }
        if (musicServiceControllerTl1.LIZIZ.LIZ) {
            musicPlayHelper.k = true;
        }
        context.getLifecycle().addObserver(musicPlayHelper.w);
        EventBusWrapper.post(new C2197471Asg());
    }

    public static void ol1(MusicPlayHelper musicPlayHelper, FragmentActivity context, Music music, boolean z2, PlayMode playMode, C1216400heN mobParam, boolean z3, int i) {
        String namespace;
        List<String> urlList;
        if ((i & 4) != 0) {
            z2 = true;
        }
        if ((i & 8) != 0) {
            playMode = PlayMode.SINGLE_LOOP;
        }
        if ((i & 32) != 0) {
            namespace = "search";
        } else {
            namespace = null;
        }
        if ((i & 64) != 0) {
            z3 = false;
        }
        musicPlayHelper.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        musicPlayHelper.d = music;
        musicPlayHelper.l = z2;
        MusicServiceController musicServiceControllerTl1 = musicPlayHelper.tl1(namespace, false);
        musicServiceControllerTl1.LIZIZ(mobParam);
        music.getMid();
        if (MusicAbilityServiceImpl.LJ().LIZ(music.convertToMusicModel(), context, true)) {
            musicServiceControllerTl1.LIZ(musicPlayHelper.x);
            musicPlayHelper.b.setValue(new Pair<>(1, Long.valueOf(music.getId())));
            UrlModel playUrl = music.getPlayUrl();
            if (playUrl != null && (urlList = playUrl.getUrlList()) != null) {
                if (urlList.size() > 0) {
                    musicPlayHelper.g.LJIIIZ(music, playMode, z3);
                    if (musicPlayHelper.g.LIZIZ.LIZ) {
                        musicPlayHelper.k = true;
                    }
                } else {
                    String offlineDesc = music.getOfflineDesc();
                    if (TextUtils.isEmpty(offlineDesc)) {
                        offlineDesc = context.getString(R.string.__res_0x7f11602a);
                    }
                    DmtToast.makeNeutralToast(context, offlineDesc).show();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Music Url List size is zero, and music id:  ");
                    sb.append(music.getId());
                    C1181120gjT.LIZLLL("MusicPlayHelper", StringBuilderCache.release(sb));
                }
            } else {
                String offlineDesc2 = music.getOfflineDesc();
                if (TextUtils.isEmpty(offlineDesc2)) {
                    offlineDesc2 = context.getString(R.string.__res_0x7f11602a);
                }
                DmtToast.makeNeutralToast(context, offlineDesc2).show();
            }
            context.getLifecycle().addObserver(musicPlayHelper.w);
            EventBusWrapper.post(new C2197471Asg());
        }
    }
}
