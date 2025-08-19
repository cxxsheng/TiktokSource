package com.ss.ugc.android.cachalot.common.async.pipeline;

import X.C1EKV;
import X.C2291491Efw;
import X.C2295531EmS;
import X.C2295551EmU;
import X.C2295571EmW;
import X.C2295631Emc;
import X.C892570YtA;
import X.InterfaceC2295451EmK;
import X.InterfaceC2295641Emd;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.search.cachalot.CachalotEventServiceImpl;
import com.ss.android.ugc.aweme.search.performance.async.business.AsyncGlobalConfigImpl;
import com.ss.ugc.android.cachalot.api.TaskInfo;
import com.ss.ugc.android.cachalot.api.Trigger;
import com.ss.ugc.android.cachalot.common.async.controller.IndividualBindConfig;
import com.ss.ugc.android.cachalot.common.async.core.AsyncCacheExtension;
import com.ss.ugc.android.cachalot.common.async.core.AsyncGlobalConfigProvider;
import com.ss.ugc.android.cachalot.common.async.tasks.MainThreadCheckTask;
import com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig;
import com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy;
import com.ss.ugc.android.cachalot.core.async.IPreloadResultListener;
import com.ss.ugc.android.cachalot.core.async.Mode;
import com.ss.ugc.android.cachalot.core.async.PreloadTrigger;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.monitor.CachalotEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS133S0201000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS91S0100100_49;
import kotlin.jvm.internal.ALambdaS985S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class AsyncBindManager<T> implements PreloadTrigger {
    public static final /* synthetic */ int LJJ = 0;
    public final C2295551EmU<T> LIZ;
    public final C2295571EmW LIZIZ;
    public final RecyclerView LIZJ;
    public final ExecutorService LIZLLL;
    public final Function4<RecyclerView.ViewHolder, Integer, T, Boolean, Unit> LJ;
    public final InterfaceC2295641Emd LJFF;
    public IAsyncPrefetchStrategy LJI;
    public final Function3<String, Integer, T, C892570YtA> LJII;
    public final AsyncCacheExtension<T> LJIIIIZZ;
    public final AsyncGlobalConfigProvider LJIIIZ;
    public final IPreloadResultListener LJIIJ;
    public boolean LJIIJJI;
    public InterfaceC2295451EmK LJIIL;
    public boolean LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public final C2295531EmS<RecyclerView.ViewHolder> LJIILLIIL;
    public final Lazy LJIIZILJ;
    public int LJIJ;
    public Long LJIJI;
    public final ArrayList<SerialPreloader> LJIJJ;
    public final AsyncBindManager$onScrollListener$1 LJIJJLI;
    public final boolean LJIL;

    public final boolean LIZ() {
        CachalotAsyncConfig<T> cachalotAsyncConfig = this.LIZ.LIZ;
        boolean z = false;
        if (cachalotAsyncConfig.LJII && this.LJIILIIL) {
            return false;
        }
        if (cachalotAsyncConfig.LJFF > 0.0f) {
            z = true;
            if (this.LJIILL < 0) {
                this.LJIILL = (int) (this.LIZJ.getHeight() * this.LIZ.LIZ.LJFF);
            }
        }
        return z;
    }

    public final boolean LIZIZ() {
        CachalotAsyncConfig<T> cachalotAsyncConfig = this.LIZ.LIZ;
        boolean z = false;
        if (cachalotAsyncConfig.LJI && this.LJIILIIL) {
            return false;
        }
        if (cachalotAsyncConfig.LJ > 0.0f && LIZJ()) {
            z = true;
            if (this.LJIILJJIL < 0) {
                this.LJIILJJIL = (int) (this.LIZJ.getHeight() * this.LIZ.LIZ.LJ);
            }
        }
        return z;
    }

    public final boolean LIZJ() {
        if (this.LJIJ != 0) {
            return false;
        }
        if (!this.LJIJJ.isEmpty()) {
            ArrayList<SerialPreloader> arrayList = this.LJIJJ;
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator<SerialPreloader> it = arrayList.iterator();
                while (it.hasNext()) {
                    SerialPreloader next = it.next();
                    if (next.LJIIIIZZ && !next.LJII) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final void LJFF(int i, RecyclerView.ViewHolder viewHolder) {
        String strValueOf;
        Mode mode;
        CachalotEvent.IService iServiceLJ = CachalotEventServiceImpl.LJ();
        if (iServiceLJ != null && iServiceLJ.LIZIZ(viewHolder)) {
            T tLJFF = this.LJFF.LJFF(i);
            Object adapter = this.LIZJ.getAdapter();
            int itemViewType = viewHolder.getItemViewType();
            if (!(adapter instanceof C1EKV) || !(tLJFF instanceof FeedStructModel) || (strValueOf = ((C1EKV) adapter).LJJ((FeedStructModel) tLJFF)) == null) {
                strValueOf = String.valueOf(itemViewType);
            }
            C892570YtA c892570YtA = (C892570YtA) this.LJII.invoke(strValueOf, Integer.valueOf(i), tLJFF);
            if (c892570YtA != null) {
                mode = c892570YtA.LIZIZ;
            } else {
                mode = null;
            }
            if (mode != Mode.ON_ASYNC_THREAD) {
                return;
            }
            ((ExecutorService) this.LJIIZILJ.getValue()).submit(new MainThreadCheckTask(new ALambdaS133S0201000_49((AsyncBindManager) this, (AsyncBindManager<Object>) i, (int) viewHolder, (RecyclerView.ViewHolder) 5), null, 14));
        }
    }

    public AsyncBindManager(C2295551EmU<T> config, C2295571EmW c2295571EmW) {
        AsyncGlobalConfigProvider asyncGlobalConfigProviderLIZIZ;
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = c2295571EmW;
        RecyclerView recyclerView = config.LIZIZ;
        this.LIZJ = recyclerView;
        ExecutorService executorService = config.LIZJ;
        this.LIZLLL = executorService;
        this.LJ = config.LIZLLL;
        InterfaceC2295641Emd<T> interfaceC2295641Emd = config.LJ;
        this.LJFF = interfaceC2295641Emd;
        IAsyncPrefetchStrategy iAsyncPrefetchStrategy = config.LJII;
        this.LJI = iAsyncPrefetchStrategy;
        this.LJII = config.LJFF;
        AsyncCacheExtension<T> asyncCacheExtension = new AsyncCacheExtension<>(recyclerView, interfaceC2295641Emd, new ALambdaS880S0100000_49(this, 271), iAsyncPrefetchStrategy, new ALambdaS985S0100000_49(this, 20));
        this.LJIIIIZZ = asyncCacheExtension;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(AsyncGlobalConfigProvider.class, false);
        if (serviceFromMap != null) {
            asyncGlobalConfigProviderLIZIZ = (AsyncGlobalConfigProvider) serviceFromMap;
        } else {
            asyncGlobalConfigProviderLIZIZ = AsyncGlobalConfigImpl.LIZIZ();
        }
        this.LJIIIZ = asyncGlobalConfigProviderLIZIZ;
        IPreloadResultListener iPreloadResultListener = config.LJIIIIZZ;
        this.LJIIJ = iPreloadResultListener;
        this.LJIIJJI = true;
        this.LJIILJJIL = -1;
        this.LJIILL = -1;
        this.LJIILLIIL = new C2295531EmS<>(new C2295631Emc(config.LJI, executorService, "async bind"));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(754));
        this.LJIJJ = new ArrayList<>();
        AsyncBindManager$onScrollListener$1 asyncBindManager$onScrollListener$1 = new AsyncBindManager$onScrollListener$1(this);
        this.LJIJJLI = asyncBindManager$onScrollListener$1;
        this.LJIL = config.LJIIIZ;
        recyclerView.setViewCacheExtension(asyncCacheExtension);
        recyclerView.setTag(2147483395, asyncCacheExtension);
        recyclerView.addOnScrollListener(asyncBindManager$onScrollListener$1);
        asyncCacheExtension.LJIIIIZZ = iPreloadResultListener;
    }

    @Override // com.ss.ugc.android.cachalot.core.async.PreloadTrigger
    public final void onTrigger(final Trigger trigger, final Queue<Integer> preloadQ, boolean z) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(preloadQ, "preloadQ");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJIJI = Long.valueOf(jCurrentTimeMillis);
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager$onTrigger$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                if (!preloadQ.isEmpty()) {
                    long j = jCurrentTimeMillis;
                    Long l = this.LJIJI;
                    if (l != null && j == l.longValue()) {
                        this.LJIIIIZZ.LIZIZ(preloadQ);
                        AsyncBindManager<T> asyncBindManager = this;
                        SerialPreloader serialPreloader = new SerialPreloader(asyncBindManager, preloadQ, new ALambdaS91S0100100_49(asyncBindManager, (AsyncBindManager<Object>) jCurrentTimeMillis, 5), false, trigger, false, new ALambdaS880S0100000_49(this, 275), 40);
                        serialPreloader.LIZ();
                        this.LJIJJ.add(serialPreloader);
                    }
                }
                return Unit.INSTANCE;
            }
        };
        long jLIZJ = this.LJI.LIZJ();
        if (jLIZJ > 0) {
            MapModeKtxKt.runOnUiThread(this, jLIZJ, function0);
        } else {
            function0.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C898800Z7r LJ(final int r32, final com.ss.ugc.android.cachalot.common.async.controller.IndividualBindConfig r33, com.ss.ugc.android.cachalot.api.Trigger r34) {
        /*
            Method dump skipped, instructions count: 888
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager.LJ(int, com.ss.ugc.android.cachalot.common.async.controller.IndividualBindConfig, com.ss.ugc.android.cachalot.api.Trigger):X.0Z7r");
    }

    public final boolean LIZLLL(int i, IndividualBindConfig individualBindConfig, TaskInfo taskInfo, boolean z, boolean z2) {
        if (z && !this.LJFF.LJJIJLIJ(i)) {
            taskInfo.LJIIIZ = "[preBind] position invalid";
            individualBindConfig.getOnComplete().invoke();
            return false;
        }
        RecyclerView recyclerView = this.LIZJ;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null) {
            int childCount = layoutManager.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                try {
                    View childAt = layoutManager.getChildAt(i2);
                    if (childAt != null) {
                        RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(childAt);
                        if (childViewHolder.getLayoutPosition() == i) {
                            Intrinsics.checkNotNull(childViewHolder);
                            if (!C2291491Efw.LJ(childViewHolder)) {
                                individualBindConfig.getOnComplete().invoke();
                                return false;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.u.a.cac.com.asy.pip1.asy23", "ispre3posatt1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        if (!z2 || !this.LJIIIIZZ.LIZ(i)) {
            return true;
        }
        individualBindConfig.getOnComplete().invoke();
        return false;
    }
}
