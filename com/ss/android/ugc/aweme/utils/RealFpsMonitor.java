package com.ss.android.ugc.aweme.utils;

import X.AbstractC2139608Jr;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1262350iqU;
import X.C1263420isD;
import X.C1270150j34;
import X.C1270230j3C;
import X.C1275880jCJ;
import X.C1282220jMX;
import X.C1287700jVN;
import X.C1288630jWs;
import X.C1288660jWv;
import X.C1288820jXB;
import X.C1289510jYI;
import X.C1289540jYL;
import X.C2265801Dfb;
import X.C471560IUl;
import X.C936300aMb;
import X.InterfaceC1288740jX3;
import X.InterfaceC1288750jX4;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Window;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ab.JemallocArenasDecayTime;
import com.ss.android.ugc.aweme.ab.JemallocArenasDirtyDecayMs;
import com.ss.android.ugc.aweme.ab.JemallocArenasLgDirtyMult;
import com.ss.android.ugc.aweme.ab.JemallocArenasMuzzyDecayMs;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.CommitOptSceneAB;
import com.ss.android.ugc.aweme.experiment.FixFpsTracerMemoryLeak;
import com.ss.android.ugc.aweme.experiment.HFreqLooperOpt4AB;
import com.ss.android.ugc.aweme.feedprobe.FeedProbeMonitor;
import com.ss.android.ugc.aweme.fps.DropFrameSettings;
import com.ss.android.ugc.aweme.interfaces.IMemoryMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.settings.ViewInflateTeaSettings;
import com.ss.android.ugc.aweme.spi.IFpsMonitorExtraPropertyInjectService;
import com.ss.android.ugc.aweme.spi.services.FpsMonitorExtraPropertyInjectServiceImpl;
import com.ss.android.ugc.aweme.utils.IFpsMonitorListener;
import com.ss.android.ugc.aweme.utils.RealFpsMonitor;
import com.ss.android.ugc.aweme.utils.SceneFactoryFix;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import dmt.viewpager.DmtViewPager;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes21.dex */
public final class RealFpsMonitor implements FpsMonitor {
    public final String LIZ;
    public final Lazy LIZIZ;
    public boolean LIZJ;
    public final boolean LIZLLL;
    public final C1288630jWs LJ;
    public final C1287700jVN LJFF;
    public boolean LJI;
    public IMemoryMonitor.Type LJII;
    public long LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;
    public long LJIIJJI;
    public InterfaceC1288740jX3 LJIIL;
    public WeakReference<IFpsMonitorListener> LJIILIIL;
    public C936300aMb LJIILJJIL;
    public final C1288660jWv LJIILL;
    public final boolean LJIILLIIL;
    public final Lazy LJIIZILJ;
    public boolean LJIJ;
    public final Set<Integer> LJIJI;
    public boolean LJIJJ;

    @Override // com.ss.android.ugc.aweme.utils.FpsMonitor
    public final void LIZLLL() {
        this.LJ.LJIIIIZZ = PageSessionHandleDelay.DEFAULT;
    }

    @Override // com.ss.android.ugc.aweme.utils.FpsMonitor
    public final void stop() {
        IFpsMonitorListener iFpsMonitorListener;
        IFpsMonitorListener iFpsMonitorListener2;
        C1288660jWv c1288660jWv = this.LJIILL;
        if (c1288660jWv.LIZIZ && C1261510ip8.LJII) {
            C1261570ipE.LJ(C1282220jMX.LJJJJZI, System.currentTimeMillis(), c1288660jWv.LIZ, null);
        }
        if (this.LJII != null) {
            C1262350iqU.LIZIZ().LJ(this.LJII);
            this.LJII = null;
        }
        if (((C471560IUl) ViewInflateTeaSettings.LIZJ.getValue()).LIZ()) {
            ViewInflateTeaSettings.LIZIZ.remove(this.LIZ);
        }
        if (this.LJIIIZ) {
            WeakReference<IFpsMonitorListener> weakReference = this.LJIILIIL;
            if (weakReference != null && (iFpsMonitorListener2 = weakReference.get()) != null) {
                iFpsMonitorListener2.onPreStop(this.LIZ);
            }
            this.LJIIIZ = false;
        }
        if (!this.LJI) {
            Lazy lazy = DropFrameSettings.LIZ;
            return;
        }
        Lazy lazy2 = DropFrameSettings.LIZ;
        String str = this.LIZ;
        if (C1270230j3C.LIZLLL && C1270150j34.LIZIZ(str) && C1270230j3C.LIZ() != null) {
            C1270230j3C.LIZ().stop(str);
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - this.LJIIIIZZ;
        C1288630jWs c1288630jWs = this.LJ;
        c1288630jWs.LIZIZ = jUptimeMillis;
        c1288630jWs.LJ = C1263420isD.LIZ() - jUptimeMillis;
        this.LJ.LJFF = C1263420isD.LIZIZ() - jUptimeMillis;
        C1288630jWs c1288630jWs2 = this.LJ;
        c1288630jWs2.LJI = this.LJIJ;
        String str2 = this.LIZ;
        if (C1270150j34.LIZIZ(str2)) {
            if (C1270230j3C.LIZLLL && C1270230j3C.LIZ() != null) {
                C1270230j3C.LIZLLL = false;
                String value = C1270230j3C.LIZ().LIZ(str2);
                if (!TextUtils.isEmpty(value)) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    c1288630jWs2.LJIIIZ.put("frame_metrics", value);
                } else {
                    C1270230j3C.LIZIZ(c1288630jWs2);
                }
            } else {
                C1270230j3C.LIZIZ(c1288630jWs2);
            }
        }
        WeakReference<IFpsMonitorListener> weakReference2 = this.LJIILIIL;
        if (weakReference2 != null && (iFpsMonitorListener = weakReference2.get()) != null) {
            iFpsMonitorListener.onStop(this.LIZ);
        }
        if (this.LIZJ) {
            String type = this.LIZ;
            Intrinsics.checkNotNullParameter(type, "type");
            C1289540jYL c1289540jYLLIZ = C1289510jYI.LIZ(type);
            Integer numValueOf = Integer.valueOf(C1289510jYI.LIZIZ);
            Intrinsics.checkNotNullParameter(c1289540jYLLIZ, "<this>");
            c1289540jYLLIZ.LIZ(numValueOf, "danmaku_count_on_screen");
        }
        String type2 = this.LIZ;
        Intrinsics.checkNotNullParameter(type2, "type");
        C1289540jYL c1289540jYLRemove = C1289510jYI.LIZ.remove(type2);
        if (c1289540jYLRemove != null) {
            putExtra("scene_info", c1289540jYLRemove);
        }
        this.LJFF.LJFF();
        if (jUptimeMillis > 0) {
            this.LJIIJJI = jUptimeMillis;
        }
        this.LJIIIIZZ = 0L;
        this.LJI = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fa  */
    @Override // com.ss.android.ugc.aweme.utils.FpsMonitor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void start() {
        /*
            Method dump skipped, instructions count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.RealFpsMonitor.start():void");
    }

    @Override // com.ss.android.ugc.aweme.utils.FpsMonitor
    public final RealFpsMonitor LJIIIZ(InterfaceC1288740jX3 interfaceC1288740jX3) {
        this.LJIIL = interfaceC1288740jX3;
        this.LJIILL.getClass();
        return this;
    }

    @Override // com.ss.android.ugc.aweme.utils.FpsMonitor
    public final RealFpsMonitor LIZJ(Function0 bizExtraInjection) {
        Intrinsics.checkNotNullParameter(bizExtraInjection, "bizExtraInjection");
        this.LJ.LJIIJJI = bizExtraInjection;
        return this;
    }

    @Override // com.ss.android.ugc.aweme.utils.FpsMonitor
    public final void LJ(HandyViewPager handyViewPager) {
        C2265801Dfb.LIZ(this.LIZ);
        if (handyViewPager != null) {
            handyViewPager.LJII(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0jWx
                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    if (i != 0) {
                        if (i != 1) {
                            this.a.start();
                            return;
                        } else {
                            RealFpsMonitor realFpsMonitor = this.a;
                            realFpsMonitor.LJIIJJI(realFpsMonitor.LIZ);
                            return;
                        }
                    }
                    this.a.putExtra("ui_type", "viewpager");
                    RealFpsMonitor realFpsMonitor2 = this.a;
                    realFpsMonitor2.LJIIL(realFpsMonitor2.LIZ);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.utils.FpsMonitor
    public final void LJII(long j) {
        ThreadUtils.LIZJ(j, new Runnable() { // from class: X.0jX0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.stop();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.utils.FpsMonitor
    public final void LJIIIIZZ(long j) {
        start();
        ThreadUtils.LIZJ(j, new Runnable() { // from class: X.0jWz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.stop();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.utils.FpsMonitor
    public final void LJIIJ(ViewPager viewPager) {
        C2265801Dfb.LIZ(this.LIZ);
        if (viewPager != null) {
            viewPager.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0jWy
                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    if (i != 0) {
                        if (i != 1) {
                            this.a.start();
                            return;
                        } else {
                            RealFpsMonitor realFpsMonitor = this.a;
                            realFpsMonitor.LJIIJJI(realFpsMonitor.LIZ);
                            return;
                        }
                    }
                    this.a.putExtra("ui_type", "viewpager");
                    RealFpsMonitor realFpsMonitor2 = this.a;
                    realFpsMonitor2.LJIIL(realFpsMonitor2.LIZ);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.utils.FpsMonitor
    public final void LLI(Window window) {
        this.LJFF.LIZLLL(window);
        if (((Boolean) FixFpsTracerMemoryLeak.LIZ.getValue()).booleanValue()) {
            this.LJFF.LIZLLL(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.utils.FpsMonitor
    public final Object getExtra(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C1288630jWs c1288630jWs = this.LJ;
        c1288630jWs.getClass();
        return c1288630jWs.LJIIIZ.get(key);
    }

    @Override // com.ss.android.ugc.aweme.utils.FpsMonitor
    public final FpsMonitor setMonitorListener(IFpsMonitorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIILIIL = new WeakReference<>(listener);
        C1288630jWs c1288630jWs = this.LJ;
        c1288630jWs.getClass();
        c1288630jWs.LJII = new WeakReference<>(listener);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.utils.FpsMonitor
    public final void LIZIZ(final AbstractC2139608Jr abstractC2139608Jr) {
        final IFpsMonitorExtraPropertyInjectService iFpsMonitorExtraPropertyInjectServiceLJIIIZ;
        C2265801Dfb.LIZ(this.LIZ);
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFpsMonitorExtraPropertyInjectService.class, false);
        if (serviceFromMap != null) {
            iFpsMonitorExtraPropertyInjectServiceLJIIIZ = (IFpsMonitorExtraPropertyInjectService) serviceFromMap;
        } else {
            iFpsMonitorExtraPropertyInjectServiceLJIIIZ = FpsMonitorExtraPropertyInjectServiceImpl.LJIIIZ();
        }
        this.LIZJ = true;
        final boolean zEquals = TextUtils.equals(this.LIZ, "homepage_hot");
        if (abstractC2139608Jr != null) {
            abstractC2139608Jr.LJFF(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0jX5
                public long a;
                public int b;
                public boolean c;
                public int d;

                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    super.onPageSelected(i);
                    this.d = i;
                    RealFpsMonitor realFpsMonitor = this.e;
                    if (realFpsMonitor.LJI) {
                        realFpsMonitor.LIZ(Integer.valueOf(i), "select_position");
                    }
                }

                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    if (i != 0) {
                        boolean z = false;
                        if (i != 1) {
                            if (i == 2) {
                                C1263390isA.LIZIZ("stage_drag");
                                C1263390isA.LIZ("stage_settle");
                                C20302414Pj.LIZ("Feed-Scroll");
                                this.e.start();
                                RealFpsMonitor realFpsMonitor = this.e;
                                if (realFpsMonitor.LIZLLL) {
                                    long j = realFpsMonitor.LJIIJJI - realFpsMonitor.LJIIJ;
                                    realFpsMonitor.LJIIJJI = j;
                                    int iLIZIZ = ((((int) j) * C1288880jXH.LIZIZ()) * 16) / 1000;
                                    realFpsMonitor.LJIIJ = iLIZIZ;
                                    Lazy lazy = DropFrameSettings.LIZ;
                                    C1653500t1N.LIZ(iLIZIZ);
                                }
                                RealFpsMonitor realFpsMonitor2 = this.e;
                                if (realFpsMonitor2.LJI) {
                                    if (this.a != 0) {
                                        String type = realFpsMonitor2.LIZ;
                                        long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
                                        Intrinsics.checkNotNullParameter(type, "type");
                                        C1289540jYL c1289540jYLLIZ = C1289510jYI.LIZ(type);
                                        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
                                        Intrinsics.checkNotNullParameter(c1289540jYLLIZ, "<this>");
                                        c1289540jYLLIZ.LIZ(lValueOf, "idle_duration");
                                    }
                                    if (this.c) {
                                        String type2 = this.e.LIZ;
                                        Intrinsics.checkNotNullParameter(type2, "type");
                                        C1289540jYL c1289540jYLLIZ2 = C1289510jYI.LIZ(type2);
                                        Boolean bool = Boolean.TRUE;
                                        Intrinsics.checkNotNullParameter(c1289540jYLLIZ2, "<this>");
                                        c1289540jYLLIZ2.LIZ(bool, "quick_slide");
                                    }
                                }
                                this.c = false;
                            }
                        } else {
                            if (((Number) SceneFactoryFix.LIZ.getValue()).intValue() == 1 && !Intrinsics.areEqual(C2265801Dfb.LIZ, this.e.LIZ)) {
                                C2265801Dfb.LIZ(this.e.LIZ);
                            }
                            this.e.LJIJJ = false;
                            abstractC2139608Jr.getCurrentItem();
                            if (C1263410isC.LIZ().LIZ() && Random.Default.nextFloat() < C1263410isC.LIZ().LIZJ()) {
                                z = true;
                            }
                            C1263390isA.LIZLLL = z;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("checkSampleHit ");
                            sb.append(C1263390isA.LIZLLL);
                            StringBuilderCache.release(sb);
                            C1263390isA.LIZJ = this.e.LIZ;
                            C1263390isA.LIZ("stage_drag");
                            C1263390isA.LIZJ = this.e.LIZ;
                            C1263390isA.LIZ("total_slide");
                            C20302414Pj.LIZ("Feed-Scroll");
                            RealFpsMonitor realFpsMonitor3 = this.e;
                            String str = realFpsMonitor3.LIZ;
                            realFpsMonitor3.start();
                            C1275880jCJ.LIZLLL(str);
                            if (((Boolean) realFpsMonitor3.LIZIZ.getValue()).booleanValue()) {
                                C1288820jXB.LIZ(((Number) JemallocArenasDirtyDecayMs.LIZ.getValue()).intValue(), ((Number) JemallocArenasMuzzyDecayMs.LIZ.getValue()).intValue(), ((Number) JemallocArenasLgDirtyMult.LIZ.getValue()).intValue(), ((Number) JemallocArenasDecayTime.LIZ.getValue()).intValue(), str);
                            }
                            if (this.b == 2) {
                                this.c = true;
                            }
                            CommitOptSceneAB.LIZ(this.e.LIZ);
                        }
                    } else {
                        this.e.putExtra("ui_type", "viewpager");
                        C1263390isA.LIZIZ("stage_settle");
                        C1263390isA.LIZIZ("total_slide");
                        C20302414Pj.LIZIZ("Feed-Scroll");
                        RealFpsMonitor realFpsMonitor4 = this.e;
                        if (realFpsMonitor4.LJI) {
                            realFpsMonitor4.LJI(iFpsMonitorExtraPropertyInjectServiceLJIIIZ.LIZIZ());
                        }
                        RealFpsMonitor realFpsMonitor5 = this.e;
                        realFpsMonitor5.LJIIL(realFpsMonitor5.LIZ);
                        if (zEquals) {
                            String str2 = this.e.LIZ;
                            if (C2377771Hvo.LIZJ(str2) && C1288800jX9.LIZ().LIZ()) {
                                C2377771Hvo.LIZIZ(str2);
                            }
                        }
                        this.a = System.currentTimeMillis();
                        Lazy lazy2 = CommitOptSceneAB.LIZIZ;
                        if (((C685602fD) lazy2.getValue()).LIZJ()) {
                            C978530bSi c978530bSi = C978530bSi.LIZ;
                            RunnableC685702fE runnableC685702fE = CommitOptSceneAB.LIZLLL;
                            c978530bSi.getClass();
                            C978530bSi.LIZ(runnableC685702fE);
                            C978530bSi.LIZIZ(runnableC685702fE, ((C685602fD) lazy2.getValue()).LIZIZ());
                        }
                    }
                    this.b = i;
                }

                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                    InterfaceC1288740jX3 interfaceC1288740jX3;
                    IFpsMonitorListener iFpsMonitorListener;
                    boolean z;
                    super.onPageScrolled(i, f, i2);
                    RealFpsMonitor realFpsMonitor = this.e;
                    if (!realFpsMonitor.LJIJJ) {
                        realFpsMonitor.LJIJJ = true;
                        if (!realFpsMonitor.LJIIIZ) {
                            realFpsMonitor.LJIIIZ = true;
                            WeakReference<IFpsMonitorListener> weakReference = realFpsMonitor.LJIILIIL;
                            if (weakReference != null && (iFpsMonitorListener = weakReference.get()) != null) {
                                String str = this.e.LIZ;
                                if (i >= this.d) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                iFpsMonitorListener.onPreStart(str, z);
                            }
                        }
                        if (zEquals) {
                            String str2 = this.e.LIZ;
                            if (C667602cJ.LIZ() && C1288800jX9.LIZ().LIZ() && C2377771Hvo.LIZ(str2, C1288800jX9.LIZ().LIZLLL(), 1, C1288800jX9.LIZ().LJFF(), C1288800jX9.LIZ().LJI(), C1288800jX9.LIZ().LJII(), C1288800jX9.LIZ().LJIIIIZZ(), C1288800jX9.LIZ().LIZIZ(), C1288800jX9.LIZ().LIZJ(), C1288800jX9.LIZ().LJ())) {
                                return;
                            }
                        }
                        InterfaceC1288740jX3 interfaceC1288740jX32 = this.e.LJIIL;
                        if (((interfaceC1288740jX32 != null && interfaceC1288740jX32.LIZ(1)) || ((interfaceC1288740jX3 = this.e.LJIIL) != null && interfaceC1288740jX3.LIZ(0))) && C667602cJ.LIZ() && C1288810jXA.LIZ().LIZ()) {
                            C2377771Hvo.LIZ("live_preview", C1288810jXA.LIZ().LIZLLL(), C1288810jXA.LIZ().LJFF(), C1288810jXA.LIZ().LJI(), C1288810jXA.LIZ().LJII(), C1288810jXA.LIZ().LJIIIIZZ(), C1288810jXA.LIZ().LJIIIZ(), C1288810jXA.LIZ().LIZIZ(), C1288810jXA.LIZ().LIZJ(), C1288810jXA.LIZ().LJ());
                        }
                    }
                }
            });
        }
        Lazy lazy = FeedProbeMonitor.LIZ;
        HFreqLooperOpt4AB.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.utils.FpsMonitor
    public final RealFpsMonitor LJI(Map map) {
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                this.LJ.LIZIZ(entry.getValue(), (String) entry.getKey());
            }
        }
        return this;
    }

    public final void LJIIL(String str) {
        stop();
        C1275880jCJ.LIZIZ(str);
        if (!((Boolean) this.LIZIZ.getValue()).booleanValue()) {
            return;
        }
        C1288820jXB.LIZ(C1288820jXB.LIZIZ, C1288820jXB.LIZJ, C1288820jXB.LIZLLL, C1288820jXB.LJ, str);
    }

    @Override // com.ss.android.ugc.aweme.utils.FpsMonitor
    public final void startRecyclerView(RecyclerView recyclerView) {
        if (!TextUtils.equals(this.LIZ, "user_profile") && !TextUtils.equals(this.LIZ, "single_column")) {
            C2265801Dfb.LIZ(this.LIZ);
        }
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0jX6
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    if (i != 0) {
                        if (i != 1) {
                            this.a.start();
                            return;
                        }
                        if (((Number) SceneFactoryFix.LIZ.getValue()).intValue() == 1 && !Intrinsics.areEqual(C2265801Dfb.LIZ, this.a.LIZ)) {
                            C2265801Dfb.LIZ(this.a.LIZ);
                        }
                        RealFpsMonitor realFpsMonitor = this.a;
                        realFpsMonitor.LJIIJJI(realFpsMonitor.LIZ);
                        CommitOptSceneAB.LIZ(this.a.LIZ);
                        return;
                    }
                    this.a.putExtra("ui_type", "recyclerview");
                    RealFpsMonitor realFpsMonitor2 = this.a;
                    realFpsMonitor2.LJIIL(realFpsMonitor2.LIZ);
                    Lazy lazy = CommitOptSceneAB.LIZIZ;
                    if (!((C685602fD) lazy.getValue()).LIZJ()) {
                        return;
                    }
                    C978530bSi c978530bSi = C978530bSi.LIZ;
                    RunnableC685702fE runnableC685702fE = CommitOptSceneAB.LIZLLL;
                    c978530bSi.getClass();
                    C978530bSi.LIZ(runnableC685702fE);
                    C978530bSi.LIZIZ(runnableC685702fE, ((C685602fD) lazy.getValue()).LIZIZ());
                }
            });
        }
    }

    public final void LJIIJJI(String str) {
        start();
        C1275880jCJ.LIZLLL(str);
        if (!((Boolean) this.LIZIZ.getValue()).booleanValue()) {
            return;
        }
        C1288820jXB.LIZ(((Number) JemallocArenasDirtyDecayMs.LIZ.getValue()).intValue(), ((Number) JemallocArenasMuzzyDecayMs.LIZ.getValue()).intValue(), ((Number) JemallocArenasLgDirtyMult.LIZ.getValue()).intValue(), ((Number) JemallocArenasDecayTime.LIZ.getValue()).intValue(), str);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RealFpsMonitor(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r5.<init>()
            r5.LIZ = r6
            r0 = 1411(0x583, float:1.977E-42)
            kotlin.jvm.internal.AFLambdaS325S0000000_27 r0 = kotlin.jvm.internal.AFLambdaS325S0000000_27.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS325S0000000_27 r0 = (kotlin.jvm.internal.AFLambdaS325S0000000_27) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            r5.LIZIZ = r0
            X.0jWv r0 = new X.0jWv
            r0.<init>(r6)
            r5.LJIILL = r0
            com.ss.android.ugc.aweme.utils.RealFpsMonitor$isDowngradeScene$2 r0 = new com.ss.android.ugc.aweme.utils.RealFpsMonitor$isDowngradeScene$2
            r0.<init>()
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            r5.LJIIZILJ = r0
            boolean r0 = X.C1288880jXH.LIZLLL()
            r4 = 0
            r1 = 1
            if (r0 == 0) goto La9
            java.lang.String r0 = X.C1288880jXH.LIZJ()
            boolean r0 = android.text.TextUtils.equals(r6, r0)
            if (r0 == 0) goto La9
            r0 = 1
        L3d:
            r5.LIZLLL = r0
            boolean r0 = com.ss.android.ugc.aweme.fps.DropFrameForceCollectSettings.LIZ(r6)
            if (r0 != 0) goto La7
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.fps.DropFrameSettings.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto La7
            r3 = 0
        L54:
            r5.LJIILLIIL = r3
            X.0jWs r0 = new X.0jWs
            r0.<init>(r6)
            r5.LJ = r0
            X.0jVN r2 = new X.0jVN
            if (r3 != 0) goto L73
            com.ss.android.ugc.aweme.fps.AppLaunchFpsReportHelp r0 = com.ss.android.ugc.aweme.fps.AppLaunchFpsReportHelp.LIZ
            java.lang.String r0 = "system_launch"
            boolean r0 = android.text.TextUtils.equals(r0, r6)
            if (r0 != 0) goto L73
            java.lang.String r0 = "system_launch_first_feed"
            boolean r0 = android.text.TextUtils.equals(r0, r6)
            if (r0 == 0) goto L74
        L73:
            r4 = 1
        L74:
            r0 = 0
            r2.<init>(r6, r4, r0)
            r5.LJFF = r2
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.FpsSlardarReportAB.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.LJIILLIIL = r0
            X.0jWr r0 = new X.0jWr
            r0.<init>()
            r2.LIZLLL = r0
            X.0jWt r0 = new X.0jWt
            r0.<init>()
            r2.LJ = r0
            X.0jYJ r0 = X.C1289520jYJ.LIZ
            r0.LIZ()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.fps.DropFrameSettings.LIZ
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r5.LJIJI = r0
            r5.LJIJJ = r1
            return
        La7:
            r3 = 1
            goto L54
        La9:
            r0 = 0
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.RealFpsMonitor.<init>(java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.utils.FpsMonitor
    public final RealFpsMonitor LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LJ.LIZIZ(obj, key);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.utils.FpsMonitor
    public final void LJFF(final DmtViewPager dmtViewPager, final InterfaceC1288750jX4 tabNameGetter) {
        Intrinsics.checkNotNullParameter(tabNameGetter, "tabNameGetter");
        C2265801Dfb.LIZ(this.LIZ);
        if (dmtViewPager != null) {
            dmtViewPager.LIZJ(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0jWu
                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    if (i != 0) {
                        if (i != 1) {
                            this.a.start();
                            return;
                        } else {
                            RealFpsMonitor realFpsMonitor = this.a;
                            realFpsMonitor.LJIIJJI(realFpsMonitor.LIZ);
                            return;
                        }
                    }
                    this.a.putExtra("ui_type", "viewpager");
                    this.a.putExtra("horizontal_slide_tab_name", tabNameGetter.LIZ(dmtViewPager.getCurrentItem()));
                    if (!this.a.LJIJI.contains(Integer.valueOf(dmtViewPager.getCurrentItem()))) {
                        this.a.putExtra("is_first_horizontal_slide", Boolean.TRUE);
                        this.a.LJIJI.add(Integer.valueOf(dmtViewPager.getCurrentItem()));
                    }
                    RealFpsMonitor realFpsMonitor2 = this.a;
                    realFpsMonitor2.LJIIL(realFpsMonitor2.LIZ);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.utils.FpsMonitor
    public final FpsMonitor putExtra(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        C1288630jWs c1288630jWs = this.LJ;
        c1288630jWs.getClass();
        c1288630jWs.LJIIIZ.put(key, value);
        this.LJIILL.getClass();
        if ("current_video".equals(key)) {
            ((HashMap) C1288660jWv.LIZJ).put("cvt", String.valueOf(value));
        } else {
            if ("pre_video".equals(key)) {
                ((HashMap) C1288660jWv.LIZJ).put("pvt", String.valueOf(value));
                return this;
            }
            if ("next_video".equals(key)) {
                ((HashMap) C1288660jWv.LIZJ).put("nvt", String.valueOf(value));
                return this;
            }
        }
        return this;
    }
}
