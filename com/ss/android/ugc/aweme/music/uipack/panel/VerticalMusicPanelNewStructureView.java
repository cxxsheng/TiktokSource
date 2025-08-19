package com.ss.android.ugc.aweme.music.uipack.panel;

import X.AbstractC2260551DTe;
import X.C0XNL;
import X.C1234190i74;
import X.C1DQS;
import X.C1DSB;
import X.C1DTD;
import X.C1DTN;
import X.C1DU3;
import X.C1DU5;
import X.C1DU6;
import X.C1DU9;
import X.C1DUJ;
import X.C1DUZ;
import X.C2260571DTg;
import X.C2260681DTr;
import X.C2260701DTt;
import X.C2260741DTx;
import X.C720940S9p;
import X.C729370ScW;
import X.InterfaceC2199501Avx;
import X.InterfaceC2259521DPf;
import X.InterfaceC2259871DQo;
import X.InterfaceC2260521DTb;
import X.InterfaceC2260621DTl;
import X.InterfaceC2260691DTs;
import X.InterfaceC2260771DUa;
import X.InterfaceC2260781DUb;
import X.InterfaceC706080Rg3;
import X.InterfaceC720800S9b;
import Y.ATListenerS250S0000000_16;
import Y.AUListenerS208S0200000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.music.dependencies.IMusicInternalService;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.model.RecommendForChooseMusic;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.panel.VerticalMusicPanelNewStructureView;
import com.ss.android.ugc.aweme.music.uipack.panel.list.MusicPanelContentView;
import com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.CollectMusicListView;
import com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.HotMusicListView;
import com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.ImportMediaListView;
import com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.RecentMusicListView;
import com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.RecommendMusicListView;
import com.ss.android.ugc.aweme.music.uipack.panel.local.ImportHelper;
import com.ss.android.ugc.aweme.music.view.MusicPlayingAnimationView;
import com.ss.android.ugc.aweme.mute.api.IVoiceSceneService;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.tools.biz.effect.VolumeAdjustmentOpt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import com.ss.android.ugc.tools.view.widget.ViewPagerBottomSheetBehavior;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS469S0000000_4;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class VerticalMusicPanelNewStructureView implements InterfaceC720800S9b, View.OnClickListener {
    public View A;
    public View B;
    public C1DU9 C;
    public String C1;
    public Function0<Unit> C2;
    public long C3;
    public int D;
    public FrameLayout E;
    public FrameLayout F;
    public AbstractC2260551DTe G;
    public InterfaceC2260621DTl G2;
    public InterfaceC2259871DQo G3;
    public ImportHelper H;
    public List<String> H1;
    public C1DU3 H2;
    public Function0<Unit> H3;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public MusicPanelContentView f11386J;
    public Activity K;
    public LifecycleOwner L;
    public Integer L0;
    public boolean L1;
    public C1DU6 P2;
    public InterfaceC2260771DUa P3;
    public Integer Q;
    public boolean R;
    public MusicBuzModel S;
    public InterfaceC2260691DTs T2;
    public RecommendForChooseMusic U;
    public boolean V0;
    public boolean V1;
    public InterfaceC2260781DUb V2;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f11388X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f11389Y;
    public String Z;
    public final MutableLiveData<Triple<Integer, Integer, Intent>> a;
    public final boolean b;
    public boolean b1;
    public boolean b2;
    public final boolean c;
    public final boolean d;
    public FrameLayout e;
    public ViewGroup f;
    public ViewGroup g;
    public int g1;
    public boolean g2;
    public ImageView h;
    public AppCompatTextView i;
    public ViewGroup j;
    public ImageView k;
    public AppCompatTextView l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f11390m;
    public ImageView n;
    public C1DTN n4;
    public AppCompatTextView o;
    public C1DUZ o3;
    public final boolean o4;
    public AppCompatTextView p;
    public boolean p1;
    public boolean p2;
    public final Lazy p4;
    public AppCompatTextView q;
    public C1DUJ q4;
    public ViewGroup r;
    public final boolean r4;
    public ViewGroup s;
    public View s4;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f11391t;
    public RelativeLayout u;
    public int u1;
    public RelativeLayout v;
    public boolean v2;
    public RelativeLayout w;
    public ViewPagerBottomSheetBehavior<RelativeLayout> x;
    public boolean x1;
    public ViewPagerBottomSheetBehavior<RelativeLayout> y;
    public Function0<? extends Object> y1;
    public ViewPagerBottomSheetBehavior<RelativeLayout> z;
    public boolean M = true;
    public boolean N = true;

    /* renamed from: O, reason: collision with root package name */
    public boolean f11387O = true;
    public boolean P = true;
    public final List<MusicBuzModel> T = new ArrayList();
    public boolean V = true;
    public final Map<String, String> H0 = new LinkedHashMap();
    public boolean P0 = true;
    public boolean v1 = true;
    public MusicEditMobParams P1 = new MusicEditMobParams.Builder().LIZ();
    public boolean T1 = true;
    public boolean u2 = true;
    public boolean x2 = true;
    public Function3<? super String, ? super Boolean, ? super String, Unit> y2 = AFLambdaS469S0000000_4.get$arr$(11);
    public final Lazy V3 = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(331));
    public final Lazy b4 = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(330));
    public final Lazy k4 = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(329));
    public final C2260681DTr l4 = new InterfaceC706080Rg3() { // from class: X.1DTr
        @Override // X.InterfaceC706080Rg3
        public final boolean LIZ(int i) {
            VerticalMusicPanelNewStructureView verticalMusicPanelNewStructureView = this.LIZ;
            if (verticalMusicPanelNewStructureView.R && i == 4) {
                verticalMusicPanelNewStructureView.hide();
                C1DSB.LIZLLL(this.LIZ.P1, "click_back_key");
                return true;
            }
            return false;
        }
    };
    public final Lazy m4 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 135));

    public static int LJJJJL(boolean z) {
        return z ? R.string.__res_0x7f1165bf : R.string.__res_0x7f1165bd;
    }

    @Override // X.InterfaceC720800S9b
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC720800S9b
    public final void LJIILIIL(Pair<MusicBuzModel, MusicBuzModel> musics) {
        Intrinsics.checkNotNullParameter(musics, "musics");
    }

    @Override // X.InterfaceC720800S9b
    public final void LJJJJ() {
    }

    @Override // X.InterfaceC720800S9b
    public final View LJFF() {
        return this.v;
    }

    @Override // X.InterfaceC720800S9b
    public final int LJJIL() {
        return this.D;
    }

    @Override // X.InterfaceC720800S9b
    public final MusicPanelContentView LJJJ() {
        return this.f11386J;
    }

    @Override // X.InterfaceC720800S9b
    public final boolean isShowing() {
        return this.R;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03ec A[PHI: r1
      0x03ec: PHI (r1v89 java.lang.String) = (r1v86 java.lang.String), (r1v91 java.lang.String) binds: [B:169:0x03ea, B:167:0x03e6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0669  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x06a7 A[PHI: r13 r14
      0x06a7: PHI (r13v5 boolean) = (r13v4 boolean), (r13v10 boolean), (r13v10 boolean) binds: [B:287:0x06a3, B:183:0x0411, B:185:0x0417] A[DONT_GENERATE, DONT_INLINE]
      0x06a7: PHI (r14v6 int) = (r14v5 int), (r14v8 int), (r14v8 int) binds: [B:287:0x06a3, B:183:0x0411, B:185:0x0417] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:290:0x06aa A[PHI: r1
      0x06aa: PHI (r1v87 java.lang.String) = (r1v86 java.lang.String), (r1v89 java.lang.String), (r1v89 java.lang.String) binds: [B:169:0x03ea, B:171:0x03f0, B:173:0x03f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.1DUJ] */
    /* JADX WARN: Type inference failed for: r0v99, types: [X.1DSw, X.1DTN] */
    /* JADX WARN: Type inference failed for: r1v70, types: [X.1DTd] */
    @Override // X.InterfaceC720800S9b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void show() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.uipack.panel.VerticalMusicPanelNewStructureView.show():void");
    }

    @Override // X.InterfaceC720800S9b
    public final void LJJIIJ() throws Resources.NotFoundException {
        LJJL(1, true, true);
    }

    @Override // X.InterfaceC720800S9b
    public final void LJJIII() {
        ImportMediaListView importMediaListView;
        ImportHelper importHelper = this.H;
        if (importHelper != null && (importMediaListView = importHelper.LJI) != null) {
            importMediaListView.LJI();
        }
    }

    @Override // X.InterfaceC720800S9b
    public final void LJJIJL() {
        this.S = null;
        MusicPanelContentView musicPanelContentView = this.f11386J;
        if (musicPanelContentView != null) {
            musicPanelContentView.LJIIJJI();
        }
        LJJLIIIIJ(false);
    }

    @Override // X.InterfaceC720800S9b
    public final int LJJJIL() {
        MusicPanelContentView musicPanelContentView = this.f11386J;
        if (musicPanelContentView != null) {
            Intrinsics.checkNotNull(musicPanelContentView);
            return musicPanelContentView.LJIJJLI;
        }
        return 0;
    }

    @Override // X.InterfaceC720800S9b
    public final MusicBuzModel LJJJJI() {
        MusicPanelContentView musicPanelContentView = this.f11386J;
        if (musicPanelContentView != null) {
            return musicPanelContentView.LJJIIJZLJL;
        }
        return null;
    }

    public final boolean LJJJJLI() {
        return ((Boolean) this.b4.getValue()).booleanValue();
    }

    public final boolean LJJJJLL() {
        return ((Boolean) this.V3.getValue()).booleanValue();
    }

    @Override // X.InterfaceC720800S9b
    public final boolean LJJJJIZL() {
        this.S = null;
        MusicPanelContentView musicPanelContentView = this.f11386J;
        if (musicPanelContentView == null || !musicPanelContentView.LJIIIIZZ()) {
            return false;
        }
        LJJLIIIIJ(false);
        return true;
    }

    public final void LJJJLIIL() {
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setAlpha(0.34f);
        }
        AppCompatTextView appCompatTextView = this.i;
        if (appCompatTextView != null) {
            appCompatTextView.setAlpha(0.34f);
        }
    }

    public final void LJJJLL() {
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setAlpha(1.0f);
        }
        AppCompatTextView appCompatTextView = this.i;
        if (appCompatTextView != null) {
            appCompatTextView.setAlpha(1.0f);
        }
    }

    public final void LJJJLZIJ() {
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setSelected(false);
        }
        AppCompatTextView appCompatTextView = this.i;
        if (appCompatTextView != null) {
            appCompatTextView.setText(R.string.__res_0x7f115f9d);
        }
    }

    @Override // X.InterfaceC720800S9b
    public final int getRecommendType() {
        Integer numLIZ = C1234190i74.LIZ.LIZJ().LJIILIIL().LIZ();
        if (numLIZ != null) {
            return numLIZ.intValue();
        }
        return 0;
    }

    public final void LJJJJZ() {
        int i = this.g1;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ImageView imageView = this.h;
                        if (imageView != null) {
                            imageView.setSelected(true);
                        }
                        AppCompatTextView appCompatTextView = this.i;
                        if (appCompatTextView != null) {
                            appCompatTextView.setText(R.string.__res_0x7f115f9e);
                        }
                        LJJJLL();
                        return;
                    }
                    return;
                }
                LJJJLZIJ();
                LJJJLIIL();
                return;
            }
            LJJJLZIJ();
            LJJJLL();
            return;
        }
        LJJJLZIJ();
        LJJJLIIL();
    }

    @Override // X.InterfaceC720800S9b
    public final void hide() {
        C1DTD c1dtd;
        MusicPlayingAnimationView musicPlayingAnimationView;
        C1DU9 c1du9 = this.C;
        if (c1du9 != null) {
            c1du9.LJFF(new C1DU5());
        }
        InterfaceC2259871DQo interfaceC2259871DQo = this.G3;
        if (interfaceC2259871DQo != null) {
            interfaceC2259871DQo.LIZIZ(this.l4);
        }
        MusicPanelContentView musicPanelContentView = this.f11386J;
        if (musicPanelContentView != null) {
            StyleTabLayout styleTabLayout = musicPanelContentView.LJFF;
            if (styleTabLayout != null) {
                styleTabLayout.selectTab(styleTabLayout.getTabAt(((ArrayList) musicPanelContentView.LJIIL).indexOf(Integer.valueOf(musicPanelContentView.LJJIIZ))));
            }
            Iterator it = ((ArrayList) musicPanelContentView.LJIIJJI).iterator();
            while (it.hasNext()) {
                InterfaceC2260521DTb interfaceC2260521DTb = (InterfaceC2260521DTb) it.next();
                RecyclerView rvwMusicContainer = interfaceC2260521DTb.getRvwMusicContainer();
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
                if (rvwMusicContainer != null) {
                    viewHolderFindViewHolderForAdapterPosition = rvwMusicContainer.findViewHolderForAdapterPosition(interfaceC2260521DTb.getCurrentIndex());
                }
                if ((viewHolderFindViewHolderForAdapterPosition instanceof C1DTD) && (c1dtd = (C1DTD) viewHolderFindViewHolderForAdapterPosition) != null && (musicPlayingAnimationView = c1dtd.r) != null) {
                    musicPlayingAnimationView.LIZIZ();
                }
            }
        }
        if (this.o4 && this.r4) {
            ((IVoiceSceneService) this.p4.getValue()).LIZIZ(this.q4);
        }
    }

    @Override // X.InterfaceC720800S9b
    public final void onDestroy() {
        MusicPanelContentView musicPanelContentView = this.f11386J;
        if (musicPanelContentView != null) {
            IMusicInternalService iMusicInternalService = C1234190i74.LIZ;
            iMusicInternalService.LJ().LJIILJJIL();
            InterfaceC2199501Avx interfaceC2199501Avx = null;
            iMusicInternalService.LIZIZ().LIZJ(null);
            iMusicInternalService.LJ().LJIIJJI(musicPanelContentView.LJJJI);
            InterfaceC2199501Avx interfaceC2199501Avx2 = musicPanelContentView.LJIL;
            if (interfaceC2199501Avx2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicDownloadPlayHelper");
            } else {
                interfaceC2199501Avx = interfaceC2199501Avx2;
            }
            interfaceC2199501Avx.onDestroy();
            RecentMusicListView recentMusicListView = musicPanelContentView.LJIJI;
            if (recentMusicListView != null) {
                recentMusicListView.getRecentMusicManager().LIZLLL.clear();
            }
            HotMusicListView hotMusicListView = musicPanelContentView.LJIJ;
            if (hotMusicListView != null) {
                hotMusicListView.getHotMusicManager().LIZLLL.clear();
            }
        }
        if (this.o4 && this.r4) {
            ((IVoiceSceneService) this.p4.getValue()).LIZIZ(this.q4);
        }
        AbstractC2260551DTe abstractC2260551DTe = this.G;
        if (abstractC2260551DTe != null) {
            abstractC2260551DTe.LJI();
        }
    }

    @Override // X.InterfaceC720800S9b
    public final void LIZLLL(String str) {
        this.C1 = str;
    }

    @Override // X.InterfaceC720800S9b
    public final void LJIIIZ(InterfaceC2260771DUa interfaceC2260771DUa) {
        this.P3 = interfaceC2260771DUa;
    }

    @Override // X.InterfaceC720800S9b
    public final void LJIIZILJ(boolean z) {
        this.M = z;
    }

    @Override // X.InterfaceC720800S9b
    public final void LJJI(boolean z) {
        this.L1 = z;
    }

    @Override // X.InterfaceC720800S9b
    public final void LJJIJIL(boolean z) {
        this.p2 = z;
    }

    @Override // X.InterfaceC720800S9b
    public final void setBgColor(int i) {
        this.I = i;
    }

    @Override // X.InterfaceC720800S9b
    public final void LJII(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.H3 = listener;
    }

    @Override // X.InterfaceC720800S9b
    public final void LJIIL(C720940S9p listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.V2 = listener;
    }

    @Override // X.InterfaceC720800S9b
    public final void LJIJJ(Function3<? super String, ? super Boolean, ? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.y2 = listener;
    }

    @Override // X.InterfaceC720800S9b
    public final void LJJII(C1DUZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.o3 = listener;
    }

    @Override // X.InterfaceC720800S9b
    public final void LJJIIJZLJL(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.C2 = callback;
    }

    @Override // X.InterfaceC720800S9b
    public final void LJJIIZ(int i) {
        this.g1 = i;
        LJJJJZ();
    }

    @Override // X.InterfaceC720800S9b
    public final void LJJIJ(C1DU3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.H2 = listener;
    }

    @Override // X.InterfaceC720800S9b
    public final void LJJIZ(C1DU6 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.P2 = listener;
    }

    @Override // X.InterfaceC720800S9b
    public final void LJJJI(InterfaceC2260621DTl listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.G2 = listener;
    }

    public final void LJJJJZI(float f) {
        this.u1 = (int) (f * 100);
    }

    @Override // X.InterfaceC720800S9b
    public final void LIZ(int i) {
        AbstractC2260551DTe abstractC2260551DTe = this.G;
        if (abstractC2260551DTe != null) {
            abstractC2260551DTe.LIZJ.setMax(i);
        }
    }

    @Override // X.InterfaceC720800S9b
    public final void LJI(InterfaceC2260691DTs listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.T2 = listener;
        AbstractC2260551DTe abstractC2260551DTe = this.G;
        if (abstractC2260551DTe != null) {
            abstractC2260551DTe.LJIJI = listener;
        }
    }

    @Override // X.InterfaceC720800S9b
    public final void LJIILL(boolean z) {
        boolean z2;
        if (this.x1 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.v1 = z2;
        LJIILLIIL(z);
    }

    @Override // X.InterfaceC720800S9b
    public final void LJIJI(RecommendForChooseMusic recommendForChooseMusic) {
        this.U = recommendForChooseMusic;
        MusicPanelContentView musicPanelContentView = this.f11386J;
        if (musicPanelContentView != null) {
            musicPanelContentView.LJJIIZI = recommendForChooseMusic;
        }
    }

    @Override // X.InterfaceC720800S9b
    public final void LJIJJLI(boolean z) {
        if (z) {
            LJJJLL();
        } else {
            LJJJLIIL();
        }
    }

    @Override // X.InterfaceC720800S9b
    public final void LJIL(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.H0.put("music_preload_state", value);
    }

    @Override // X.InterfaceC720800S9b
    public final void LJJIFFI(String extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        MusicEditMobParams musicEditMobParams = this.P1;
        musicEditMobParams.getClass();
        musicEditMobParams.LJIIL = extra;
    }

    @Override // X.InterfaceC720800S9b
    public final void LJJIJIIJIL(boolean z) {
        MusicPanelContentView musicPanelContentView = this.f11386J;
        if (musicPanelContentView != null) {
            musicPanelContentView.LJJIJLIJ = z;
            musicPanelContentView.LJIILL();
        }
    }

    @Override // X.InterfaceC720800S9b
    public final void LIZIZ(float f) {
        AbstractC2260551DTe abstractC2260551DTe = this.G;
        if (abstractC2260551DTe != null) {
            int iLIZIZ = C729370ScW.LIZIZ(f);
            abstractC2260551DTe.LJIILL = iLIZIZ;
            if (abstractC2260551DTe.LJIJ) {
                abstractC2260551DTe.LIZIZ.setProgress(iLIZIZ);
            }
        }
    }

    @Override // X.InterfaceC720800S9b
    public final void LIZJ(float f) {
        AbstractC2260551DTe abstractC2260551DTe = this.G;
        if (abstractC2260551DTe != null) {
            int iLIZIZ = C729370ScW.LIZIZ(f);
            abstractC2260551DTe.LJIILJJIL = iLIZIZ;
            if (abstractC2260551DTe.LJIJ) {
                abstractC2260551DTe.LIZJ.setProgress(iLIZIZ);
            }
        }
    }

    @Override // X.InterfaceC720800S9b
    public final void LJ(boolean z) {
        if (this.c) {
            z = false;
        }
        this.b1 = z;
        if (z) {
            ViewGroup viewGroup = this.g;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.g;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(8);
    }

    @Override // X.InterfaceC720800S9b
    public final void LJJ(boolean z) {
        boolean z2 = !z;
        this.T1 = z2;
        if (this.P0) {
            ImageView imageView = this.k;
            if (imageView != null) {
                imageView.setSelected(z2);
            }
            AppCompatTextView appCompatTextView = this.l;
            if (appCompatTextView != null) {
                appCompatTextView.setText(LJJJJL(this.T1));
            }
        }
    }

    @Override // X.InterfaceC720800S9b
    public final void LJJIIZI(MusicBuzModel musicBuzModel) {
        boolean z;
        this.S = musicBuzModel;
        if (musicBuzModel != null) {
            z = true;
        } else {
            z = false;
        }
        LJJLIIIIJ(z);
        MusicPanelContentView musicPanelContentView = this.f11386J;
        if (musicPanelContentView != null) {
            musicPanelContentView.LJIJJ(this.S);
        }
    }

    @Override // X.InterfaceC720800S9b
    public final void LJJIJIIJI(String str) {
        TextView textView;
        MusicPanelContentView musicPanelContentView = this.f11386J;
        if (musicPanelContentView != null && (textView = musicPanelContentView.LJIILL) != null) {
            textView.setText(musicPanelContentView.LIZ.getString(R.string.__res_0x7f110361, str));
        }
    }

    public final void LJJLIIIIJ(boolean z) {
        int i;
        ImageView imageView = this.n;
        if (imageView != null) {
            imageView.setSelected(z);
        }
        AppCompatTextView appCompatTextView = this.o;
        if (appCompatTextView != null) {
            if (z) {
                i = R.string.__res_0x7f11603b;
            } else {
                i = R.string.__res_0x7f11603a;
            }
            appCompatTextView.setText(i);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJJJJL(this, view);
        } else {
            OperateMonitor.onClick(view, VerticalMusicPanelNewStructureView.class.getName());
            LJJJJJL(this, view);
        }
    }

    @Override // X.InterfaceC720800S9b
    public final void LJIIJJI(List<String> list) {
        this.H1 = list;
        MusicPanelContentView musicPanelContentView = this.f11386J;
        if (musicPanelContentView != null && list != null) {
            Iterator it = ((ArrayList) musicPanelContentView.LJIIJJI).iterator();
            while (it.hasNext()) {
                ((InterfaceC2260521DTb) it.next()).setMvThemeMusicIds(list);
            }
        }
    }

    @Override // X.InterfaceC720800S9b
    public final void LJJIJLIJ(boolean z) {
        float f;
        boolean z2;
        AbstractC2260551DTe abstractC2260551DTe = this.G;
        if (abstractC2260551DTe != null) {
            abstractC2260551DTe.LIZ(z);
        }
        if (this.S != null) {
            ViewGroup viewGroup = this.f11390m;
            if (viewGroup != null) {
                if (z && this.L1 && Lists.isEmpty(this.H1)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                viewGroup.setEnabled(z2);
            }
            ViewGroup viewGroup2 = this.f11390m;
            if (viewGroup2 != null) {
                if (z && this.L1 && Lists.isEmpty(this.H1)) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                viewGroup2.setAlpha(f);
            }
        }
    }

    @Override // X.InterfaceC720800S9b
    public final void setVideoDuration(long j) {
        this.C3 = j;
        MusicPanelContentView musicPanelContentView = this.f11386J;
        if (musicPanelContentView != null) {
            musicPanelContentView.LJJJJI = j;
            Iterator it = ((ArrayList) musicPanelContentView.LJIIJJI).iterator();
            while (it.hasNext()) {
                ((InterfaceC2260521DTb) it.next()).setVideoDuration(j);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    @Override // X.InterfaceC720800S9b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(java.util.List<com.ss.android.ugc.aweme.music.new_model.MusicBuzModel> r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L2a
            com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService r0 = com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt.LIZ()
            X.1DRW r0 = r0.LJIIIIZZ()
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L1c
            java.util.List<com.ss.android.ugc.aweme.music.new_model.MusicBuzModel> r1 = r3.T
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L34
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L34
        L1c:
            java.util.List<com.ss.android.ugc.aweme.music.new_model.MusicBuzModel> r0 = r3.T
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
            java.util.List<com.ss.android.ugc.aweme.music.new_model.MusicBuzModel> r0 = r3.T
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.addAll(r4)
        L2a:
            com.ss.android.ugc.aweme.music.uipack.panel.list.MusicPanelContentView r1 = r3.f11386J
            if (r1 == 0) goto L33
            java.util.List<com.ss.android.ugc.aweme.music.new_model.MusicBuzModel> r0 = r3.T
            r1.LJIJJLI(r0)
        L33:
            return
        L34:
            java.util.Iterator r1 = r1.iterator()
        L38:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1c
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r0 = (com.ss.android.ugc.aweme.music.new_model.MusicBuzModel) r0
            boolean r0 = r0.isAdvEditorMusic()
            if (r0 == 0) goto L38
            java.util.List<com.ss.android.ugc.aweme.music.new_model.MusicBuzModel> r0 = r3.T
            java.util.Iterator r2 = r0.iterator()
        L50:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L78
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r1 = (com.ss.android.ugc.aweme.music.new_model.MusicBuzModel) r1
            boolean r0 = r1.isAdvEditorMusic()
            if (r0 == 0) goto L50
            java.util.List<com.ss.android.ugc.aweme.music.new_model.MusicBuzModel> r0 = r3.T
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
            java.util.List<com.ss.android.ugc.aweme.music.new_model.MusicBuzModel> r0 = r3.T
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.addAll(r4)
            java.util.List<com.ss.android.ugc.aweme.music.new_model.MusicBuzModel> r0 = r3.T
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r1)
            goto L2a
        L78:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r0 = "Collection contains no element matching the predicate."
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.uipack.panel.VerticalMusicPanelNewStructureView.LJIJ(java.util.List):void");
    }

    public final void LJJJJJ(FrameLayout frameLayout) {
        if (this.s4 == null) {
            Activity activity = this.K;
            Activity activity2 = null;
            if (activity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                activity = null;
            }
            View view = new View(activity);
            this.s4 = view;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, 10, 80));
            View view2 = this.s4;
            if (view2 != null) {
                Activity activity3 = this.K;
                if (activity3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                } else {
                    activity2 = activity3;
                }
                view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity2.getResources(), R.color.white));
            }
            frameLayout.addView(this.s4, 0);
        }
    }

    @Override // X.InterfaceC720800S9b
    public final void LJIILJJIL(List<MusicBuzModel> list) {
        Integer numValueOf;
        Boolean boolValueOf;
        ((ArrayList) this.T).clear();
        if (list != null) {
            ((ArrayList) this.T).addAll(list);
        }
        MusicPanelContentView musicPanelContentView = this.f11386J;
        if (musicPanelContentView != null) {
            List<MusicBuzModel> list2 = this.T;
            ((ArrayList) musicPanelContentView.LJJIJ).clear();
            if (list2 != null) {
                ((ArrayList) musicPanelContentView.LJJIJ).addAll(list2);
            }
            RecommendMusicListView recommendMusicListView = musicPanelContentView.LJIIZILJ;
            if (recommendMusicListView != null) {
                List<MusicBuzModel> list3 = musicPanelContentView.LJJIJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateTopMusicList in view ");
                RecyclerView.LayoutManager layoutManager = null;
                if (list3 != null) {
                    numValueOf = Integer.valueOf(((ArrayList) list3).size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                StringBuilderCache.release(sb);
                if (VolumeAdjustmentOpt.LIZ() || IMusicExternalServiceKt.LIZ().LJIIIIZZ().LIZIZ()) {
                    MusicBuzModel currentSelectMusic = recommendMusicListView.getCurrentSelectMusic();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("updateTopMusicList in view currentSelected ");
                    if (currentSelectMusic != null) {
                        boolValueOf = Boolean.valueOf(currentSelectMusic.isGenericTemplateMusic());
                    } else {
                        boolValueOf = null;
                    }
                    sb2.append(boolValueOf);
                    StringBuilderCache.release(sb2);
                    if (list3 != null && !((ArrayList) list3).isEmpty()) {
                        if (currentSelectMusic == null) {
                            ArrayList arrayList = (ArrayList) list3;
                            Iterator it = arrayList.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                if (((MusicBuzModel) next).isGenericTemplateMusic()) {
                                    if (next != null) {
                                        recommendMusicListView.setCurrentSelectMusic((MusicBuzModel) CollectionsKt___CollectionsKt.first((List) arrayList));
                                    }
                                }
                            }
                        }
                    } else if (currentSelectMusic != null && (currentSelectMusic.isGenericTemplateMusic() || currentSelectMusic.isAdvEditorMusic())) {
                        recommendMusicListView.setCurrentSelectMusic(null);
                    }
                }
                recommendMusicListView.G.clear();
                if (list3 != null) {
                    recommendMusicListView.G.addAll(list3);
                }
                recommendMusicListView.LJIILLIIL();
                RecyclerView mRvwMusicContainer = recommendMusicListView.getMRvwMusicContainer();
                if (mRvwMusicContainer != null) {
                    layoutManager = mRvwMusicContainer.getLayoutManager();
                }
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                layoutManager.scrollToPosition(0);
            }
        }
    }

    @Override // X.InterfaceC720800S9b
    public final void LJIILLIIL(boolean z) {
        boolean z2;
        int iLJJJJL;
        this.P0 = z;
        AbstractC2260551DTe abstractC2260551DTe = this.G;
        if (abstractC2260551DTe != null) {
            abstractC2260551DTe.LJIIIIZZ(z);
        }
        if (LJJJJLL()) {
            AbstractC2260551DTe abstractC2260551DTe2 = this.G;
            if (abstractC2260551DTe2 != null) {
                abstractC2260551DTe2.LIZJ(z, this.T1, false);
            }
        } else {
            AbstractC2260551DTe abstractC2260551DTe3 = this.G;
            if (abstractC2260551DTe3 != null) {
                ImageView imageView = this.k;
                if (imageView != null && imageView.isSelected()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                abstractC2260551DTe3.LIZIZ(z, z2, false);
            }
        }
        if (this.P0) {
            if (LJJJJLI() && this.d) {
                ImageView imageView2 = this.k;
                if (imageView2 != null) {
                    imageView2.setImageResource(R.drawable.__res_0x7f082962);
                }
            } else {
                ImageView imageView3 = this.k;
                if (imageView3 != null) {
                    imageView3.setImageResource(R.drawable.__res_0x7f08296c);
                }
            }
            ImageView imageView4 = this.k;
            if (imageView4 != null) {
                imageView4.setSelected(this.T1);
            }
            AppCompatTextView appCompatTextView = this.l;
            if (appCompatTextView != null) {
                View view = this.B;
                Intrinsics.checkNotNull(view);
                appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getResources(), R.color.__res_0x7f0601ae));
            }
        } else if (LJJJJLI()) {
            ImageView imageView5 = this.k;
            if (imageView5 != null) {
                imageView5.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            }
            AppCompatTextView appCompatTextView2 = this.l;
            if (appCompatTextView2 != null) {
                View view2 = this.B;
                Intrinsics.checkNotNull(view2);
                appCompatTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view2.getResources(), R.color.__res_0x7f061c16));
            }
            if (this.d) {
                ImageView imageView6 = this.k;
                if (imageView6 != null) {
                    imageView6.setImageResource(R.drawable.__res_0x7f082963);
                }
            } else {
                ImageView imageView7 = this.k;
                if (imageView7 != null) {
                    imageView7.setImageResource(R.drawable.__res_0x7f082966);
                }
            }
        } else {
            ImageView imageView8 = this.k;
            if (imageView8 != null) {
                imageView8.setImageResource(R.drawable.__res_0x7f08296b);
            }
        }
        AppCompatTextView appCompatTextView3 = this.l;
        if (appCompatTextView3 != null) {
            if (!this.P0) {
                iLJJJJL = R.string.__res_0x7f11632c;
            } else {
                ImageView imageView9 = this.k;
                if (imageView9 != null && imageView9.isSelected()) {
                    iLJJJJL = LJJJJL(true);
                } else {
                    iLJJJJL = LJJJJL(false);
                }
            }
            appCompatTextView3.setText(iLJJJJL);
        }
    }

    public final void LJJJZ(boolean z) {
        AbstractC2260551DTe abstractC2260551DTe;
        String str;
        InterfaceC2260621DTl interfaceC2260621DTl = this.G2;
        if (interfaceC2260621DTl != null) {
            interfaceC2260621DTl.g0(!this.T1);
        }
        if (z) {
            MusicEditMobParams params = this.P1;
            boolean z2 = this.T1;
            Intrinsics.checkNotNullParameter(params, "params");
            C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (z2) {
                str = "on";
            } else {
                str = "off";
            }
            eventMapBuilderNewBuilder.appendParam("to_status", str);
            eventMapBuilderNewBuilder.appendParam("shoot_way", params.LIZJ);
            eventMapBuilderNewBuilder.appendParam("content_type", params.LIZLLL);
            eventMapBuilderNewBuilder.appendParam("content_source", params.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("enter_from", "music_panel_volume");
            eventMapBuilderNewBuilder.appendParam("creation_id", params.LIZ);
            c1dqsLJIIJ.onEventV3("change_original_sound", eventMapBuilderNewBuilder.builder());
        }
        if (LJJJJLL()) {
            if (z && (abstractC2260551DTe = this.G) != null) {
                abstractC2260551DTe.LIZJ(true, this.T1, true);
            }
        } else {
            AbstractC2260551DTe abstractC2260551DTe2 = this.G;
            if (abstractC2260551DTe2 != null) {
                abstractC2260551DTe2.LIZIZ(this.T1, true, true);
            }
        }
        if (!this.T1) {
            MusicEditMobParams params2 = this.P1;
            Intrinsics.checkNotNullParameter(params2, "params");
            C1DQS c1dqsLJIIJ2 = IMusicExternalServiceKt.LIZ().LJIIJ();
            HashMap map = new HashMap();
            map.put("creation_id", params2.LIZ);
            map.put("shoot_way", params2.LIZJ);
            map.put("enter_from", params2.LJ.invoke());
            map.put("enter_method", "click_checkbox");
            c1dqsLJIIJ2.onEventV3("unselect_original", map);
        }
        boolean z3 = this.T1;
        ImageView imageView = this.k;
        if (imageView != null) {
            imageView.setSelected(z3);
        }
        AppCompatTextView appCompatTextView = this.l;
        if (appCompatTextView != null) {
            appCompatTextView.setText(LJJJJL(z3));
        }
        InterfaceC2260771DUa interfaceC2260771DUa = this.P3;
        if (interfaceC2260771DUa != null) {
            interfaceC2260771DUa.LIZ();
        }
    }

    public static void LJJJJJL(VerticalMusicPanelNewStructureView verticalMusicPanelNewStructureView, View v) throws Resources.NotFoundException {
        MusicPanelContentView musicPanelContentView;
        RecentMusicListView recentMusicListView;
        String string;
        verticalMusicPanelNewStructureView.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        if (id != R.id._403_res_0x7f0ac8ea && id != R.id.lnq) {
            boolean z = false;
            if (id == R.id.zyc) {
                verticalMusicPanelNewStructureView.LJJL(2, true, false);
            } else if (id == R.id.zfj) {
                verticalMusicPanelNewStructureView.V0 = true;
                verticalMusicPanelNewStructureView.hide();
            } else if (id == R.id.sqv) {
                if (verticalMusicPanelNewStructureView.P0) {
                    verticalMusicPanelNewStructureView.T1 = !verticalMusicPanelNewStructureView.T1;
                    verticalMusicPanelNewStructureView.LJJJZ(true);
                }
                if (!verticalMusicPanelNewStructureView.P0) {
                    if (((Boolean) verticalMusicPanelNewStructureView.k4.getValue()).booleanValue() && verticalMusicPanelNewStructureView.v1) {
                        string = "";
                    } else {
                        if (IMusicExternalServiceKt.LIZ().LJIIIIZZ().LIZIZ()) {
                            View view = verticalMusicPanelNewStructureView.B;
                            Intrinsics.checkNotNull(view);
                            string = view.getContext().getString(R.string.__res_0x7f1165bc);
                        } else if (verticalMusicPanelNewStructureView.LJJJJLI()) {
                            View view2 = verticalMusicPanelNewStructureView.B;
                            Intrinsics.checkNotNull(view2);
                            string = view2.getContext().getString(R.string.__res_0x7f1165bc);
                        } else {
                            View view3 = verticalMusicPanelNewStructureView.B;
                            Intrinsics.checkNotNull(view3);
                            string = view3.getContext().getString(R.string.__res_0x7f1165bb);
                        }
                        Intrinsics.checkNotNull(string);
                    }
                } else if (verticalMusicPanelNewStructureView.T1) {
                    View view4 = verticalMusicPanelNewStructureView.B;
                    Intrinsics.checkNotNull(view4);
                    string = view4.getContext().getString(R.string.__res_0x7f1165c0);
                    Intrinsics.checkNotNull(string);
                } else {
                    View view5 = verticalMusicPanelNewStructureView.B;
                    Intrinsics.checkNotNull(view5);
                    string = view5.getContext().getString(R.string.__res_0x7f1165be);
                    Intrinsics.checkNotNull(string);
                }
                InterfaceC2259521DPf interfaceC2259521DPfLIZJ = IMusicExternalServiceKt.LIZ().LIZJ();
                View view6 = verticalMusicPanelNewStructureView.B;
                Intrinsics.checkNotNull(view6);
                Context context = view6.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                interfaceC2259521DPfLIZJ.LIZIZ(context, string);
            } else if (id == R.id.rp_) {
                if (verticalMusicPanelNewStructureView.c) {
                    InterfaceC2259521DPf interfaceC2259521DPfLIZJ2 = IMusicExternalServiceKt.LIZ().LIZJ();
                    View view7 = verticalMusicPanelNewStructureView.B;
                    Intrinsics.checkNotNull(view7);
                    Context context2 = view7.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    View view8 = verticalMusicPanelNewStructureView.B;
                    Intrinsics.checkNotNull(view8);
                    String string2 = view8.getContext().getString(R.string.__res_0x7f1126c7);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    interfaceC2259521DPfLIZJ2.LIZIZ(context2, string2);
                } else {
                    ImageView imageView = verticalMusicPanelNewStructureView.n;
                    if (imageView != null && imageView.isSelected()) {
                        z = true;
                    }
                    boolean z2 = !z;
                    verticalMusicPanelNewStructureView.LJJLIIIIJ(z2);
                    if (z2) {
                        if (verticalMusicPanelNewStructureView.S == null && (musicPanelContentView = verticalMusicPanelNewStructureView.f11386J) != null) {
                            int i = musicPanelContentView.LJIJJLI;
                            if (i != 0) {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i == 3 && (recentMusicListView = musicPanelContentView.LJIJI) != null) {
                                            recentMusicListView.LIZLLL();
                                        }
                                    } else {
                                        CollectMusicListView collectMusicListView = musicPanelContentView.LJIJJ;
                                        if (collectMusicListView != null) {
                                            collectMusicListView.LIZLLL();
                                        }
                                    }
                                } else {
                                    HotMusicListView hotMusicListView = musicPanelContentView.LJIJ;
                                    if (hotMusicListView != null) {
                                        hotMusicListView.LIZLLL();
                                    }
                                }
                            } else {
                                RecommendMusicListView recommendMusicListView = musicPanelContentView.LJIIZILJ;
                                if (recommendMusicListView != null) {
                                    recommendMusicListView.LIZLLL();
                                }
                            }
                        }
                    } else if (verticalMusicPanelNewStructureView.S != null) {
                        Function0<Unit> function0 = verticalMusicPanelNewStructureView.C2;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        MusicPanelContentView musicPanelContentView2 = verticalMusicPanelNewStructureView.f11386J;
                        if (musicPanelContentView2 != null) {
                            musicPanelContentView2.LJIIJJI();
                        }
                        MusicPanelContentView musicPanelContentView3 = verticalMusicPanelNewStructureView.f11386J;
                        if (musicPanelContentView3 != null) {
                            musicPanelContentView3.LJIIIIZZ();
                        }
                    }
                }
            }
        } else {
            verticalMusicPanelNewStructureView.LJJL(1, true, true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + verticalMusicPanelNewStructureView.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.pa.VerticalMusicPanelNewStructureView", "com_ss_android_ugc_aweme_music_uipack_panel_VerticalMusicPanelNewStructureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJJL(int i, boolean z, boolean z2) throws Resources.NotFoundException {
        C2260741DTx c2260741DTx;
        InterfaceC2259871DQo interfaceC2259871DQo;
        C2260701DTt c2260701DTt;
        InterfaceC2259871DQo interfaceC2259871DQo2;
        ImportMediaListView importMediaListView;
        C2260741DTx c2260741DTx2;
        InterfaceC2259871DQo interfaceC2259871DQo3;
        C2260701DTt c2260701DTt2;
        InterfaceC2259871DQo interfaceC2259871DQo4;
        C2260741DTx c2260741DTx3;
        InterfaceC2259871DQo interfaceC2259871DQo5;
        C2260701DTt c2260701DTt3;
        InterfaceC2259871DQo interfaceC2259871DQo6;
        Pair pair;
        int i2 = this.D;
        if (i == i2) {
            return;
        }
        this.D = i;
        if (i == 1) {
            if (z && i2 != 3) {
                if (i2 == 3) {
                    RelativeLayout relativeLayout = this.w;
                    View view = this.B;
                    Intrinsics.checkNotNull(view);
                    pair = TuplesKt.to(relativeLayout, Integer.valueOf(view.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070aca)));
                } else {
                    RelativeLayout relativeLayout2 = this.v;
                    View view2 = this.B;
                    Intrinsics.checkNotNull(view2);
                    pair = TuplesKt.to(relativeLayout2, Integer.valueOf(view2.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0701bf)));
                }
                LJJLI((RelativeLayout) pair.getFirst(), this.u, false, ((Number) pair.getSecond()).intValue());
            } else {
                RelativeLayout relativeLayout3 = this.v;
                if (relativeLayout3 != null) {
                    relativeLayout3.setVisibility(8);
                }
                RelativeLayout relativeLayout4 = this.w;
                if (relativeLayout4 != null) {
                    relativeLayout4.setVisibility(8);
                }
                RelativeLayout relativeLayout5 = this.u;
                if (relativeLayout5 != null) {
                    relativeLayout5.setVisibility(0);
                }
            }
            if (this.W) {
                AbstractC2260551DTe abstractC2260551DTe = this.G;
                if (abstractC2260551DTe != null && (c2260701DTt3 = abstractC2260551DTe.LJJI) != null && (interfaceC2259871DQo6 = this.G3) != null) {
                    interfaceC2259871DQo6.LIZIZ(c2260701DTt3);
                }
                InterfaceC2259871DQo interfaceC2259871DQo7 = this.G3;
                if (interfaceC2259871DQo7 != null) {
                    interfaceC2259871DQo7.LIZ(this.l4);
                }
            }
            ImportHelper importHelper = this.H;
            if (importHelper != null && (c2260741DTx3 = (C2260741DTx) importHelper.LJIIJ.getValue()) != null && (interfaceC2259871DQo5 = this.G3) != null) {
                interfaceC2259871DQo5.LIZIZ(c2260741DTx3);
            }
        } else if (i == 2) {
            if (!z) {
                RelativeLayout relativeLayout6 = this.v;
                if (relativeLayout6 != null) {
                    relativeLayout6.setVisibility(0);
                }
                RelativeLayout relativeLayout7 = this.w;
                if (relativeLayout7 != null) {
                    relativeLayout7.setVisibility(8);
                }
                RelativeLayout relativeLayout8 = this.u;
                if (relativeLayout8 != null) {
                    relativeLayout8.setVisibility(8);
                }
            } else {
                RelativeLayout relativeLayout9 = this.u;
                RelativeLayout relativeLayout10 = this.v;
                View view3 = this.B;
                Intrinsics.checkNotNull(view3);
                LJJLI(relativeLayout9, relativeLayout10, true, view3.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0701bf));
            }
            if (this.W) {
                InterfaceC2259871DQo interfaceC2259871DQo8 = this.G3;
                if (interfaceC2259871DQo8 != null) {
                    interfaceC2259871DQo8.LIZIZ(this.l4);
                }
                AbstractC2260551DTe abstractC2260551DTe2 = this.G;
                if (abstractC2260551DTe2 != null && (c2260701DTt2 = abstractC2260551DTe2.LJJI) != null && (interfaceC2259871DQo4 = this.G3) != null) {
                    interfaceC2259871DQo4.LIZ(c2260701DTt2);
                }
            }
            ImportHelper importHelper2 = this.H;
            if (importHelper2 != null && (c2260741DTx2 = (C2260741DTx) importHelper2.LJIIJ.getValue()) != null && (interfaceC2259871DQo3 = this.G3) != null) {
                interfaceC2259871DQo3.LIZ(c2260741DTx2);
            }
        } else if (i == 3) {
            ImportHelper importHelper3 = this.H;
            if (importHelper3 != null && (importMediaListView = importHelper3.LJI) != null) {
                importMediaListView.LJI();
            }
            if (z && this.D != 3) {
                RelativeLayout relativeLayout11 = this.u;
                RelativeLayout relativeLayout12 = this.w;
                View view4 = this.B;
                Intrinsics.checkNotNull(view4);
                LJJLI(relativeLayout11, relativeLayout12, true, view4.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070aca));
            } else {
                RelativeLayout relativeLayout13 = this.v;
                if (relativeLayout13 != null) {
                    relativeLayout13.setVisibility(8);
                }
                RelativeLayout relativeLayout14 = this.w;
                if (relativeLayout14 != null) {
                    relativeLayout14.setVisibility(0);
                }
                RelativeLayout relativeLayout15 = this.u;
                if (relativeLayout15 != null) {
                    relativeLayout15.setVisibility(8);
                }
            }
            if (this.W) {
                InterfaceC2259871DQo interfaceC2259871DQo9 = this.G3;
                if (interfaceC2259871DQo9 != null) {
                    interfaceC2259871DQo9.LIZIZ(this.l4);
                }
                AbstractC2260551DTe abstractC2260551DTe3 = this.G;
                if (abstractC2260551DTe3 != null && (c2260701DTt = abstractC2260551DTe3.LJJI) != null && (interfaceC2259871DQo2 = this.G3) != null) {
                    interfaceC2259871DQo2.LIZ(c2260701DTt);
                }
            }
            ImportHelper importHelper4 = this.H;
            if (importHelper4 != null && (c2260741DTx = (C2260741DTx) importHelper4.LJIIJ.getValue()) != null && (interfaceC2259871DQo = this.G3) != null) {
                interfaceC2259871DQo.LIZ(c2260741DTx);
            }
        }
        if (!z) {
            return;
        }
        int i3 = this.D;
        Activity activity = null;
        if (i3 == 2) {
            MusicEditMobParams musicEditMobParams = this.P1;
            Activity activity2 = this.K;
            if (activity2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            } else {
                activity = activity2;
            }
            String string = activity.getResources().getString(R.string.__res_0x7f116033);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            C1DSB.LIZJ(musicEditMobParams, string);
            InterfaceC2260621DTl interfaceC2260621DTl = this.G2;
            if (interfaceC2260621DTl != null) {
                interfaceC2260621DTl.LJLILLLLZI();
                return;
            }
            return;
        }
        if (i3 == 3) {
            MusicEditMobParams musicEditMobParams2 = this.P1;
            Activity activity3 = this.K;
            if (activity3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            } else {
                activity = activity3;
            }
            String string2 = activity.getResources().getString(R.string.__res_0x7f116031);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            C1DSB.LIZJ(musicEditMobParams2, string2);
            return;
        }
        if (!z2) {
            MusicEditMobParams musicEditMobParams3 = this.P1;
            Activity activity4 = this.K;
            if (activity4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            } else {
                activity = activity4;
            }
            String string3 = activity.getResources().getString(R.string.__res_0x7f116032);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            C1DSB.LIZJ(musicEditMobParams3, string3);
        }
        InterfaceC2260621DTl interfaceC2260621DTl2 = this.G2;
        if (interfaceC2260621DTl2 == null) {
            return;
        }
        interfaceC2260621DTl2.j();
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [X.1DTr] */
    public VerticalMusicPanelNewStructureView(MutableLiveData<Triple<Integer, Integer, Intent>> mutableLiveData, boolean z, boolean z2, boolean z3) {
        this.a = mutableLiveData;
        this.b = z;
        this.c = z2;
        this.d = z3;
        MuteModeService muteModeService = MuteModeService.LIZIZ;
        this.o4 = muteModeService.LJIJJ();
        this.p4 = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(390));
        this.r4 = muteModeService.LJII();
    }

    public final void LJJLI(final RelativeLayout relativeLayout, RelativeLayout relativeLayout2, boolean z, int i) {
        ValueAnimator valueAnimatorOfInt;
        if (relativeLayout != null) {
            relativeLayout.animate().alpha(0.0f).setDuration(300L).setListener(new AnimatorListenerAdapter() { // from class: X.03mI
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    relativeLayout.setVisibility(8);
                }
            }).start();
        }
        if (relativeLayout2 != null) {
            relativeLayout2.setAlpha(0.0f);
            relativeLayout2.setVisibility(0);
            relativeLayout2.animate().alpha(1.0f).setDuration(300L).setListener(null).start();
        }
        Integer num = this.L0;
        if (num == null || num.intValue() != i) {
            if (z) {
                Integer num2 = this.L0;
                Intrinsics.checkNotNull(num2);
                valueAnimatorOfInt = ValueAnimator.ofInt(num2.intValue(), i);
            } else {
                Integer num3 = this.L0;
                Intrinsics.checkNotNull(num3);
                valueAnimatorOfInt = ValueAnimator.ofInt(i, num3.intValue());
            }
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS208S0200000_1(relativeLayout, relativeLayout2, 33));
            valueAnimatorOfInt.start();
        }
    }

    @Override // X.InterfaceC720800S9b
    public final void LJIIJ(AppCompatActivity activity, FrameLayout rootView, LifecycleOwner lifecycleOwner, InterfaceC2259871DQo interfaceC2259871DQo, MusicEditMobParams editMobParams) {
        AbstractC2260551DTe c2260571DTg;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(editMobParams, "editMobParams");
        this.K = activity;
        this.e = rootView;
        this.G3 = interfaceC2259871DQo;
        this.P1 = editMobParams;
        this.L = lifecycleOwner;
        if (LJJJJLI()) {
            Activity activity2 = this.K;
            if (activity2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                activity2 = null;
            }
            c2260571DTg = new C2260571DTg((FragmentActivity) activity2);
        } else {
            c2260571DTg = new AbstractC2260551DTe() { // from class: X.1DTf
                @Override // X.AbstractC2260551DTe
                public final void LJ(final C2260541DTd c2260541DTd) {
                    this.LIZJ.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.1DTi
                        public float a;

                        @Override // android.widget.SeekBar.OnSeekBarChangeListener
                        public final void onStopTrackingTouch(SeekBar seekBar) {
                            InterfaceC2260691DTs interfaceC2260691DTs = this.b.LJIJI;
                            if (interfaceC2260691DTs != null) {
                                interfaceC2260691DTs.q(this.a);
                            }
                        }

                        @Override // android.widget.SeekBar.OnSeekBarChangeListener
                        public final void onStartTrackingTouch(SeekBar seekBar) {
                            InterfaceC2260691DTs interfaceC2260691DTs = this.b.LJIJI;
                            if (interfaceC2260691DTs != null) {
                                InterfaceC2260691DTs.A2.getClass();
                                interfaceC2260691DTs.v("music");
                            }
                        }

                        @Override // android.widget.SeekBar.OnSeekBarChangeListener
                        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) throws Resources.NotFoundException {
                            float fLIZ = C729370ScW.LIZ(i);
                            InterfaceC2260691DTs interfaceC2260691DTs = this.b.LJIJI;
                            if (interfaceC2260691DTs != null) {
                                interfaceC2260691DTs.f(fLIZ, z);
                            }
                            getClass();
                            C2260561DTf c2260561DTf = this.b;
                            c2260561DTf.LJIILJJIL = i;
                            this.a = fLIZ;
                            TextView textView = c2260561DTf.LJI;
                            if (textView != null) {
                                textView.setText(c2260561DTf.LIZ.getContext().getResources().getString(R.string.__res_0x7f1160dc, Integer.valueOf(i)));
                            }
                            ImageView imageView = this.b.LJIIIIZZ;
                            if (imageView != null) {
                                Drawable drawable = imageView.getResources().getDrawable(R.drawable.__res_0x7f082967);
                                DrawableCompat.setTint(drawable, LIZLLL(i));
                                this.b.LJIIIIZZ.setImageDrawable(drawable);
                                if (this.b.LIZJ.isEnabled()) {
                                    LJII(i);
                                }
                            }
                        }
                    });
                    this.LIZIZ.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.1DTh
                        @Override // android.widget.SeekBar.OnSeekBarChangeListener
                        public final void onStopTrackingTouch(SeekBar seekBar) {
                            C2260561DTf c2260561DTf = this.b;
                            InterfaceC2260691DTs interfaceC2260691DTs = c2260561DTf.LJIJI;
                            if (interfaceC2260691DTs != null) {
                                interfaceC2260691DTs.LLLLLIL(c2260561DTf.LJIIZILJ);
                            }
                        }

                        @Override // android.widget.SeekBar.OnSeekBarChangeListener
                        public final void onStartTrackingTouch(SeekBar seekBar) {
                            InterfaceC2260691DTs interfaceC2260691DTs = this.b.LJIJI;
                            if (interfaceC2260691DTs != null) {
                                InterfaceC2260691DTs.A2.getClass();
                                interfaceC2260691DTs.v("origin");
                            }
                        }

                        @Override // android.widget.SeekBar.OnSeekBarChangeListener
                        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) throws Resources.NotFoundException {
                            float fLIZ = C729370ScW.LIZ(i);
                            InterfaceC2260691DTs interfaceC2260691DTs = this.b.LJIJI;
                            if (interfaceC2260691DTs != null) {
                                interfaceC2260691DTs.LJJIIJZLJL(fLIZ, z);
                            }
                            if (z) {
                                C2260561DTf c2260561DTf = this.b;
                                c2260561DTf.LJIILLIIL = i;
                                if (c2260561DTf.LJJ) {
                                    c2260541DTd.LIZ(i);
                                }
                            }
                            C2260561DTf c2260561DTf2 = this.b;
                            c2260561DTf2.LJIIZILJ = fLIZ;
                            c2260561DTf2.LJIILL = i;
                            TextView textView = c2260561DTf2.LJFF;
                            if (textView != null) {
                                textView.setText(c2260561DTf2.LIZ.getContext().getResources().getString(R.string.__res_0x7f1166a6, Integer.valueOf(i)));
                            }
                            ImageView imageView = this.b.LJII;
                            if (imageView != null) {
                                Drawable drawable = imageView.getResources().getDrawable(R.drawable.__res_0x7f082971);
                                DrawableCompat.setTint(drawable, LIZLLL(i));
                                this.b.LJII.setImageDrawable(drawable);
                                if (this.b.LIZIZ.isEnabled()) {
                                    LJII(i);
                                }
                            }
                        }
                    });
                }

                @Override // X.AbstractC2260551DTe
                public final AbstractC2260551DTe LIZ(boolean z) {
                    float f;
                    if (this.LJIJ) {
                        this.LIZJ.setEnabled(z);
                        TextView textView = this.LJ;
                        float f2 = 1.0f;
                        if (z) {
                            f = 1.0f;
                        } else {
                            f = 0.5f;
                        }
                        textView.setAlpha(f);
                        TextView textView2 = this.LJI;
                        if (textView2 != null) {
                            if (!z) {
                                f2 = 0.5f;
                            }
                            textView2.setAlpha(f2);
                        }
                        if (!z) {
                            this.LIZJ.setProgress(0);
                        } else {
                            this.LIZJ.setProgress(this.LJIILJJIL);
                            return this;
                        }
                    }
                    return this;
                }

                @Override // X.AbstractC2260551DTe
                public final void LJFF(LifecycleOwner lifecycleOwner2) {
                    this.LIZIZ = (AppCompatSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.xmh);
                    this.LIZJ = (AppCompatSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.xmk);
                    Context context = this.LIZ.getContext();
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.LIZIZ.getLayoutParams();
                    marginLayoutParams.leftMargin = (int) ((C706770RhA.LJIIIZ(context) / 5) - UIUtils.dip2Px(context, 58.0f));
                    marginLayoutParams.height = (int) UIUtils.dip2Px(context, 58.0f);
                    marginLayoutParams.width = (int) UIUtils.dip2Px(context, 148.0f);
                    marginLayoutParams.leftMargin = (int) ((C706770RhA.LJIIIZ(context) / 5) - UIUtils.dip2Px(context, 46.0f));
                    marginLayoutParams.topMargin = (int) UIUtils.dip2Px(context, 55.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZIZ, marginLayoutParams);
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.LIZJ.getLayoutParams();
                    marginLayoutParams2.rightMargin = (int) ((C706770RhA.LJIIIZ(context) / 5) - UIUtils.dip2Px(context, 58.0f));
                    marginLayoutParams2.height = (int) UIUtils.dip2Px(context, 58.0f);
                    marginLayoutParams2.width = (int) UIUtils.dip2Px(context, 148.0f);
                    marginLayoutParams2.rightMargin = (int) ((C706770RhA.LJIIIZ(context) / 5) - UIUtils.dip2Px(context, 46.0f));
                    marginLayoutParams2.topMargin = (int) UIUtils.dip2Px(context, 55.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZJ, marginLayoutParams2);
                    this.LJFF = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._21a_res_0x7f0abc5a);
                    this.LJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._209_res_0x7f0abc55);
                    this.LJII = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.nt__res_0x7f0a5ca7);
                    this.LJIIIIZZ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.m_k);
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.LIZIZ, new ATListenerS250S0000000_16(1));
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.LIZJ, new ATListenerS250S0000000_16(2));
                    this.LIZLLL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._2vo_res_0x7f0abb75);
                    this.LJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._2vp_res_0x7f0abb76);
                    this.LIZIZ.setMax(CameraPositionSearchWaitTime.DEFAULT);
                    this.LIZJ.setMax(CameraPositionSearchWaitTime.DEFAULT);
                    if (IMusicExternalServiceKt.LIZ().LJIIIIZZ().LIZIZ()) {
                        this.LJ.setText(R.string.__res_0x7f115f90);
                    }
                    this.LJIIJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._41k_res_0x7f0ac8ff);
                    this.LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.os__res_0x7f0a62cc);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.xmo);
                    this.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    layoutParams.topMargin = (int) UIUtils.dip2Px(this.LIZ.getContext(), 60.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIIIZ, layoutParams);
                    this.LIZLLL.setVisibility(8);
                    this.LJ.setVisibility(8);
                    this.LJIIJ.setVisibility(0);
                    this.LJIIJJI.setVisibility(8);
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.LJFF.getLayoutParams();
                    marginLayoutParams3.topMargin = (int) UIUtils.dip2Px(this.LIZ.getContext(), 170.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJFF, marginLayoutParams3);
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) this.LJI.getLayoutParams();
                    marginLayoutParams4.topMargin = (int) UIUtils.dip2Px(this.LIZ.getContext(), 170.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJI, marginLayoutParams4);
                    IMusicExternalService iMusicExternalService = (IMusicExternalService) ServiceManagerExt.getOrNull(IMusicExternalService.class);
                    if (iMusicExternalService != null && iMusicExternalService.LJIIIIZZ().enableFontScaleModeInCamera()) {
                        float fFontScale = iMusicExternalService.LJIIIIZZ().fontScale();
                        TextView textView = this.LJIIJ;
                        textView.setTextSize(0, textView.getTextSize() * fFontScale);
                        TextView textView2 = this.LJFF;
                        textView2.setTextSize(0, textView2.getTextSize() * fFontScale);
                        TextView textView3 = this.LJI;
                        textView3.setTextSize(0, textView3.getTextSize() * fFontScale);
                    }
                    this.LIZIZ.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.1CU9
                        @Override // android.view.View.AccessibilityDelegate
                        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                            view.setContentDescription("原声");
                        }
                    });
                    this.LIZJ.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0hi7
                        @Override // android.view.View.AccessibilityDelegate
                        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                            view.setContentDescription("音乐");
                        }
                    });
                }

                @Override // X.AbstractC2260551DTe
                public final AbstractC2260551DTe LIZIZ(boolean z, boolean z2, boolean z3) {
                    boolean z4;
                    float f;
                    if (z && z2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (this.LJIJ) {
                        this.LIZIZ.setEnabled(z4);
                        TextView textView = this.LIZLLL;
                        float f2 = 1.0f;
                        if (z4) {
                            f = 1.0f;
                        } else {
                            f = 0.5f;
                        }
                        textView.setAlpha(f);
                        TextView textView2 = this.LJFF;
                        if (textView2 != null) {
                            if (!z4) {
                                f2 = 0.5f;
                            }
                            textView2.setAlpha(f2);
                        }
                        if (!z4) {
                            this.LIZIZ.setProgress(0);
                        } else if (z3) {
                            this.LIZIZ.setProgress(this.LJIILLIIL);
                            return this;
                        }
                    }
                    return this;
                }

                @Override // X.AbstractC2260551DTe
                public final AbstractC2260551DTe LIZJ(boolean z, boolean z2, boolean z3) {
                    float f;
                    if (this.LJIJ) {
                        this.LIZIZ.setEnabled(z);
                        TextView textView = this.LIZLLL;
                        float f2 = 1.0f;
                        if (z) {
                            f = 1.0f;
                        } else {
                            f = 0.5f;
                        }
                        textView.setAlpha(f);
                        TextView textView2 = this.LJFF;
                        if (!z) {
                            f2 = 0.5f;
                        }
                        textView2.setAlpha(f2);
                        int i = 0;
                        if (!z) {
                            this.LIZIZ.setProgress(0);
                            return this;
                        }
                        int i2 = 100;
                        if (z2 && (i = this.LJIILL) <= 0) {
                            i = 100;
                        }
                        if (!z3 || !z2) {
                            i2 = i;
                        }
                        this.LIZIZ.setProgress(i2);
                    }
                    return this;
                }
            };
        }
        this.G = c2260571DTg;
    }
}
