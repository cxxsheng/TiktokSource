package com.ss.android.ugc.aweme.listen.v2.view;

import X.AbstractC20174513q0;
import X.AbstractC20195513tO;
import X.BinderC20194313tC;
import X.C0HJV;
import X.C0YTW;
import X.C1311004xt;
import X.C1355400lGZ;
import X.C1400400mR9;
import X.C1501905na;
import X.C1678810tgC;
import X.C1994307ko;
import X.C20133113jK;
import X.C20133413jN;
import X.C20133513jO;
import X.C20139313kK;
import X.C20139813kP;
import X.C20140313kU;
import X.C20140413kV;
import X.C20140613kX;
import X.C20140713kY;
import X.C20140813kZ;
import X.C20174613q1;
import X.C20174713q2;
import X.C20174813q3;
import X.C20193813t7;
import X.C20194513tE;
import X.C20206713vC;
import X.C20210613vp;
import X.C21620319cc;
import X.C23674099h;
import X.C562730LvQ;
import X.C616760O0x;
import X.C616780O0z;
import X.C783850UiC;
import X.C853520XTn;
import X.C997103oM;
import X.InterfaceC1684230tow;
import X.InterfaceC20194413tD;
import Y.ACListenerS27S0300000_26;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS177S0100000_40;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.scene.Scene;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeABKt;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeFeedAudioOpt;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeLargeFontExperiment;
import com.ss.android.ugc.aweme.listen.service.ListenAwemeAudioService;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import com.ss.android.ugc.aweme.listen.v2.adpter.ListenAwemePageAdapter;
import com.ss.android.ugc.aweme.listen.v2.components.base.ListenComponentRoot;
import com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeFavoriteFlow;
import com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeFavoriteUnFinishFlow;
import com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeRecommendFlow;
import com.ss.android.ugc.aweme.listen.v2.experiment.LAPlayDataRecreate;
import com.ss.android.ugc.aweme.listen.v2.experiment.ListenUseDPlayerExperiments;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.settings.ListenStatusViewAnimLeakFix;
import com.ss.android.ugc.aweme.listen.v2.util.ListenAwemeAlarm;
import com.ss.android.ugc.aweme.listen.v2.util.ListenAwemePlayerMonitor;
import com.ss.android.ugc.aweme.listen.v2.util.PlayMethod;
import com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeFragment;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.listen.v2.widget.ListenAwemeRefreshLayout;
import com.ss.android.ugc.aweme.listen.views.ListenAwemeAppGroundHelper;
import com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class ListenAwemeFragment extends Fragment implements ViewModelProvider.Factory, SceneInterface {
    public final C20140613kX A;
    public ListenAwemePageAdapter B;
    public final ListenAwemeFragment C;
    public Map<Integer, View> c;
    public ListenComponentRoot d;
    public C20206713vC e;
    public ListenAwemeRefreshLayout f;
    public ViewPager2 g;
    public DmtStatusView h;
    public int j;
    public VideoSurfaceHolderImpl k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10993m;
    public CachePlayState n;
    public int o;
    public long p;
    public ActivityStack.OnAppBackGroundListener q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10994t;
    public final Lazy u;
    public ViewModelStore v;
    public final Lazy w;
    public ListenAwemeAppGroundHelper x;
    public final AObjectS177S0100000_40 y;
    public C20133113jK z;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/listen/v2/view/ListenAwemeFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ListenAwemeFragment";
    }

    @Override // androidx.fragment.app.Fragment, androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return this.C;
    }

    @Override // androidx.fragment.app.Fragment, androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        ViewModelStore viewModelStore = this.v;
        if (viewModelStore == null) {
            ViewModelStore viewModelStore2 = new ViewModelStore();
            this.v = viewModelStore2;
            return viewModelStore2;
        }
        return viewModelStore;
    }

    public final C20140413kV wV() {
        return (C20140413kV) this.w.getValue();
    }

    public final ListenAwemeNewPlayer xV() {
        return (ListenAwemeNewPlayer) this.u.getValue();
    }

    public final ListenAwemeFragmentVM zV() {
        return (ListenAwemeFragmentVM) this.s.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        ListenAwemeAlarm listenAwemeAlarm = ListenAwemeAlarm.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = ListenAwemeAlarm.LIZLLL;
        if (jCurrentTimeMillis < j) {
            ListenAwemeAlarm.LJII(j - jCurrentTimeMillis);
        }
        ListenComponentRoot listenComponentRoot = this.d;
        if (listenComponentRoot != null) {
            listenComponentRoot.onStart();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        ListenAwemeAlarm listenAwemeAlarm = ListenAwemeAlarm.LIZ;
        ListenAwemeAlarm.LJIIIZ(true);
        ListenComponentRoot listenComponentRoot = this.d;
        if (listenComponentRoot != null) {
            listenComponentRoot.onStop();
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.13kX] */
    public ListenAwemeFragment() {
        super(R.layout.__res_0x7f0d21bd);
        this.c = new LinkedHashMap();
        this.l = "slide";
        this.p = -1L;
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 181));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 359));
        this.f10994t = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 443));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 180));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 179));
        this.y = new AObjectS177S0100000_40(this, 65);
        this.A = new ViewPager2.OnPageChangeCallback() { // from class: X.13kX
            public int a;

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i) {
                ViewPager2 viewPager2;
                int i2;
                PlayMethod playMethod;
                C20140813kZ c20140813kZ = (C20140813kZ) CollectionsKt___CollectionsKt.getOrNull(this.b.zV().c.nl1(), i);
                if (c20140813kZ != null) {
                    ListenAwemeFragment listenAwemeFragment = this.b;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (C20133413jN.LIZIZ == -1 || jCurrentTimeMillis == -1) {
                        C20133413jN.LIZIZ = jCurrentTimeMillis;
                    }
                    int i3 = this.a;
                    if (i3 < i) {
                        playMethod = PlayMethod.SLIDE_DOWN;
                    } else if (i3 > i) {
                        playMethod = PlayMethod.SLIDE_UP;
                    } else {
                        playMethod = PlayMethod.SLIDE;
                    }
                    listenAwemeFragment.xV().LJJIFFI(new C20139313kK(c20140813kZ, playMethod, false));
                }
                this.a = i;
                ListenAwemeFragment listenAwemeFragment2 = this.b;
                listenAwemeFragment2.o = i;
                ListenAwemePageAdapter listenAwemePageAdapter = listenAwemeFragment2.B;
                if (listenAwemePageAdapter != null && (viewPager2 = listenAwemeFragment2.g) != null) {
                    int currentItem = viewPager2.getCurrentItem();
                    AbstractC20195513tO abstractC20195513tO = listenAwemeFragment2.zV().c;
                    String str = "";
                    if (currentItem > listenAwemePageAdapter.getItemCount() - 3 && abstractC20195513tO.w.LIZ()) {
                        Pair[] pairArr = new Pair[4];
                        pairArr[0] = TuplesKt.to("enter_from", "listen_video");
                        pairArr[1] = TuplesKt.to("listen_biz_type", "listen_feed");
                        pairArr[2] = TuplesKt.to("is_preload", ProfileManager.VERSION);
                        String str2 = listenAwemeFragment2.zV().a.s;
                        if (str2 == null) {
                            str2 = "";
                        }
                        i2 = 3;
                        pairArr[3] = TuplesKt.to("previous_page", str2);
                        abstractC20195513tO.rl1(MapsKt__MapsKt.hashMapOf(pairArr));
                    } else {
                        i2 = 3;
                    }
                    if (currentItem < i2 && abstractC20195513tO.w.LIZIZ() && !Intrinsics.areEqual(BaseDataFlowViewModel.this.s.getValue(), Boolean.TRUE)) {
                        Pair[] pairArr2 = new Pair[4];
                        pairArr2[0] = TuplesKt.to("enter_from", "listen_video");
                        pairArr2[1] = TuplesKt.to("listen_biz_type", "listen_feed");
                        pairArr2[2] = TuplesKt.to("is_preload", ProfileManager.VERSION);
                        String str3 = listenAwemeFragment2.zV().a.s;
                        if (str3 != null) {
                            str = str3;
                        }
                        pairArr2[3] = TuplesKt.to("previous_page", str);
                        abstractC20195513tO.sl1(MapsKt__MapsKt.hashMapOf(pairArr2));
                    }
                }
            }
        };
        this.C = this;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ListenComponentRoot listenComponentRoot = this.d;
        if (listenComponentRoot != null) {
            listenComponentRoot.onDestroy();
        }
        InterfaceC1684230tow interfaceC1684230tow = null;
        C20133413jN.LIZLLL = null;
        ViewModelStore viewModelStore = this.v;
        if (viewModelStore != null) {
            viewModelStore.clear();
        }
        this.v = null;
        if (((Boolean) ListenUseDPlayerExperiments.LIZ.getValue()).booleanValue()) {
            ListenAwemeNewPlayer listenAwemeNewPlayerXV = xV();
            listenAwemeNewPlayerXV.LJIIIZ.a.clear();
            if (listenAwemeNewPlayerXV.LIZJ) {
                InterfaceC1684230tow interfaceC1684230tow2 = listenAwemeNewPlayerXV.LJI;
                if (interfaceC1684230tow2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                } else {
                    interfaceC1684230tow = interfaceC1684230tow2;
                }
                interfaceC1684230tow.release();
            }
        }
        ActivityStack.removeAppBackGroundListener(this.q);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        ListenComponentRoot listenComponentRoot = this.d;
        if (listenComponentRoot != null) {
            listenComponentRoot.onPause();
        }
        if (((Boolean) ListenAwemeFeedAudioOpt.LIZ.getValue()).booleanValue()) {
            if (Intrinsics.areEqual(zV().p.getValue(), Boolean.TRUE)) {
                wV().c = false;
            }
        } else {
            if (!Intrinsics.areEqual(zV().p.getValue(), Boolean.TRUE)) {
                return;
            }
            wV().c = false;
            xV().LJIIL();
            C783850UiC c783850UiC = ListenAwemePlayerMonitor.LIZ;
            ListenAwemePlayerMonitor.LIZ(xV());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        ListenComponentRoot listenComponentRoot = this.d;
        if (listenComponentRoot != null) {
            listenComponentRoot.onResume();
        }
        if (Intrinsics.areEqual(zV().p.getValue(), Boolean.TRUE)) {
            wV().c = true;
            zV().p.setValue(Boolean.FALSE);
            if (!xV().LJII()) {
                ListenAwemeNewPlayer listenAwemeNewPlayerXV = xV();
                if (listenAwemeNewPlayerXV.LIZJ) {
                    InterfaceC1684230tow interfaceC1684230tow = listenAwemeNewPlayerXV.LJI;
                    if (interfaceC1684230tow == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                        interfaceC1684230tow = null;
                    }
                    interfaceC1684230tow.getPlayer().LLIIZ(listenAwemeNewPlayerXV.LJIIIZ);
                } else {
                    listenAwemeNewPlayerXV.LJFF.setOnUIPlayListener(listenAwemeNewPlayerXV.LJIIIZ);
                }
                C20140813kZ c20140813kZ = listenAwemeNewPlayerXV.LJIILJJIL;
                if (c20140813kZ != null) {
                    listenAwemeNewPlayerXV.LJJIFFI(new C20139313kK(c20140813kZ, PlayMethod.RESTORE, true));
                }
            }
            C783850UiC c783850UiC = ListenAwemePlayerMonitor.LIZ;
            ListenAwemePlayerMonitor.LIZIZ(xV());
            C20206713vC c20206713vC = this.e;
            if (c20206713vC != null) {
                c20206713vC.LIZIZ();
            }
        }
    }

    public final void BV() {
        AudioManager.AudioPlaybackCallback audioPlaybackCallback;
        AudioManager audioManager;
        NextLiveData<Boolean> nextLiveData;
        C20210613vp.LIZ(null, "ListenAwemeFragment, releaseResource");
        C783850UiC c783850UiC = ListenAwemePlayerMonitor.LIZ;
        ListenAwemePlayerMonitor.LIZ(xV());
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.k;
        if (videoSurfaceHolderImpl != null) {
            videoSurfaceHolderImpl.release();
        }
        C20206713vC c20206713vC = this.e;
        if (c20206713vC != null) {
            try {
                ALog.v("ListenAwemeServiceC", "unbinding service");
                BinderC20194313tC binderC20194313tC = c20206713vC.LIZLLL;
                if (binderC20194313tC != null) {
                    binderC20194313tC.a.LIZIZ();
                }
                c20206713vC.LIZ.unbindService(c20206713vC.LJFF);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lis1.se.lis8", "unbser", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("ListenAwemeServiceC", "error unbinding service", th);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ListenAwemeServiceC: error unbinding service = ");
                sb.append(th);
                C20210613vp.LIZ(null, StringBuilderCache.release(sb));
            }
        }
        C20133113jK c20133113jK = this.z;
        if (c20133113jK != null) {
            c20133113jK.d.clear();
            c20133113jK.h.clear();
            c20133113jK.e.clear();
            c20133113jK.f.clear();
            c20133113jK.c.LJIIJ(c20133113jK);
        }
        xV().LJIIJ((C20133513jO) this.r.getValue());
        ListenAwemeAppGroundHelper listenAwemeAppGroundHelper = this.x;
        if (listenAwemeAppGroundHelper != null) {
            Disposable disposable = listenAwemeAppGroundHelper.LJ;
            if (disposable != null) {
                disposable.dispose();
            }
            listenAwemeAppGroundHelper.LJ = null;
            Disposable disposable2 = listenAwemeAppGroundHelper.LJFF;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            listenAwemeAppGroundHelper.LJFF = null;
        }
        ListenAwemeAppGroundHelper listenAwemeAppGroundHelper2 = this.x;
        if (listenAwemeAppGroundHelper2 != null && (nextLiveData = listenAwemeAppGroundHelper2.LJI) != null) {
            nextLiveData.removeObserver(this.y);
        }
        wV().c = false;
        C20140413kV c20140413kVWV = wV();
        ListenAwemeNewPlayer listenAwemeNewPlayer = c20140413kVWV.d;
        if (listenAwemeNewPlayer != null) {
            listenAwemeNewPlayer.LJIIJ(c20140413kVWV);
        }
        c20140413kVWV.c = false;
        try {
            ALog.i("AudioManagerHelper", "abandon audio focus");
            AudioManager audioManager2 = c20140413kVWV.b;
            if (audioManager2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(audioManager2, c20140413kVWV);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.vie3.aud49", "abaaufoc", "java/lang/Exception", ProfileManager.VERSION);
            ALog.w("AudioManagerHelper", "abandon audio focus failed", e);
        }
        c20140413kVWV.b = null;
        c20140413kVWV.d = null;
        if (Build.VERSION.SDK_INT >= 26) {
            Object value = c20140413kVWV.g.getValue();
            if ((value instanceof AudioManager.AudioPlaybackCallback) && (audioPlaybackCallback = (AudioManager.AudioPlaybackCallback) value) != null && (audioManager = c20140413kVWV.b) != null) {
                audioManager.unregisterAudioPlaybackCallback(audioPlaybackCallback);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        FragmentActivity activity;
        super.onDestroyView();
        if (!this.f10993m && (activity = getActivity()) != null && activity.isDestroyed()) {
            uV();
        }
        String str = zV().a.f10979m;
        if (str == null || str.length() == 0) {
            zV().getClass();
            ListenAwemeFragmentVM vm = zV();
            String exitMethod = this.l;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - zV().w;
            Intrinsics.checkNotNullParameter(vm, "vm");
            Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
            EventMapBuilder eventMapBuilderLJIIIZ = C20139813kP.LJIIIZ(vm, null);
            eventMapBuilderLJIIIZ.appendParam("exit_method", exitMethod);
            eventMapBuilderLJIIIZ.appendParam("duration", jElapsedRealtime);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_listen_video", eventMapBuilderLJIIIZ.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "exitListenVideoEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;Ljava/lang/String;J)V", ProfileManager.VERSION);
        }
        ListenAwemeNewPlayer listenAwemeNewPlayerXV = xV();
        int i = ObjectExtKt.toInt(AppMonitor.INSTANCE.isAppBackground());
        zV().getClass();
        listenAwemeNewPlayerXV.LIZLLL(i, "kill");
        BV();
        ListenComponentRoot listenComponentRoot = this.d;
        if (listenComponentRoot != null) {
            listenComponentRoot.LIZLLL();
        }
        ((LinkedHashMap) this.c).clear();
    }

    public final void uV() {
        Aweme aweme;
        this.f10993m = true;
        xV().LJIIIZ("activityFinish");
        BV();
        Aweme aweme2 = null;
        if (LAPlayDataRecreate.LIZ()) {
            try {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    if (Intrinsics.areEqual(((C23674099h) new ViewModelProvider(activity).get(C23674099h.class)).a.getValue(), Boolean.TRUE)) {
                        C20194513tE.LIZ.pollFirst();
                        FragmentActivity activity2 = getActivity();
                        C20140813kZ c20140813kZYk1 = zV().Yk1();
                        if (c20140813kZYk1 != null) {
                            aweme2 = c20140813kZYk1.getAweme();
                        }
                        C20193813t7.LIZIZ(activity2, aweme2, zV().a, new C1678810tgC(xV().LJIIJJI));
                        return;
                    }
                    if (zV().c instanceof ListenAwemeRecommendFlow) {
                        LinkedBlockingDeque<Object> linkedBlockingDeque = C20194513tE.LIZ;
                        linkedBlockingDeque.pollFirst();
                        C20140813kZ c20140813kZYk12 = zV().Yk1();
                        if (c20140813kZYk12 != null && (aweme = c20140813kZYk12.getAweme()) != null) {
                            linkedBlockingDeque.addFirst(aweme);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lis1.v2.v.lis5", "acfin1", "java/lang/Throwable", ProfileManager.VERSION);
                return;
            }
        }
        FragmentActivity activity3 = getActivity();
        C20140813kZ c20140813kZYk13 = zV().Yk1();
        if (c20140813kZYk13 != null) {
            aweme2 = c20140813kZYk13.getAweme();
        }
        C20193813t7.LIZIZ(activity3, aweme2, zV().a, new C1678810tgC(xV().LJIIJJI));
    }

    public final void vV() {
        if (!isAdded()) {
            return;
        }
        final AbstractC20195513tO abstractC20195513tO = zV().c;
        if (!((ArrayList) abstractC20195513tO.nl1()).isEmpty()) {
            return;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (!NetworkUtils.isNetworkAvailable(contextRequireContext)) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            DuxToastV2.makeShowSystemToast$default(duxToastV2, contextRequireContext2, requireContext().getString(R.string.__res_0x7f11b48d), null, null, 0, true, null, false, 220, null);
        }
        if (abstractC20195513tO.w.LIZIZ() || abstractC20195513tO.w.LIZ()) {
            int i = this.j;
            this.j = i + 1;
            if (i <= 5) {
                View view = getView();
                if (view != null) {
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.13t9
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (!this.a.isAdded()) {
                                return;
                            }
                            AbstractC20195513tO abstractC20195513tO2 = abstractC20195513tO;
                            if (abstractC20195513tO2.a.LIZ) {
                                abstractC20195513tO2.qU(null);
                            } else if (abstractC20195513tO2.w.LIZ()) {
                                abstractC20195513tO.rl1(null);
                            } else {
                                if (!abstractC20195513tO.w.LIZIZ()) {
                                    return;
                                }
                                abstractC20195513tO.sl1(null);
                            }
                        }
                    });
                    return;
                }
                return;
            }
        }
        ListenAwemeRefreshLayout listenAwemeRefreshLayout = this.f;
        if (listenAwemeRefreshLayout != null) {
            listenAwemeRefreshLayout.setVisibility(8);
        }
        DmtStatusView dmtStatusView = this.h;
        if (dmtStatusView != null) {
            dmtStatusView.showEmpty();
        }
        String enterFrom = zV().a.a;
        String str = zV().a.b;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String eventType = zV().e;
        String str3 = zV().a.f10979m;
        if (str3 != null) {
            str2 = str3;
        }
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("event_type", eventType);
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("listen_empty_page_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "listenEmptyPageEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x009c, code lost:
    
        r6.e = 1.0f;
     */
    /* JADX WARN: Removed duplicated region for block: B:84:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x016e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM AV() {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeFragment.AV():com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM");
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        CachePlayState cachePlayState;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (LAPlayDataRecreate.LIZ()) {
            Bundle arguments = getArguments();
            Object obj = null;
            if (arguments != null) {
                obj = arguments.get("cache_state");
            }
            if ((obj instanceof CachePlayState) && (cachePlayState = (CachePlayState) obj) != null) {
                this.n = cachePlayState;
            }
        }
        this.d = new ListenComponentRoot(new C20140313kU(this));
        C562730LvQ c562730LvQ = C1994307ko.b;
        FeedParam feedParam = new FeedParam();
        feedParam.setPreviousPage(zV().a.a);
        feedParam.setPreviousMethod(zV().a.b);
        c562730LvQ.getClass();
        C562730LvQ.LIZIZ(context, feedParam);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        ViewPager2 viewPager2;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        zV().g.postValue(Boolean.TRUE);
        boolean z = DuxConfig.LIZ;
        if (DuxConfig.LIZ && (viewPager2 = this.g) != null) {
            DmtStatusView dmtStatusView = this.h;
            if (dmtStatusView != null) {
                dmtStatusView.setVisibility(8);
            }
            viewPager2.setAdapter(viewPager2.getAdapter());
            viewPager2.setCurrentItem(this.o, false);
            DmtStatusView dmtStatusView2 = this.h;
            if (dmtStatusView2 != null) {
                TimonTransmit.android_view_View_postDelayed(dmtStatusView2, new Runnable() { // from class: X.0cxg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DmtStatusView dmtStatusView3 = this.a.h;
                        if (dmtStatusView3 != null) {
                            dmtStatusView3.setVisibility(0);
                        }
                    }
                }, 500L);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        C20140813kZ c20140813kZYk1;
        Aweme aweme;
        String aid;
        Bundle arguments;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        if (LAPlayDataRecreate.LIZ() && (c20140813kZYk1 = zV().Yk1()) != null && (aweme = c20140813kZYk1.getAweme()) != null && (aid = aweme.getAid()) != null && (arguments = getArguments()) != null) {
            arguments.putSerializable("cache_state", new CachePlayState(aid, xV().LIZJ(), xV().LJIIJJI));
        }
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        try {
            if (Intrinsics.areEqual(modelClass, ListenAwemeFragmentVM.class)) {
                ListenAwemeFragmentVM listenAwemeFragmentVMAV = AV();
                Intrinsics.checkNotNull(listenAwemeFragmentVMAV, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeFragment.create");
                return listenAwemeFragmentVMAV;
            }
            if (Intrinsics.areEqual(modelClass, C1355400lGZ.class)) {
                final EntranceParam entranceParamLIZ = C20140713kY.LIZ(getArguments());
                final ListenAwemeNewPlayer listenAwemeNewPlayerXV = xV();
                T t2 = (T) new ViewModel(entranceParamLIZ, listenAwemeNewPlayerXV) { // from class: X.0lGZ
                    {
                        Intrinsics.checkNotNullParameter(entranceParamLIZ, "entranceParam");
                        Intrinsics.checkNotNullParameter(listenAwemeNewPlayerXV, "player");
                    }
                };
                Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeFragment.create");
                return t2;
            }
            if (Intrinsics.areEqual(modelClass, C20174613q1.class)) {
                final EntranceParam entranceParamLIZ2 = C20140713kY.LIZ(getArguments());
                final ListenAwemeNewPlayer listenAwemeNewPlayerXV2 = xV();
                AbstractC20174513q0 abstractC20174513q0 = new AbstractC20174513q0(entranceParamLIZ2, listenAwemeNewPlayerXV2) { // from class: X.13q1
                    public final ListenAwemeFavoriteUnFinishFlow c;

                    @Override // X.AbstractC20174513q0
                    public final AbstractC20195513tO Yk1() {
                        return this.c;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(entranceParamLIZ2, listenAwemeNewPlayerXV2);
                        Intrinsics.checkNotNullParameter(entranceParamLIZ2, "entranceParam");
                        Intrinsics.checkNotNullParameter(listenAwemeNewPlayerXV2, "player");
                        this.c = new ListenAwemeFavoriteUnFinishFlow();
                    }
                };
                Intrinsics.checkNotNull(abstractC20174513q0, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeFragment.create");
                return abstractC20174513q0;
            }
            if (Intrinsics.areEqual(modelClass, C20174713q2.class)) {
                final EntranceParam entranceParamLIZ3 = C20140713kY.LIZ(getArguments());
                final ListenAwemeNewPlayer listenAwemeNewPlayerXV3 = xV();
                AbstractC20174513q0 abstractC20174513q02 = new AbstractC20174513q0(entranceParamLIZ3, listenAwemeNewPlayerXV3) { // from class: X.13q2
                    public final ListenAwemeFavoriteFlow c;

                    @Override // X.AbstractC20174513q0
                    public final AbstractC20195513tO Yk1() {
                        return this.c;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(entranceParamLIZ3, listenAwemeNewPlayerXV3);
                        Intrinsics.checkNotNullParameter(entranceParamLIZ3, "entranceParam");
                        Intrinsics.checkNotNullParameter(listenAwemeNewPlayerXV3, "player");
                        this.c = new ListenAwemeFavoriteFlow(true);
                    }
                };
                Intrinsics.checkNotNull(abstractC20174513q02, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeFragment.create");
                return abstractC20174513q02;
            }
            if (Intrinsics.areEqual(modelClass, C20174813q3.class)) {
                C20174813q3 c20174813q3 = new C20174813q3(C20140713kY.LIZ(getArguments()), xV());
                Intrinsics.checkNotNull(c20174813q3, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeFragment.create");
                return c20174813q3;
            }
            if (Intrinsics.areEqual(modelClass, C1400400mR9.class)) {
                return new C1400400mR9(xV());
            }
            T tNewInstance = modelClass.newInstance();
            Intrinsics.checkNotNull(tNewInstance);
            return tNewInstance;
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.v.lis5", "c", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            throw new RuntimeException("Cannot create an instance of " + modelClass, e);
        } catch (InstantiationException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lis1.v2.v.lis5", "c", "java/lang/InstantiationException", ProfileManager.VERSION);
            throw new RuntimeException("Cannot create an instance of " + modelClass, e2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        AudioManager audioManager;
        JSONObject jSONObject;
        String searchParams;
        NextLiveData<Boolean> nextLiveData;
        String str = ProfileManager.VERSION;
        super.onCreate(bundle);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        new C0HJV(fragmentActivityRequireActivity, new ALambdaS924S0100000_40(this, 168));
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        C20206713vC c20206713vC = new C20206713vC(fragmentActivityRequireActivity2, xV());
        this.e = c20206713vC;
        try {
            ALog.v("ListenAwemeServiceC", "binding service");
            Intent intent = new Intent(c20206713vC.LIZ, (Class<?>) ListenAwemeAudioService.class);
            if (Build.VERSION.SDK_INT >= 34) {
                C20206713vC.LIZ(c20206713vC.LIZ, intent, c20206713vC.LJFF, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID);
            } else {
                C20206713vC.LIZ(c20206713vC.LIZ, intent, c20206713vC.LJFF, 1);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lis1.se.lis8", "biser", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("ListenAwemeServiceC", "error binding service", th);
        }
        ListenAwemeAppGroundHelper listenAwemeAppGroundHelper = new ListenAwemeAppGroundHelper(getActivity(), c20206713vC, xV(), this);
        this.x = listenAwemeAppGroundHelper;
        listenAwemeAppGroundHelper.LIZIZ();
        ListenAwemeAppGroundHelper listenAwemeAppGroundHelper2 = this.x;
        if (listenAwemeAppGroundHelper2 != null && (nextLiveData = listenAwemeAppGroundHelper2.LJI) != null) {
            nextLiveData.observeForever(this.y, false);
        }
        C783850UiC c783850UiC = ListenAwemePlayerMonitor.LIZ;
        ListenAwemePlayerMonitor.LIZIZ(xV());
        final C20140413kV c20140413kVWV = wV();
        ListenAwemeNewPlayer player = xV();
        c20140413kVWV.getClass();
        Intrinsics.checkNotNullParameter(player, "player");
        c20140413kVWV.d = player;
        Object systemService = c20140413kVWV.a.getApplicationContext().getSystemService("audio");
        if (systemService instanceof AudioManager) {
            audioManager = (AudioManager) systemService;
        } else {
            audioManager = null;
        }
        c20140413kVWV.b = audioManager;
        if (audioManager == null) {
            ALog.e("AudioManagerHelper", "获取audio manager失败");
        }
        player.LIZ(c20140413kVWV);
        MuteModeService.LIZIZ.addMuteStatusChangeListener(new IMuteModeChangeListener() { // from class: X.13tB
            @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
            public final void onMuteModeHearVoiceStatusChanged(boolean z) {
                IMuteModeChangeListener.DefaultImpls.onMuteModeHearVoiceStatusChanged(this, z);
            }

            @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
            public final void onMuteModeStatusChanged(int i) {
                if (i == 0) {
                    c20140413kVWV.e = true;
                    MuteModeService.LIZIZ.removeMuteStatusChangeListener(this);
                }
            }
        });
        wV().c = true;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.z = new C20133113jK(contextRequireContext, zV().a.a, xV());
        xV().LIZ((C20133513jO) this.r.getValue());
        vV();
        FragmentActivity activity = getActivity();
        ArrayList arrayList = new ArrayList(C20193813t7.LIZ);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC20194413tD) it.next()).LJ();
        }
        C20193813t7.LIZIZ.put(activity, arrayList);
        ((ArrayList) C20193813t7.LIZ).clear();
        String str2 = zV().a.f10979m;
        if ((str2 == null || str2.length() == 0) && zV().b == null) {
            ListenAwemeFragmentVM vm = zV();
            C1400400mR9 playerVM = (C1400400mR9) this.f10994t.getValue();
            Intrinsics.checkNotNullParameter(vm, "vm");
            Intrinsics.checkNotNullParameter(playerVM, "playerVM");
            long jUptimeMillis = SystemClock.uptimeMillis() - C997103oM.LIZ.LJJIFFI;
            FeedParam feedParam = vm.d;
            if (feedParam == null || (searchParams = feedParam.getSearchParams()) == null || (jSONObject = StringExt_androidKt.toJSONObjectOrNull(searchParams)) == null) {
                jSONObject = new JSONObject();
            }
            String strOptString = jSONObject.optString("search_id");
            String str3 = "";
            if (strOptString == null) {
                strOptString = "";
            }
            String strOptString2 = jSONObject.optString("search_result_id");
            if (strOptString2 != null) {
                str3 = strOptString2;
            }
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            C20139813kP.LJIIIIZZ(eventMapBuilder, vm);
            eventMapBuilder.appendParam("app_launch_duration", jUptimeMillis);
            eventMapBuilder.appendParam("search_id", strOptString);
            eventMapBuilder.appendParam("search_result_id", str3);
            if (!playerVM.g) {
                str = "0";
            }
            eventMapBuilder.appendParam("is_audio_style", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_listen_video_page", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "enterListenVideoPageEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentPlayerVM;)V", ProfileManager.VERSION);
        }
        zV().Zk1(this);
        if (this.q == null) {
            ActivityStack.OnAppBackGroundListener onAppBackGroundListener = new ActivityStack.OnAppBackGroundListener() { // from class: X.13kQ
                @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
                public final void onAppBackground() {
                    this.a.xV().LIZLLL(0, "background");
                    ListenAwemeFragmentVM vm2 = this.a.zV();
                    int i = ObjectExtKt.toInt(this.a.xV().LJII());
                    Intrinsics.checkNotNullParameter(vm2, "vm");
                    EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
                    C20139813kP.LJIIJ(eventMapBuilder2, vm2);
                    eventMapBuilder2.appendParam("author_id", vm2.a.h);
                    eventMapBuilder2.appendParam("is_playing", i);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("listen_video_switch_to_background", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "listenVideoSwitchToBackgroundEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;I)V", ProfileManager.VERSION);
                }

                @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
                public final void onAppForeground() {
                    this.a.xV().LIZLLL(1, "foreground");
                    ListenAwemeFragmentVM vm2 = this.a.zV();
                    int i = ObjectExtKt.toInt(this.a.xV().LJII());
                    Intrinsics.checkNotNullParameter(vm2, "vm");
                    EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
                    C20139813kP.LJIIJ(eventMapBuilder2, vm2);
                    eventMapBuilder2.appendParam("author_id", vm2.a.h);
                    eventMapBuilder2.appendParam("is_playing", i);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("listen_video_switch_to_foreground", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "listenVideoSwitchToForegroundEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;I)V", ProfileManager.VERSION);
                }
            };
            this.q = onAppBackGroundListener;
            ActivityStack.addAppBackGroundListener(onAppBackGroundListener);
        }
        ListenComponentRoot listenComponentRoot = this.d;
        if (listenComponentRoot != null) {
            listenComponentRoot.LIZJ(bundle);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        DmtStatusView.Builder builderCreateDefaultBuilder;
        String string;
        ImageView imageView;
        int i;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ListenAwemeFragmentVM vm = zV();
        Intrinsics.checkNotNullParameter(vm, "vm");
        C20133413jN.LIZLLL = vm;
        C20133413jN.LIZ = -1L;
        C20133413jN.LIZIZ = -1L;
        C20133413jN.LIZ(-1L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (C20133413jN.LIZ == -1 || jCurrentTimeMillis == -1) {
            C20133413jN.LIZ = jCurrentTimeMillis;
        }
        boolean z = false;
        this.f10993m = false;
        this.k = VideoSurfaceHolderImpl.LJIIJ((ViewGroup) _$_findCachedViewById(R.id.n5r), false);
        final AbstractC20195513tO abstractC20195513tO = zV().c;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.n5x);
        String string2 = null;
        if (view_$_findCachedViewById != null) {
            C853520XTn.LIZ(view_$_findCachedViewById);
            if (ListenAwemeABKt.LIZ()) {
                View view2 = getView();
                if (view2 != null) {
                    float f = ListenAwemeCommonExtKt.LIZ;
                    if (ListenAwemeLargeFontExperiment.LIZ()) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.n5u);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.n5w);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams()) != null) {
                                i = layoutParams.width;
                            } else {
                                i = 0;
                            }
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationX(i / 2.0f);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.n5v);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        ListenAwemeCommonExtKt.LJI((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, null, null);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.n5w);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                            ListenAwemeCommonExtKt.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, null, null, null);
                        }
                    }
                }
                String str = zV().a.j;
                if (str != null && str.length() > 0) {
                    View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.n5u);
                    if (view_$_findCachedViewById2 != null) {
                        view_$_findCachedViewById2.setVisibility(0);
                    }
                    TextView textView = (TextView) _$_findCachedViewById(R.id.n5v);
                    if (textView != null) {
                        textView.setText(str);
                    }
                }
                if (!zV().a.k && (imageView = (ImageView) _$_findCachedViewById(R.id.n5w)) != null) {
                    imageView.setVisibility(8);
                }
            }
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.n30);
        if (view_$_findCachedViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, new ACListenerS40S0100000_2(this, 3028));
        }
        if (ListenAwemeLargeFontExperiment.LIZ()) {
            FeedFontMode feedFontModeLIZIZ = C21620319cc.LIZIZ.LIZIZ();
            int iLIZIZ = C1501905na.LIZIZ(12);
            if (feedFontModeLIZIZ == FeedFontMode.SCALE_115) {
                iLIZIZ = C1501905na.LIZIZ(10);
            } else if (feedFontModeLIZIZ == FeedFontMode.SCALE_130) {
                iLIZIZ = C1501905na.LIZIZ(9);
            }
            View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.n30);
            if (view_$_findCachedViewById4 != null) {
                view_$_findCachedViewById4.setPadding(iLIZIZ, iLIZIZ, iLIZIZ, iLIZIZ);
            }
        }
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.n5q);
        this.h = dmtStatusView;
        if (((Boolean) ListenStatusViewAnimLeakFix.LIZ.getValue()).booleanValue()) {
            builderCreateDefaultBuilder = new DmtStatusView.Builder(requireContext());
            builderCreateDefaultBuilder.LJIIIZ(new DoubleColorBallAnimationView(dmtStatusView.getContext(), null));
            float f2 = 36;
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 49);
            layoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            builderCreateDefaultBuilder.LJIIJ(layoutParams2);
        } else {
            builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(requireContext());
            Intrinsics.checkNotNull(builderCreateDefaultBuilder);
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DuxTextView duxTextView = new DuxTextView(contextRequireContext, null, 0);
        Resources resources = duxTextView.getResources();
        if (resources != null) {
            string2 = resources.getString(R.string.load_status_click_retry);
        }
        duxTextView.setText(string2);
        DuxTextView.TextSpec textSpec = DuxTextView.TextSpec.H4;
        duxTextView.setTextSpec(textSpec);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(duxTextView.getResources(), R.color.ConstTextInverse));
        duxTextView.setGravity(17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS27S0300000_26(abstractC20195513tO, this, dmtStatusView, 3));
        builderCreateDefaultBuilder.setErrorView(duxTextView);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        DuxTextView duxTextView2 = new DuxTextView(contextRequireContext2, null, 0);
        if (zV().c instanceof ListenAwemeRecommendFlow) {
            string = getResources().getString(R.string.__res_0x7f112b39);
            Intrinsics.checkNotNull(string);
        } else {
            string = getResources().getString(R.string.__res_0x7f1150ee);
            Intrinsics.checkNotNull(string);
        }
        duxTextView2.setText(string);
        duxTextView2.setTextSpec(textSpec);
        duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(duxTextView2.getResources(), R.color.ConstTextInverse));
        duxTextView2.setGravity(17);
        builderCreateDefaultBuilder.setEmptyView(duxTextView2);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        dmtStatusView.showLoading();
        ViewPager2 viewPager2 = (ViewPager2) _$_findCachedViewById(R.id.n50);
        if (viewPager2 != null) {
            this.g = viewPager2;
            FpsMonitorFactory.Companion.create("listen_video").startRecyclerView(C0YTW.LIZJ(viewPager2));
            viewPager2.registerOnPageChangeCallback(this.A);
            ListenComponentRoot listenComponentRoot = this.d;
            if (listenComponentRoot != null) {
                viewPager2.registerOnPageChangeCallback(listenComponentRoot);
            }
            viewPager2.setOffscreenPageLimit(1);
            ListenAwemePageAdapter listenAwemePageAdapter = new ListenAwemePageAdapter(this, viewPager2);
            this.B = listenAwemePageAdapter;
            viewPager2.setAdapter(listenAwemePageAdapter);
        }
        ListenAwemeRefreshLayout listenAwemeRefreshLayout = (ListenAwemeRefreshLayout) _$_findCachedViewById(R.id.n4__res_0x7f0a5e63);
        this.f = listenAwemeRefreshLayout;
        listenAwemeRefreshLayout.setChildViewPager(this.g);
        listenAwemeRefreshLayout.LJJIFFI(new OnLoadMoreListener() { // from class: X.13q7
            @Override // com.scwang.smartrefresh.layout.listener.OnLoadMoreListener
            public final void onLoadMore(RefreshLayout it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.a.p = SystemClock.elapsedRealtime();
                this.a.xV().LJIJJLI(PlayMethod.SLIDE_DOWN);
            }
        });
        listenAwemeRefreshLayout.H0 = new OnRefreshListener(this) { // from class: X.13q6
            public final /* synthetic */ ListenAwemeFragment b;

            {
                this.b = this;
            }

            @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (abstractC20195513tO.w.LIZIZ()) {
                    this.b.xV().LJJ(PlayMethod.SLIDE_UP);
                } else {
                    abstractC20195513tO.qU(null);
                }
            }
        };
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        listenAwemeRefreshLayout.LIZ(new C616780O0z(contextRequireContext3));
        Context contextRequireContext4 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
        listenAwemeRefreshLayout.LJJIII(new C616760O0x(contextRequireContext4), -2);
        if (abstractC20195513tO.a.LIZ || abstractC20195513tO.w.LIZIZ()) {
            z = true;
        }
        listenAwemeRefreshLayout.setEnableRefresh(z);
        listenAwemeRefreshLayout.LIZIZ(abstractC20195513tO.w.LIZ());
        abstractC20195513tO.ol1().observe(this, new C1311004xt(new ALambdaS513S0200000_40(this, abstractC20195513tO, 38)));
        BaseDataFlowViewModel.this.c.observe(this, new C1311004xt(new ALambdaS924S0100000_40(this, 174)));
        BaseDataFlowViewModel.this.i.observe(this, new C1311004xt(new ALambdaS908S0100000_24(this, 551)));
        abstractC20195513tO.w.LIZJ.observe(this, new C1311004xt(new ALambdaS924S0100000_40(this, 175)));
        abstractC20195513tO.w.LIZIZ.observe(this, new C1311004xt(new ALambdaS924S0100000_40(this, 169)));
        abstractC20195513tO.w.LIZLLL.observe(this, new C1311004xt(new ALambdaS924S0100000_40(this, 170)));
        abstractC20195513tO.w.LJFF.observe(this, new C1311004xt(new ALambdaS924S0100000_40(this, 171)));
        zV().f.observeForever(new C1311004xt(new ALambdaS924S0100000_40(this, 172)));
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        ((C23674099h) new ViewModelProvider(fragmentActivityRequireActivity).get(C23674099h.class)).a.observe(this, new C1311004xt(new ALambdaS924S0100000_40(this, 173)));
        ListenComponentRoot listenComponentRoot2 = this.d;
        if (listenComponentRoot2 != null) {
            listenComponentRoot2.LJFF(view, bundle);
        }
    }
}
