package com.ss.android.ugc.aweme.ml.video.channel.mob.preload;

import X.C1654340t2j;
import X.C1B63;
import X.C1B6O;
import X.C1B6P;
import X.C1B6V;
import X.C1B85;
import X.C1BCM;
import X.C1BCQ;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.NitaOptInflate;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLDetailPageOptConfigExperiments;
import com.ss.android.ugc.aweme.ml.video.channel.mob.preload.ItemImgDisplayManager;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes42.dex */
public final class ItemImgDisplayManager {
    public static Aweme LJ;
    public static SoftReference<RecyclerView> LJI;
    public static SoftReference<Function0<Unit>> LJII;
    public static boolean LJIIIIZZ;
    public static boolean LJIIIZ;
    public static boolean LJIIJ;
    public static boolean LJIIJJI;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(447));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(448));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(449));
    public static final HashMap<Aweme, C1B6V> LIZLLL = new HashMap<>();
    public static boolean LJFF = true;
    public static final C1B6O LJIIL = new C1B85() { // from class: X.1B6O
        @Override // X.C1B85
        public final void LIZIZ(C2ItemViewHolder vh) {
            Intrinsics.checkNotNullParameter(vh, "vh");
        }

        @Override // X.C1B85
        public final void LIZ(RecyclerView.ViewHolder vh) {
            Aweme aweme;
            C1B6V c1b6v;
            Intrinsics.checkNotNullParameter(vh, "vh");
            if (vh instanceof C2ItemViewHolder) {
                C2Model mCurrentData = ((C2ItemViewHolder) vh).getMCurrentData();
                if ((mCurrentData instanceof InterfaceC942300aWH) && (aweme = ((InterfaceC942300aWH) mCurrentData).getAweme()) != null && (c1b6v = ItemImgDisplayManager.LIZLLL.get(aweme)) != null) {
                    c1b6v.LIZ = false;
                }
            }
        }

        @Override // X.C1B85
        public final void LIZJ(RecyclerView.ViewHolder vh) {
            Aweme aweme;
            C1B6V c1b6v;
            Intrinsics.checkNotNullParameter(vh, "vh");
            if (vh instanceof C2ItemViewHolder) {
                C2Model mCurrentData = ((C2ItemViewHolder) vh).getMCurrentData();
                if ((mCurrentData instanceof InterfaceC942300aWH) && (aweme = ((InterfaceC942300aWH) mCurrentData).getAweme()) != null && (c1b6v = ItemImgDisplayManager.LIZLLL.get(aweme)) != null) {
                    c1b6v.LIZ = true;
                }
            }
        }

        @Override // X.C1B85
        public final void onViewRecycled(RecyclerView.ViewHolder vh) {
            Intrinsics.checkNotNullParameter(vh, "vh");
            if (vh instanceof C2ItemViewHolder) {
                C2Model mCurrentData = ((C2ItemViewHolder) vh).getMCurrentData();
                if (mCurrentData instanceof InterfaceC942300aWH) {
                    HashMap<Aweme, C1B6V> map = ItemImgDisplayManager.LIZLLL;
                    TypeIntrinsics.asMutableMap(map).remove(((InterfaceC942300aWH) mCurrentData).getAweme());
                }
            }
        }

        @Override // X.C1B85
        public final void LIZLLL(RecyclerView.ViewHolder vh, C2Model c2Model) {
            Aweme aweme;
            Intrinsics.checkNotNullParameter(vh, "vh");
            if ((c2Model instanceof InterfaceC942300aWH) && (aweme = ((InterfaceC942300aWH) c2Model).getAweme()) != null) {
                ItemImgDisplayManager.LIZLLL.put(aweme, new C1B6V());
            }
        }
    };
    public static final C1B6P LJIILIIL = new C1BCQ() { // from class: X.1B6P
        @Override // X.C1BCQ
        public final void LIZIZ(C2ItemViewHolder vh) {
            Intrinsics.checkNotNullParameter(vh, "vh");
        }

        @Override // X.C1BCQ
        public final void LIZ(RecyclerView.ViewHolder vh) {
            Aweme aweme;
            C1B6V c1b6v;
            Intrinsics.checkNotNullParameter(vh, "vh");
            if (vh instanceof C2ItemViewHolder) {
                C2Model mCurrentData = ((C2ItemViewHolder) vh).getMCurrentData();
                if ((mCurrentData instanceof InterfaceC942300aWH) && (aweme = ((InterfaceC942300aWH) mCurrentData).getAweme()) != null && (c1b6v = ItemImgDisplayManager.LIZLLL.get(aweme)) != null) {
                    c1b6v.LIZ = false;
                }
            }
        }

        @Override // X.C1BCQ
        public final void LIZJ(RecyclerView.ViewHolder vh) {
            Aweme aweme;
            C1B6V c1b6v;
            Intrinsics.checkNotNullParameter(vh, "vh");
            if (vh instanceof C2ItemViewHolder) {
                C2Model mCurrentData = ((C2ItemViewHolder) vh).getMCurrentData();
                if ((mCurrentData instanceof InterfaceC942300aWH) && (aweme = ((InterfaceC942300aWH) mCurrentData).getAweme()) != null && (c1b6v = ItemImgDisplayManager.LIZLLL.get(aweme)) != null) {
                    c1b6v.LIZ = true;
                }
            }
        }

        @Override // X.C1BCQ
        public final void onViewRecycled(RecyclerView.ViewHolder vh) {
            Intrinsics.checkNotNullParameter(vh, "vh");
            if (vh instanceof C2ItemViewHolder) {
                C2Model mCurrentData = ((C2ItemViewHolder) vh).getMCurrentData();
                if (mCurrentData instanceof InterfaceC942300aWH) {
                    HashMap<Aweme, C1B6V> map = ItemImgDisplayManager.LIZLLL;
                    TypeIntrinsics.asMutableMap(map).remove(((InterfaceC942300aWH) mCurrentData).getAweme());
                }
            }
        }

        @Override // X.C1BCQ
        public final void LIZLLL(RecyclerView.ViewHolder vh, C2Model c2Model, int i) {
            Aweme aweme;
            Intrinsics.checkNotNullParameter(vh, "vh");
            if ((c2Model instanceof InterfaceC942300aWH) && (aweme = ((InterfaceC942300aWH) c2Model).getAweme()) != null) {
                ItemImgDisplayManager.LIZLLL.put(aweme, new C1B6V());
            }
        }
    };

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static void LIZIZ() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        if (((Boolean) LIZIZ.getValue()).booleanValue()) {
            if (LJIIIZ) {
                LJIIIZ(PreloadTriggerType.Fling);
                return;
            }
            SoftReference<RecyclerView> softReference = LJI;
            if (softReference == null || (recyclerView2 = softReference.get()) == null) {
                return;
            }
            if (recyclerView2.getScrollState() == 0) {
                LJIIIZ(PreloadTriggerType.InnerIdle);
                return;
            } else {
                if (recyclerView2.getScrollState() != 1) {
                    return;
                }
                LJIIIZ(PreloadTriggerType.InnerDragg);
                return;
            }
        }
        SoftReference<RecyclerView> softReference2 = LJI;
        if (softReference2 == null || (recyclerView = softReference2.get()) == null || recyclerView.getScrollState() != 0) {
            return;
        }
        LJIIIZ(PreloadTriggerType.InnerIdle);
    }

    public static void LJ(boolean z) {
        if (LJIIIZ != z) {
            LJIIIZ = z;
            if (!z) {
                LJIIJ = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyFlingState isFling=");
            sb.append(z);
            StringBuilderCache.release(sb);
        }
    }

    public static boolean LIZJ(boolean z) {
        for (Map.Entry<Aweme, C1B6V> entry : LIZLLL.entrySet()) {
            if (entry.getValue().LIZ && !entry.getValue().LIZIZ) {
                return false;
            }
        }
        if (z && LJ != null && !LJFF) {
            return false;
        }
        return !LIZLLL.isEmpty();
    }

    public static void LIZLLL(Aweme aweme) {
        if (LIZ() && aweme != null && C1BCM.LJI(aweme) && Intrinsics.areEqual(LJ, aweme)) {
            LJFF = true;
            LJ = null;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("markItemVideoStarted ");
            sb.append(aweme.getDesc());
            StringBuilderCache.release(sb);
            LIZIZ();
        }
    }

    public static void LJFF(RecyclerView recyclerView) {
        if (!LIZ()) {
            return;
        }
        LIZLLL.clear();
        RecyclerView.Adapter adapter = null;
        LJ = null;
        LJFF = true;
        LJI = null;
        LJII = null;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        }
        if (adapter instanceof C2Adapter) {
            ((C2Adapter) adapter).LLLLLLL(LJIIL);
        }
    }

    public static void LJIIIIZZ(Aweme aweme) {
        if (LIZ() && aweme != null && C1BCM.LJI(aweme)) {
            LIZLLL.remove(aweme);
            LJ = aweme;
            LJFF = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setWillPlayItemVideo ");
            sb.append(aweme.getDesc());
            StringBuilderCache.release(sb);
            LIZIZ();
        }
    }

    public static void LJIIIZ(PreloadTriggerType from) {
        Function0<Unit> function0;
        Function0<Unit> function02;
        Intrinsics.checkNotNullParameter(from, "from");
        if (!LIZ()) {
            return;
        }
        if (from == PreloadTriggerType.Fling) {
            if (!LJIIJ && LIZJ(false)) {
                if (LJIIIIZZ && ((Boolean) LIZJ.getValue()).booleanValue()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(from);
                    sb.append(" loadMoreAnimShow=true, no preload");
                    StringBuilderCache.release(sb);
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(from);
                sb2.append(" isAllCardDisplay=true, preload");
                StringBuilderCache.release(sb2);
                SoftReference<Function0<Unit>> softReference = LJII;
                if (softReference != null && (function02 = softReference.get()) != null) {
                    function02.invoke();
                }
                LJIIJ = true;
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(from);
                sb3.append(" hasFlingLoad=");
                sb3.append(LJIIJ);
                sb3.append(", isAllCardDisplay=false, no preload");
                StringBuilderCache.release(sb3);
            }
        } else if (LIZJ(true)) {
            if (LJIIIIZZ && ((Boolean) LIZJ.getValue()).booleanValue()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(from);
                sb4.append(" loadMoreAnimShow=true, no preload");
                StringBuilderCache.release(sb4);
                return;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(from);
            sb5.append(" isAllCardDisplay=true, preload");
            StringBuilderCache.release(sb5);
            SoftReference<Function0<Unit>> softReference2 = LJII;
            if (softReference2 != null && (function0 = softReference2.get()) != null) {
                function0.invoke();
            }
        } else {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(from);
            sb6.append(" isAllCardDisplay=false, no preload");
            StringBuilderCache.release(sb6);
        }
        if (!LJIIJJI && ((C1654340t2j) MLDetailPageOptConfigExperiments.LIZIZ.getValue()).LIZIZ()) {
            NitaOptInflate.LJFF(false);
            LJIIJJI = true;
        }
    }

    public static void LJI(RecyclerView recyclerView, Function0 preloadCallback) {
        RecyclerView.Adapter adapter;
        Intrinsics.checkNotNullParameter(preloadCallback, "preloadCallback");
        if (!LIZ()) {
            return;
        }
        LJI = new SoftReference<>(recyclerView);
        LJII = new SoftReference<>(preloadCallback);
        LIZIZ();
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        } else {
            adapter = null;
        }
        if (adapter instanceof C2Adapter) {
            ((C2Adapter) adapter).LLLLIL(LJIIL);
        }
    }

    public static void LJII(C1B63 c1b63, Function0 preloadCallback) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(preloadCallback, "preloadCallback");
        if (!LIZ()) {
            return;
        }
        if (c1b63 != null) {
            recyclerView = c1b63.getRecyclerView();
        } else {
            recyclerView = null;
        }
        LJI = new SoftReference<>(recyclerView);
        LJII = new SoftReference<>(preloadCallback);
        LIZIZ();
        if (c1b63 != null) {
            c1b63.LJII(LJIILIIL);
        }
    }
}
