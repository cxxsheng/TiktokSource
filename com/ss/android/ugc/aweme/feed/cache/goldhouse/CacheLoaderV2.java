package com.ss.android.ugc.aweme.feed.cache.goldhouse;

import O.O;
import X.C13RX;
import X.C13S7;
import X.C13U1;
import X.C13WO;
import X.C13WP;
import X.C13WT;
import X.C19873412iX;
import X.C20058113Tk;
import X.C20123313hk;
import X.C20191913so;
import X.InterfaceC19892912lg;
import X.InterfaceC20188013sB;
import X.InterfaceC20188313sE;
import Y.AConsumerS127S0100000_40;
import Y.AObjectS92S0200000_40;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.CacheLoaderV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.aweme.video.preload.model.PreloadTaskInfo;
import com.ss.android.ugc.playerkit.model.ExCacheDir;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class CacheLoaderV2 implements InterfaceC20188313sE {
    public final List<C13WP> LIZ;
    public final List<C13WP> LIZIZ;
    public final List<C13WP> LIZJ;
    public final List<String> LIZLLL;
    public final AtomicBoolean LJ;
    public final AtomicBoolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;
    public long LJIIJ;
    public final C13WT LJIIJJI;
    public final C19873412iX LJIIL;
    public final Lazy LJIILIIL;

    @Override // X.InterfaceC20188313sE
    public final void LIZJ(int i) {
    }

    @Override // X.InterfaceC20188313sE
    public final void LIZLLL(boolean z) {
    }

    @Override // X.InterfaceC20188313sE
    public final boolean LJ() {
        return false;
    }

    @Override // X.InterfaceC20188313sE
    public final void LJFF(boolean z, boolean z2) {
    }

    @Override // X.InterfaceC20188313sE
    public final boolean LJI() {
        return true;
    }

    @Override // X.InterfaceC20188313sE
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC20188313sE
    public final void LJIIIZ(boolean z) {
    }

    @Override // X.InterfaceC20188313sE
    public final void LJIIJ(int i) {
    }

    @Override // X.InterfaceC20188313sE
    public final void LJIIJJI() {
    }

    @Override // X.InterfaceC20188313sE
    public final boolean LJIIL() {
        return false;
    }

    @Override // X.InterfaceC20188313sE
    public final void LJIILIIL() {
    }

    @Override // X.InterfaceC20188313sE
    public final int LJIILJJIL() {
        return -1;
    }

    @Override // X.InterfaceC20188313sE
    public final void LJIILLIIL() {
    }

    @Override // X.InterfaceC20188313sE
    public final int LJIJI() {
        return 0;
    }

    @Override // X.InterfaceC20188313sE
    public final void LJIJJ() {
    }

    @Override // X.InterfaceC20188313sE
    public final void LJIJJLI(boolean z) {
    }

    @Override // X.InterfaceC20188313sE
    public final void LJJ() {
    }

    @Override // X.InterfaceC20188313sE
    public final void LJJI() {
    }

    @Override // X.InterfaceC20188313sE
    public final boolean LJJIFFI() {
        return false;
    }

    @Override // X.InterfaceC20188313sE
    public final boolean LJJII() {
        return false;
    }

    @Override // X.InterfaceC20188313sE
    public final void LJJIII() {
    }

    @Override // X.InterfaceC20188313sE
    public final void LJJIIJZLJL(String str, String str2) {
    }

    @Override // X.InterfaceC20188313sE
    public final long getCacheSize() {
        return 0L;
    }

    @Override // X.InterfaceC20188313sE
    public final String getUpdateTime() {
        return "";
    }

    @Override // X.InterfaceC20188313sE
    public final void onRenderFirstFrame() {
    }

    @Override // X.InterfaceC20188313sE
    public final InterfaceC19892912lg LJJIIZ() {
        if (this.LJI) {
            return (InterfaceC19892912lg) this.LJIILIIL.getValue();
        }
        return this.LJIIL;
    }

    @Override // X.InterfaceC20188313sE
    public final synchronized void init() {
        LJJIJ();
        this.LJI = true;
    }

    @Override // X.InterfaceC20188313sE
    public final void LIZ() {
        if (!this.LJI) {
            return;
        }
        Observable.create(new ObservableOnSubscribe() { // from class: X.02gC
            public final /* synthetic */ int LIZIZ = 3;

            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Object> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.LIZ.LJJIJIL(this.LIZIZ);
            }
        }).subscribeOn(Schedulers.io()).subscribe();
    }

    @Override // X.InterfaceC20188313sE
    public final int LJII() {
        int size = this.LIZ.size();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getReadyReleaseVideoCnt:");
        sb.append(size);
        C13WO.LIZ(StringBuilderCache.release(sb));
        return size;
    }

    @Override // X.InterfaceC20188313sE
    public final long LJIJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLastReleaseTimeStamp:");
        sb.append(this.LJIIJ);
        C13WO.LIZ(StringBuilderCache.release(sb));
        return this.LJIIJ;
    }

    public final void LJJIJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initPreloadTime bgPreload:");
        ABConfig.LIZ.getClass();
        sb.append(((Boolean) ABConfig.LJIIJ.getValue()).booleanValue());
        C13WO.LIZ(StringBuilderCache.release(sb));
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS127S0100000_40((Function1) new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.CacheLoaderV2$initBgPreloadTime$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                if (bool.booleanValue()) {
                    ((InterfaceC19892912lg) this.this$0.LJIILIIL.getValue()).LIZ();
                    final CacheLoaderV2 cacheLoaderV2 = this.this$0;
                    Observable.create(new ObservableOnSubscribe() { // from class: X.02g8
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(ObservableEmitter<Object> it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            cacheLoaderV2.getClass();
                            CacheLoaderV2 cacheLoaderV22 = cacheLoaderV2;
                            if (!cacheLoaderV22.LJII || !cacheLoaderV22.LJIIIZ) {
                                cacheLoaderV22.LJJIJIIJI(true);
                            }
                            ABConfig.LIZ.getClass();
                            if (((Boolean) ABConfig.LJIIJ.getValue()).booleanValue()) {
                                long jCurrentTimeMillis = (System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ) / 60000;
                                Lazy lazy = ABConfig.LJIILJJIL;
                                if (jCurrentTimeMillis >= ((Number) lazy.getValue()).intValue()) {
                                    cacheLoaderV2.LJJIJIL(1);
                                    return;
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("on bg, cache time limit ");
                                sb2.append(((Number) lazy.getValue()).intValue());
                                sb2.append("min, not ok, return");
                                C13WO.LIZ(StringBuilderCache.release(sb2));
                            }
                        }
                    }).subscribeOn(Schedulers.io()).subscribe();
                }
                return Unit.INSTANCE;
            }
        }, 20));
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.12iX] */
    public CacheLoaderV2() {
        List<C13WP> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        this.LIZ = listSynchronizedList;
        List<C13WP> listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList2, "synchronizedList(...)");
        this.LIZIZ = listSynchronizedList2;
        List<C13WP> listSynchronizedList3 = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList3, "synchronizedList(...)");
        this.LIZJ = listSynchronizedList3;
        List<String> listSynchronizedList4 = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList4, "synchronizedList(...)");
        this.LIZLLL = listSynchronizedList4;
        this.LJ = new AtomicBoolean(false);
        this.LJFF = new AtomicBoolean(false);
        this.LJIIJ = -1L;
        this.LJIIJJI = new C13WT(this);
        this.LJIIL = new InterfaceC19892912lg() { // from class: X.12iX
            @Override // X.InterfaceC19892912lg
            public final void LIZ() {
            }

            @Override // X.InterfaceC19892912lg
            public final void LIZJ(long j, String str, boolean z) {
            }

            @Override // X.InterfaceC19892912lg
            public final QArchLiveData<Boolean> LIZLLL() {
                return null;
            }

            @Override // X.InterfaceC19892912lg
            public final boolean LJ() {
                return false;
            }

            @Override // X.InterfaceC19892912lg
            public final void LJI() {
            }

            @Override // X.InterfaceC19892912lg
            public final void LJII(String str, boolean z, boolean z2) {
            }

            @Override // X.InterfaceC19892912lg
            public final void onPlayPrepare(String str) {
            }

            @Override // X.InterfaceC19892912lg
            public final void onRenderFirstFrame(String str) {
            }

            @Override // X.InterfaceC19892912lg
            public final void reset(String str) {
            }

            @Override // X.InterfaceC19892912lg
            public final void LJIIIIZZ(InterfaceC20134313jW listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // X.InterfaceC19892912lg
            public final void LIZIZ(int i, int i2, Aweme aweme, Aweme aweme2) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
            }
        };
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS338S0000000_40.get$arr$(344));
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJIL() {
        /*
            Method dump skipped, instructions count: 652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cache.goldhouse.CacheLoaderV2.LJJIJIIJIL():void");
    }

    @Override // X.InterfaceC20188313sE
    public final boolean LJIL(String str) {
        if (!this.LJI || str == null) {
            return false;
        }
        return this.LIZLLL.contains(str);
    }

    public final synchronized void LJJIJIIJI(boolean z) {
        if (!this.LJII) {
            DataManager dataManager = DataManager.LIZ;
            DataManager.LIZ();
            LJJIJIIJIL();
            this.LJII = true;
        }
        if (z && !this.LJIIIZ && AppMonitor.INSTANCE.isAppBackground()) {
            C13WO.LIZ("cleanNeedRemoveCache");
            if (this.LIZJ.size() > 0) {
                String str = DataManagerV2.LIZ;
                DataManagerV2.LIZ(this.LIZJ);
            }
            this.LJIIIZ = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZI(X.C0UZY r19) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cache.goldhouse.CacheLoaderV2.LJJIIZI(X.0UZY):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIJIL(final int r20) {
        /*
            Method dump skipped, instructions count: 796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cache.goldhouse.CacheLoaderV2.LJJIJIL(int):boolean");
    }

    @Override // X.InterfaceC20188313sE
    public final void LJIILL(FragmentActivity lifecycleOwner, InterfaceC20188013sB offlineModeCacheListener) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(offlineModeCacheListener, "offlineModeCacheListener");
    }

    public static C13WP LJJIJL(String str, List list) {
        Object next;
        if (str != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (str.equals(((C13WP) next).LIZIZ)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C13WP c13wp = (C13WP) next;
            if (c13wp != null) {
                list.remove(c13wp);
                return c13wp;
            }
        }
        return null;
    }

    @Override // X.InterfaceC20188313sE
    public final void LJIIZILJ(LifecycleOwner lifecycleOwner, C20191913so houseOpenListener) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(houseOpenListener, "houseOpenListener");
        QArchLiveData<Boolean> qArchLiveDataLIZLLL = ((InterfaceC19892912lg) this.LJIILIIL.getValue()).LIZLLL();
        if (qArchLiveDataLIZLLL != null) {
            qArchLiveDataLIZLLL.observe(lifecycleOwner, new AObjectS92S0200000_40(this, houseOpenListener, 6), false);
        }
    }

    public final void LIZIZ(int i, List list) {
        if (C20058113Tk.LJIIIZ() && this.LJFF.compareAndSet(false, true)) {
            C20123313hk.LJII("开始进行黄金屋缓存视频", i);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C13WP c13wp = (C13WP) it.next();
                if (c13wp.LIZLLL == 0) {
                    c13wp.LIZLLL = 1;
                    SimVideoUrlModel simVideoUrlModelLIZJ = C13S7.LIZJ(null, c13wp.LIZ);
                    if (simVideoUrlModelLIZJ != null) {
                        simVideoUrlModelLIZJ.setSubTag("golden_house");
                    }
                    this.LJIIJJI.LIZ = i;
                    IVideoPreloadManager iVideoPreloadManagerLIZ = C13U1.LIZ();
                    PreloadTaskInfo.Priority priority = PreloadTaskInfo.Priority.PRELOAD_TASK_PRIORITY_LOW;
                    ExCacheDir exCacheDir = ExCacheDir.GHouse;
                    String strC = O.C("golden_house.", simVideoUrlModelLIZJ.getSourceId());
                    Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
                    iVideoPreloadManagerLIZ.LIZIZ(simVideoUrlModelLIZJ, new PreloadTaskInfo(Long.MAX_VALUE, priority, new C13RX(exCacheDir, strC), this.LJIIJJI));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    @Override // X.InterfaceC20188313sE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ(int r12, com.ss.android.ugc.aweme.feed.model.Aweme r13) {
        /*
            r11 = this;
            boolean r0 = r11.LJI
            if (r0 != 0) goto L5
            return
        L5:
            if (r13 == 0) goto Lf8
            java.lang.String r0 = r13.getAid()
        Lb:
            r11.LJIIIIZZ = r0
            r2 = 5
            if (r12 <= r2) goto L5e
            com.ss.android.ugc.aweme.networkopt.NetworkDancer r0 = com.ss.android.ugc.aweme.networkopt.NetworkDancer.LIZIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.LJII
            if (r0 != 0) goto L2e
            com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig r0 = com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig.LIZ
            r0.getClass()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig.LJIIZILJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L5e
        L2e:
            com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig r0 = com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig.LIZ
            r0.getClass()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig.LIZJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            int r0 = com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig.LIZIZ()
            int r0 = r0 * 3
            int r0 = r12 % r0
            if (r1 != r0) goto L5e
            X.02gA r0 = new X.02gA
            r0.<init>()
            io.reactivex.Observable r1 = io.reactivex.Observable.create(r0)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r0 = r1.subscribeOn(r0)
            r0.subscribe()
        L5d:
            return
        L5e:
            com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig r0 = com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig.LIZ
            r0.getClass()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig.LJJJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 1
            if (r1 != r0) goto L5d
            kotlin.Lazy r4 = com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig.LJJIJL
            java.lang.Object r0 = r4.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r3 = 0
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L5d
            if (r12 <= r2) goto L5d
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig.LIZJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            int r0 = com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig.LIZIZ()
            int r0 = r0 * 3
            int r12 = r12 % r0
            if (r1 != r12) goto L5d
            X.02Dy r0 = X.C595902Dy.LIZ
            r0.getClass()
            X.12rW r0 = com.ss.android.portrait.api.PortraitCenterService.LJIIJ
            r0.getClass()
            com.ss.android.portrait.api.PortraitCenterService r5 = X.C19929112rW.LIZ()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig.LJJIJIL
            java.lang.Object r7 = r0.getValue()
            java.lang.String r7 = (java.lang.String) r7
            r8 = -1082130432(0xffffffffbf800000, float:-1.0)
            r5.getClass()
            com.ss.android.portrait.api.PortraitType r9 = com.ss.android.portrait.api.PortraitType.USER
            java.lang.String r6 = "default"
            r10 = 0
            float r2 = r5.LJII(r6, r7, r8, r9, r10)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getGoldHouseReleaseFailPortrait portrait="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C13WO.LIZ(r0)
            int r0 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r0 <= 0) goto L5d
            java.lang.Object r0 = r4.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L5d
            X.02gB r0 = new X.02gB
            r0.<init>()
            io.reactivex.Observable r1 = io.reactivex.Observable.create(r0)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r0 = r1.subscribeOn(r0)
            r0.subscribe()
            return
        Lf8:
            r0 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cache.goldhouse.CacheLoaderV2.LJJIIJ(int, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
