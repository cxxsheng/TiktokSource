package com.ss.android.ugc.aweme.xsearch.music;

import X.C0XNL;
import X.C0Y8S;
import X.C0YSS;
import X.C0ZIJ;
import X.C1220080hkJ;
import X.C1337660knx;
import X.C2199221AvV;
import X.C2201731AzY;
import X.C901620ZIn;
import X.InterfaceC2188361Adz;
import X.InterfaceC2195491ApU;
import X.InterfaceC2195991AqI;
import X.InterfaceC873680Y9b;
import X.InterfaceC889180Ynh;
import Y.AConsumerS133S0100000_46;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.helper.AmbientBackgroundHelper;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel;
import com.ss.android.ugc.aweme.helper.ambient.TabInfo;
import com.ss.android.ugc.aweme.music.fullsong.service.FullSongServiceImpl;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController;
import com.ss.android.ugc.aweme.musiclist.PlaybackStatus;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.media.music.SearchMusicPlayScrollStateObserver;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class SearchMusicForLynx extends FrameLayout implements C0Y8S, InterfaceC2195991AqI, InterfaceC2188361Adz, InterfaceC2195491ApU, InterfaceC873680Y9b, InterfaceC889180Ynh {
    public static final /* synthetic */ int q = 0;
    public Function2<? super String, ? super Map<String, ? extends Object>, Unit> a;
    public SearchMusicPlayScrollStateObserver b;
    public a0 c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public boolean g;
    public boolean h;
    public final C2201731AzY i;
    public int j;
    public final Lazy k;
    public final Set<String> l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f13727m;
    public MDMediaStruct n;
    public C1337660knx o;
    public boolean p;

    @Override // X.InterfaceC889180Ynh
    public final InterfaceC873680Y9b LJIIJ() {
        return this;
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    @Override // X.InterfaceC2188361Adz
    public final void loadMore(Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
    }

    @Override // X.InterfaceC2195491ApU
    public final void onCompletion() {
    }

    @Override // X.InterfaceC2195491ApU
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // X.InterfaceC2195991AqI
    public final boolean rq0(int i, String str, WeakReference weakReference) {
        return false;
    }

    public final Function2<String, Map<String, ? extends Object>, Unit> getMEventChangeListener() {
        return this.a;
    }

    public final C1337660knx getPlayerControllerContext() {
        return this.o;
    }

    public final a0 getScrollStateManager() {
        return this.c;
    }

    public final SearchMusicPlayScrollStateObserver getScrollStateObserver() {
        return this.b;
    }

    public final int getSessionId() {
        return this.j;
    }

    @Override // X.InterfaceC889180Ynh
    public final ScrollStateObserver n2() {
        return this.b;
    }

    @Override // X.C0Y8T
    public final int sessionId() {
        return this.j;
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        return getItemView();
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
        getMusicListPlayerController().detach();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        getMusicListPlayerController().pause();
        getMusicListPlayerController().LJJII(false);
    }

    public final View getItemView() {
        return (View) this.k.getValue();
    }

    public final IMusicListPlayerController getMusicListPlayerController() {
        return (IMusicListPlayerController) this.d.getValue();
    }

    public final String getNameSpace() {
        return getMusicListPlayerController().getNameSpace();
    }

    public final SearchIntermediateViewModel getSearchIntermediateViewModel() {
        return (SearchIntermediateViewModel) this.e.getValue();
    }

    public final SearchTabStatusViewModel getSearchTabStatusViewModel() {
        return (SearchTabStatusViewModel) this.f.getValue();
    }

    private final boolean getIntermediatePageHide() {
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        SearchIntermediateViewModel searchIntermediateViewModel = getSearchIntermediateViewModel();
        if (searchIntermediateViewModel == null || (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) == null || (value = nextLiveDataYl1.getValue()) == null || value.intValue() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        if (!this.g) {
            getMusicListPlayerController().pause();
            getMusicListPlayerController().LJJII(false);
        } else {
            getMusicListPlayerController().LJIIZILJ();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
        if (this.h && !this.p && getIntermediatePageHide()) {
            getMusicListPlayerController().resume();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getMusicListPlayerController().pause();
        SearchMediaCenter.LIZ.LJIJ(this);
        a0 a0Var = this.c;
        if (a0Var != null) {
            a0Var.LJIJJ(this.b);
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        SearchTabStatusViewModel searchTabStatusViewModel;
        NextLiveData<TabInfo> nextLiveDataZk1;
        TabInfo value;
        if (getMusicListPlayerController().LJIILL() == PlaybackStatus.PAUSE && !this.p && getIntermediatePageHide() && (searchTabStatusViewModel = getSearchTabStatusViewModel()) != null && (nextLiveDataZk1 = searchTabStatusViewModel.Zk1()) != null && (value = nextLiveDataZk1.getValue()) != null && value.LIZ == 0) {
            getMusicListPlayerController().resume();
            getMusicListPlayerController().LJJII(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        C0YSS c0yssLIZ;
        super.onAttachedToWindow();
        View itemView = getItemView();
        a0 a0Var = null;
        if (itemView != null && (c0yssLIZ = C1220080hkJ.LIZ(itemView)) != null) {
            a0Var = c0yssLIZ.LIZ;
        }
        this.c = a0Var;
        SearchMediaCenter.LIZ.LJIILJJIL(this);
        a0 a0Var2 = this.c;
        if (a0Var2 != null) {
            a0Var2.LJIJI(this.b);
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
        Long lValueOf;
        MDMusic music;
        if (this.g) {
            getMusicListPlayerController().LJIJI();
            Pair[] pairArr = new Pair[2];
            MDMediaStruct mDMediaStruct = this.n;
            if (mDMediaStruct != null && (music = mDMediaStruct.getMusic()) != null) {
                lValueOf = Long.valueOf(music.getId());
            } else {
                lValueOf = null;
            }
            pairArr[0] = TuplesKt.to("music_id", String.valueOf(lValueOf));
            pairArr[1] = TuplesKt.to("playbacktime", Float.valueOf(getMusicListPlayerController().getCurrentPlaybackTime() / 1000));
            LIZJ("playbacktimechanged", MapsKt__MapsKt.hashMapOf(pairArr));
            this.g = false;
            return;
        }
        if (this.h) {
            this.h = false;
        } else if (getMusicListPlayerController().LJIILL() == PlaybackStatus.PAUSE && !this.p && getIntermediatePageHide()) {
            getMusicListPlayerController().resume();
        }
    }

    public final void setEventChangeListener(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        this.a = function2;
    }

    public final void setGotoPlayPage(boolean z) {
        this.g = z;
    }

    public final void setInBackground(boolean z) {
        this.h = z;
    }

    public final void setMEventChangeListener(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        this.a = function2;
    }

    public final void setPlayerControllerContext(C1337660knx c1337660knx) {
        this.o = c1337660knx;
    }

    public final void setScrollStateManager(a0 a0Var) {
        this.c = a0Var;
    }

    public final void setScrollStateObserver(SearchMusicPlayScrollStateObserver searchMusicPlayScrollStateObserver) {
        this.b = searchMusicPlayScrollStateObserver;
    }

    public final void setSessionId(int i) {
        this.j = i;
    }

    @Override // X.C0Y8T
    public final void LJII(int i) {
        if (this.j == i) {
            this.j = -1;
        }
    }

    public final void LIZ(SearchBackgroundConfig config) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(config, "config");
        View itemView = getItemView();
        Context context = null;
        if (itemView != null) {
            context = itemView.getContext();
        }
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            EventBusWrapper.post(new C901620ZIn(config));
            if (SearchAmbientRefactorAB.LIZ()) {
                ScrollHeadBgHelper scrollHeadBgHelper = C0ZIJ.LIZIZ(fragmentActivity).e;
                if (scrollHeadBgHelper != null) {
                    scrollHeadBgHelper.Al1(config);
                    return;
                }
                return;
            }
            AmbientBackgroundHelper ambientBackgroundHelper = C0ZIJ.LIZIZ(fragmentActivity).f;
            if (ambientBackgroundHelper == null) {
                return;
            }
            ambientBackgroundHelper.yl1(config);
        }
    }

    public final void LIZLLL(MDMediaStruct media) {
        SearchTabStatusViewModel searchTabStatusViewModel;
        NextLiveData<TabInfo> nextLiveDataZk1;
        TabInfo value;
        Intrinsics.checkNotNullParameter(media, "media");
        if (getIntermediatePageHide() && (searchTabStatusViewModel = getSearchTabStatusViewModel()) != null && (nextLiveDataZk1 = searchTabStatusViewModel.Zk1()) != null && (value = nextLiveDataZk1.getValue()) != null && value.LIZ == 0) {
            this.n = media;
            getMusicListPlayerController().LJIILJJIL(media);
            getMusicListPlayerController().LJJII(true);
            this.p = false;
        }
    }

    @Override // X.InterfaceC2195491ApU
    public final void onCurrentPlayItemChanged(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        LIZJ("musicchanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("index", -1), TuplesKt.to("music_id", id)));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.mu.SearchMusicForLynx", "com_ss_android_ugc_aweme_xsearch_music_SearchMusicForLynx_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1AzY, com.ss.android.ugc.aweme.utils.ActivityStack$OnAppBackGroundListener] */
    public SearchMusicForLynx(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(562));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1175));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1176));
        ?? r2 = new ActivityStack.OnAppBackGroundListener() { // from class: X.1AzY
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                this.a.setInBackground(true);
            }
        };
        this.i = r2;
        this.j = -1;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1099));
        this.l = SetsKt__SetsJVMKt.setOf("playbacktimechanged");
        ActivityStack.addAppBackGroundListener(r2);
        ALambdaS930S0100000_46 aLambdaS930S0100000_46 = new ALambdaS930S0100000_46(this, 793);
        SearchMusicPlayScrollStateObserver searchMusicPlayScrollStateObserver = new SearchMusicPlayScrollStateObserver();
        aLambdaS930S0100000_46.invoke(searchMusicPlayScrollStateObserver);
        this.b = searchMusicPlayScrollStateObserver;
    }

    public final void LIZIZ(Music music) {
        Disposable disposable;
        Intrinsics.checkNotNullParameter(music, "music");
        Disposable disposable2 = this.f13727m;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.f13727m) != null) {
            disposable.dispose();
        }
        this.f13727m = FullSongServiceImpl.LIZJ().LIZIZ(music).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS914S0100000_30(this, 1184), 124), new AConsumerS133S0100000_46((Function1) new ALambdaS914S0100000_30(this, 1185), 124));
    }

    public final void setLogExtra(HashMap<String, Object> logExtra) throws JSONException {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        IMusicListPlayerController musicListPlayerController = getMusicListPlayerController();
        C1337660knx c1337660knx = new C1337660knx(5, "general_search");
        c1337660knx.LIZJ = "music_songlist";
        c1337660knx.LIZLLL = "general_search";
        c1337660knx.LJ = "music_songlist";
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("search_enter_from", logExtra.get("search_enter_from"));
        jSONObject.put("search_id", logExtra.get("search_id"));
        jSONObject.put("search_keyword", logExtra.get("search_keyword"));
        jSONObject.put("search_result_id", logExtra.get("search_result_id"));
        jSONObject.put("token_type", logExtra.get("token_type"));
        c1337660knx.LJI = MapsKt__MapsKt.hashMapOf(TuplesKt.to("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
        this.o = c1337660knx;
        IMusicListPlayerController.DefaultImpls.attach$default(musicListPlayerController, c1337660knx, null, 2, null);
        musicListPlayerController.LJIJJ(this);
        musicListPlayerController.LJJIIZI(this);
        musicListPlayerController.LJIL(PlayMode.SINGLE_LOOP, false);
        musicListPlayerController.LJIIJ();
        musicListPlayerController.LJJII(true);
    }

    @Override // X.InterfaceC2195491ApU
    public final void onPlaybackState(PlaybackStatus status) {
        MDMusic music;
        MDMusic music2;
        MDMusic music3;
        MDMusic music4;
        Intrinsics.checkNotNullParameter(status, "status");
        int i = C2199221AvV.LIZ[status.ordinal()];
        Long lValueOf = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        Pair[] pairArr = new Pair[1];
                        MDMediaStruct mDMediaStruct = this.n;
                        if (mDMediaStruct != null && (music4 = mDMediaStruct.getMusic()) != null) {
                            lValueOf = Long.valueOf(music4.getId());
                        }
                        pairArr[0] = TuplesKt.to("music_id", String.valueOf(lValueOf));
                        LIZJ("ended", MapsKt__MapsKt.hashMapOf(pairArr));
                        return;
                    }
                    return;
                }
                Pair[] pairArr2 = new Pair[2];
                MDMediaStruct mDMediaStruct2 = this.n;
                if (mDMediaStruct2 != null && (music3 = mDMediaStruct2.getMusic()) != null) {
                    lValueOf = Long.valueOf(music3.getId());
                }
                pairArr2[0] = TuplesKt.to("music_id", String.valueOf(lValueOf));
                pairArr2[1] = TuplesKt.to("playbacktime", Float.valueOf(getMusicListPlayerController().getCurrentPlaybackTime() / 1000));
                LIZJ("pause", MapsKt__MapsKt.hashMapOf(pairArr2));
                return;
            }
            Pair[] pairArr3 = new Pair[1];
            MDMediaStruct mDMediaStruct3 = this.n;
            if (mDMediaStruct3 != null && (music2 = mDMediaStruct3.getMusic()) != null) {
                lValueOf = Long.valueOf(music2.getId());
            }
            pairArr3[0] = TuplesKt.to("music_id", String.valueOf(lValueOf));
            LIZJ("play", MapsKt__MapsKt.hashMapOf(pairArr3));
            return;
        }
        Pair[] pairArr4 = new Pair[1];
        MDMediaStruct mDMediaStruct4 = this.n;
        if (mDMediaStruct4 != null && (music = mDMediaStruct4.getMusic()) != null) {
            lValueOf = Long.valueOf(music.getId());
        }
        pairArr4[0] = TuplesKt.to("music_id", String.valueOf(lValueOf));
        LIZJ("loading", MapsKt__MapsKt.hashMapOf(pairArr4));
    }

    public final void LIZJ(String str, Map<String, ? extends Object> map) {
        Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2 = this.a;
        if (function2 != null) {
            function2.invoke(str, map);
        }
    }

    @Override // X.InterfaceC2195491ApU
    public final void onPlaybackTimeChanged(long j, long j2) {
        Long lValueOf;
        MDMusic music;
        Pair[] pairArr = new Pair[2];
        MDMediaStruct mDMediaStruct = this.n;
        if (mDMediaStruct != null && (music = mDMediaStruct.getMusic()) != null) {
            lValueOf = Long.valueOf(music.getId());
        } else {
            lValueOf = null;
        }
        pairArr[0] = TuplesKt.to("music_id", String.valueOf(lValueOf));
        pairArr[1] = TuplesKt.to("playbacktime", Float.valueOf(j / 1000));
        LIZJ("playbacktimechanged", MapsKt__MapsKt.hashMapOf(pairArr));
    }
}
