package com.ss.android.ugc.aweme.search.components.dynamic;

import X.AbstractC881410YbA;
import X.C0YD3;
import X.C0YIO;
import X.C1181120gjT;
import X.C1IUN;
import X.C868340XvB;
import X.C872840Y5v;
import X.C881330Yb2;
import X.C881340Yb3;
import X.C881360Yb5;
import X.InterfaceC873680Y9b;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.partshow.SearchPartShowService;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchDeprecateAutoPlayWhiteListExperiment;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchMediaCenter {
    public static WeakReference<InterfaceC873680Y9b> LIZIZ;
    public static final C881330Yb2 LJI;
    public static boolean LJII;
    public static final Lazy LJIIIIZZ;
    public static final SearchMediaCenter LIZ = new SearchMediaCenter();
    public static int LIZJ = -1;
    public static final SparseArray<Integer> LIZLLL = new SparseArray<>();
    public static final SparseArray<SparseArray<C0YIO>> LJ = new SparseArray<>();
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(484));

    public static void LJIIZILJ() {
        InterfaceC873680Y9b interfaceC873680Y9b;
        WeakReference<InterfaceC873680Y9b> weakReference = LIZIZ;
        if (weakReference != null && (interfaceC873680Y9b = weakReference.get()) != null) {
            interfaceC873680Y9b.LJJLIIIJLJLI();
        }
    }

    public static int LJ() {
        int iIntValue;
        SparseArray<Integer> sparseArray = LIZLLL;
        Integer num = sparseArray.get(LIZJ);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getEnterPosition] currentPage:");
        sb.append(LIZJ);
        sb.append(" result:");
        sb.append(iIntValue);
        C1181120gjT.LIZ("SearchMediaCenter", StringBuilderCache.release(sb));
        sparseArray.remove(LIZJ);
        return iIntValue;
    }

    public final void LIZ() {
        Iterator it = LJIILL(this).LIZ().iterator();
        while (it.hasNext()) {
            InterfaceC873680Y9b interfaceC873680Y9b = (InterfaceC873680Y9b) ((Reference) it.next()).get();
            if (interfaceC873680Y9b != null) {
                interfaceC873680Y9b.LJIIIIZZ();
            }
        }
    }

    public final void LIZIZ() {
        Iterator it = LJIILL(this).LIZ().iterator();
        while (it.hasNext()) {
            InterfaceC873680Y9b interfaceC873680Y9b = (InterfaceC873680Y9b) ((Reference) it.next()).get();
            if (interfaceC873680Y9b != null) {
                interfaceC873680Y9b.LJJLI();
            }
        }
    }

    public final void LIZJ() {
        Iterator it = LJIILL(this).LIZ().iterator();
        while (it.hasNext()) {
            InterfaceC873680Y9b interfaceC873680Y9b = (InterfaceC873680Y9b) ((Reference) it.next()).get();
            if (interfaceC873680Y9b != null) {
                interfaceC873680Y9b.LLIFFJFJJ();
            }
        }
    }

    public final void LJIIJJI() {
        C1181120gjT.LIZ("SearchMediaCenter", "[pauseAll]");
        Iterator it = LJIILL(this).LIZ().iterator();
        while (it.hasNext()) {
            InterfaceC873680Y9b interfaceC873680Y9b = (InterfaceC873680Y9b) ((Reference) it.next()).get();
            if (interfaceC873680Y9b != null) {
                interfaceC873680Y9b.LJIIIZ();
            }
        }
    }

    static {
        C881330Yb2 c881330Yb2;
        SearchPartShowService searchPartShowServiceD = C1IUN.LIZJ.D();
        if (searchPartShowServiceD != null && searchPartShowServiceD.isPartShowExperimentEnable()) {
            c881330Yb2 = new C881330Yb2();
        } else {
            c881330Yb2 = null;
        }
        LJI = c881330Yb2;
        LJII = true;
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(483));
    }

    public final void LJIILIIL() {
        InterfaceC873680Y9b interfaceC873680Y9b;
        InterfaceC873680Y9b interfaceC873680Y9b2;
        WeakReference<InterfaceC873680Y9b> weakReference = LIZIZ;
        if (weakReference != null) {
            interfaceC873680Y9b = weakReference.get();
        } else {
            interfaceC873680Y9b = null;
        }
        for (Reference reference : LJIILL(this).LIZ()) {
            if (!(reference.get() instanceof C868340XvB) && !(reference.get() instanceof C872840Y5v) && !LJIIIIZZ(interfaceC873680Y9b, (InterfaceC873680Y9b) reference.get()) && !LJI(interfaceC873680Y9b, (InterfaceC873680Y9b) reference.get()) && (interfaceC873680Y9b2 = (InterfaceC873680Y9b) reference.get()) != null) {
                interfaceC873680Y9b2.LJIIIZ();
            }
        }
    }

    public final void LJIIL() {
        InterfaceC873680Y9b interfaceC873680Y9b;
        Integer numValueOf;
        String strM1;
        String strM12;
        String strM13;
        if (!LJII) {
            return;
        }
        WeakReference<InterfaceC873680Y9b> weakReference = LIZIZ;
        if (weakReference != null) {
            interfaceC873680Y9b = weakReference.get();
        } else {
            interfaceC873680Y9b = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[pauseOthers] cur:");
        if (interfaceC873680Y9b != null) {
            numValueOf = Integer.valueOf(interfaceC873680Y9b.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(' ');
        if (interfaceC873680Y9b != null) {
            strM1 = interfaceC873680Y9b.M1();
        } else {
            strM1 = null;
        }
        sb.append(strM1);
        C1181120gjT.LIZ("SearchMediaCenter", StringBuilderCache.release(sb));
        Iterator it = LJIILL(this).LIZ().iterator();
        while (it.hasNext()) {
            InterfaceC873680Y9b interfaceC873680Y9b2 = (InterfaceC873680Y9b) ((Reference) it.next()).get();
            boolean zLJIIIIZZ = LJIIIIZZ(interfaceC873680Y9b, interfaceC873680Y9b2);
            boolean zLJI = LJI(interfaceC873680Y9b, interfaceC873680Y9b2);
            if (((Boolean) LJIIIIZZ.getValue()).booleanValue()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[pauseOthers] sameOrFamily:");
                sb2.append(zLJIIIIZZ);
                sb2.append(" compatible:");
                sb2.append(zLJI);
                sb2.append("\n   cur:");
                if (interfaceC873680Y9b != null) {
                    strM12 = interfaceC873680Y9b.M1();
                } else {
                    strM12 = null;
                }
                sb2.append(strM12);
                sb2.append("\n other:");
                if (interfaceC873680Y9b2 != null) {
                    strM13 = interfaceC873680Y9b2.M1();
                } else {
                    strM13 = null;
                }
                sb2.append(strM13);
                C1181120gjT.LIZ("SearchMediaCenter", StringBuilderCache.release(sb2));
            }
            if (!zLJIIIIZZ && !zLJI && interfaceC873680Y9b2 != null) {
                interfaceC873680Y9b2.LJIIIZ();
            }
        }
    }

    public static int LJFF(int i) {
        C0YIO c0yio;
        SparseArray<C0YIO> sparseArray = LJ.get(LIZJ);
        if (sparseArray == null || (c0yio = sparseArray.get(i)) == null) {
            return 0;
        }
        return c0yio.LIZ;
    }

    public static C881340Yb3 LJIILL(SearchMediaCenter searchMediaCenter) {
        int i = LIZJ;
        searchMediaCenter.getClass();
        Lazy lazy = LJFF;
        C881340Yb3 c881340Yb3 = (C881340Yb3) ((SparseArray) lazy.getValue()).get(i);
        if (c881340Yb3 == null) {
            c881340Yb3 = new C881340Yb3();
        }
        ((SparseArray) lazy.getValue()).put(i, c881340Yb3);
        return c881340Yb3;
    }

    public static void LJIILLIIL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setEnterPosition] currentPage:");
        sb.append(LIZJ);
        sb.append(" pos:");
        sb.append(i);
        C1181120gjT.LIZ("SearchMediaCenter", StringBuilderCache.release(sb));
        int i2 = LIZJ;
        if (i2 != -1) {
            LIZLLL.put(i2, Integer.valueOf(i));
        }
    }

    public static void LIZLLL(final InterfaceC873680Y9b item) {
        Intrinsics.checkNotNullParameter(item, "item");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[currPlaying] ");
        sb.append(item.hashCode());
        sb.append(' ');
        sb.append(item.M1());
        C1181120gjT.LIZ("SearchMediaCenter", StringBuilderCache.release(sb));
        if (!LJII) {
            item.LJIIIZ();
        }
        LIZIZ = new WeakReference<>(item);
        final C881330Yb2 c881330Yb2 = LJI;
        if (c881330Yb2 != null) {
            final int i = LIZJ;
            try {
                if (SearchTool.LJIIJ()) {
                    c881330Yb2.LIZ(i, item);
                } else {
                    SearchTool.LJIILJJIL(new Runnable() { // from class: X.0Yb4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c881330Yb2.LIZ(i, item);
                        }
                    });
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com7.dy.sea139", "ocur2pla2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[currPlaying] ");
        sb2.append(item.hashCode());
        sb2.append(" success");
        C1181120gjT.LIZ("SearchMediaCenter", StringBuilderCache.release(sb2));
    }

    public static void LJIIJ(int i) {
        if (LIZJ == i) {
            LIZJ = -1;
        }
        LIZLLL.remove(i);
        LJ.remove(i);
        Lazy lazy = LJFF;
        C881340Yb3 c881340Yb3 = (C881340Yb3) ((SparseArray) lazy.getValue()).get(i);
        if (c881340Yb3 == null) {
            c881340Yb3 = new C881340Yb3();
        }
        ((SparseArray) lazy.getValue()).put(i, c881340Yb3);
        synchronized (c881340Yb3) {
            c881340Yb3.LIZIZ = true;
            ((ArrayList) c881340Yb3.LIZ).clear();
        }
        ((SparseArray) lazy.getValue()).remove(i);
    }

    public final void LJIILJJIL(InterfaceC873680Y9b videoView) {
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[register] ");
        sb.append(videoView.hashCode());
        sb.append(' ');
        sb.append(videoView.M1());
        C1181120gjT.LIZ("SearchMediaCenter", StringBuilderCache.release(sb));
        Iterator it = LJIILL(this).LIZ().iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((Reference) it.next()).get(), videoView)) {
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[register] ");
        sb2.append(videoView.hashCode());
        sb2.append(" success");
        C1181120gjT.LIZ("SearchMediaCenter", StringBuilderCache.release(sb2));
        WeakReference weakReference = new WeakReference(videoView);
        C881340Yb3 c881340Yb3LJIILL = LJIILL(this);
        synchronized (c881340Yb3LJIILL) {
            if (((ArrayList) c881340Yb3LJIILL.LIZ).contains(weakReference)) {
                return;
            }
            c881340Yb3LJIILL.LIZIZ = true;
            ((ArrayList) c881340Yb3LJIILL.LIZ).add(weakReference);
        }
    }

    public final void LJIJ(InterfaceC873680Y9b videoView) {
        Reference reference;
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[unregister] ");
        sb.append(videoView.hashCode());
        sb.append(' ');
        sb.append(videoView.M1());
        C1181120gjT.LIZ("SearchMediaCenter", StringBuilderCache.release(sb));
        Iterator it = LJIILL(this).LIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                reference = (Reference) it.next();
                if (Intrinsics.areEqual(reference.get(), videoView)) {
                    break;
                }
            } else {
                reference = null;
                break;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[unregister] ");
        sb2.append(videoView.hashCode());
        sb2.append(" success");
        C1181120gjT.LIZ("SearchMediaCenter", StringBuilderCache.release(sb2));
        C881340Yb3 c881340Yb3LJIILL = LJIILL(this);
        synchronized (c881340Yb3LJIILL) {
            c881340Yb3LJIILL.LIZIZ = true;
            ((ArrayList) c881340Yb3LJIILL.LIZ).remove(reference);
        }
    }

    public static boolean LJII(InterfaceC873680Y9b interfaceC873680Y9b, InterfaceC873680Y9b interfaceC873680Y9b2) {
        C0YD3 c0yd3;
        if (interfaceC873680Y9b2 != null) {
            C881360Yb5 c881360Yb5 = new C881360Yb5();
            while (c881360Yb5.LIZ() && interfaceC873680Y9b != null) {
                if (Intrinsics.areEqual(interfaceC873680Y9b2, interfaceC873680Y9b)) {
                    return true;
                }
                if ((interfaceC873680Y9b instanceof C0YD3) && (c0yd3 = (C0YD3) interfaceC873680Y9b) != null) {
                    interfaceC873680Y9b = c0yd3.getParent();
                } else {
                    interfaceC873680Y9b = null;
                }
            }
            return false;
        }
        return false;
    }

    public static boolean LJIIIIZZ(InterfaceC873680Y9b interfaceC873680Y9b, InterfaceC873680Y9b interfaceC873680Y9b2) {
        if (!Intrinsics.areEqual(interfaceC873680Y9b, interfaceC873680Y9b2) && !LJII(interfaceC873680Y9b, interfaceC873680Y9b2) && !LJII(interfaceC873680Y9b2, interfaceC873680Y9b) && !LJIIIZ(interfaceC873680Y9b, interfaceC873680Y9b2) && !LJIIIZ(interfaceC873680Y9b2, interfaceC873680Y9b) && !LJI(interfaceC873680Y9b, interfaceC873680Y9b2)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJIIIZ(InterfaceC873680Y9b interfaceC873680Y9b, InterfaceC873680Y9b interfaceC873680Y9b2) {
        View view;
        if (!(interfaceC873680Y9b2 instanceof ViewGroup)) {
            interfaceC873680Y9b2 = null;
        }
        if (interfaceC873680Y9b2 != null) {
            if (interfaceC873680Y9b instanceof View) {
                view = (View) interfaceC873680Y9b;
            } else {
                view = null;
            }
            C881360Yb5 c881360Yb5 = new C881360Yb5();
            while (c881360Yb5.LIZ() && view != null) {
                if (Intrinsics.areEqual(interfaceC873680Y9b2, view)) {
                    return true;
                }
                Object parent = view.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                } else {
                    view = null;
                }
            }
            return false;
        }
        return false;
    }

    public static boolean LJI(InterfaceC873680Y9b interfaceC873680Y9b, InterfaceC873680Y9b interfaceC873680Y9b2) {
        InterfaceC873680Y9b interfaceC873680Y9b3;
        InterfaceC873680Y9b interfaceC873680Y9b4;
        InterfaceC873680Y9b interfaceC873680Y9b5;
        if (SearchDeprecateAutoPlayWhiteListExperiment.LIZ()) {
            InterfaceC873680Y9b interfaceC873680Y9b6 = null;
            if (interfaceC873680Y9b instanceof AbstractC881410YbA) {
                AbstractC881410YbA abstractC881410YbA = (AbstractC881410YbA) interfaceC873680Y9b;
                WeakReference<InterfaceC873680Y9b> weakReference = abstractC881410YbA.a;
                if (weakReference != null) {
                    interfaceC873680Y9b4 = weakReference.get();
                } else {
                    interfaceC873680Y9b4 = null;
                }
                if (interfaceC873680Y9b4 != interfaceC873680Y9b2) {
                    WeakReference<InterfaceC873680Y9b> weakReference2 = abstractC881410YbA.a;
                    if (weakReference2 != null) {
                        interfaceC873680Y9b5 = weakReference2.get();
                    } else {
                        interfaceC873680Y9b5 = null;
                    }
                    if (LJIIIIZZ(interfaceC873680Y9b5, interfaceC873680Y9b2)) {
                        return true;
                    }
                } else {
                    return true;
                }
            }
            if (interfaceC873680Y9b2 instanceof AbstractC881410YbA) {
                AbstractC881410YbA abstractC881410YbA2 = (AbstractC881410YbA) interfaceC873680Y9b2;
                WeakReference<InterfaceC873680Y9b> weakReference3 = abstractC881410YbA2.a;
                if (weakReference3 != null) {
                    interfaceC873680Y9b3 = weakReference3.get();
                } else {
                    interfaceC873680Y9b3 = null;
                }
                if (interfaceC873680Y9b3 != interfaceC873680Y9b) {
                    WeakReference<InterfaceC873680Y9b> weakReference4 = abstractC881410YbA2.a;
                    if (weakReference4 != null) {
                        interfaceC873680Y9b6 = weakReference4.get();
                    }
                    if (LJIIIIZZ(interfaceC873680Y9b6, interfaceC873680Y9b)) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }
}
