package com.ss.android.ugc.aweme.pad_impl.profile;

import X.C09LG;
import X.C0IIG;
import X.C1215270hcY;
import X.C13KS;
import X.C1405505Vi;
import X.C192407109a;
import X.C1B4Y;
import X.C1B7N;
import X.C2391509Io;
import X.C814970VrI;
import X.InterfaceC19450710wY;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.pad_impl.experiment.FoldProfilePageOptExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.LargeScreenCommonExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadDYMLOptExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadJXMLOptExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadJXOutFlowDrop3Experiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadJXOutFlowDrop3ExperimentV2;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadJXOutFlowRequestCountExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadJXTheaterOptExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadProfilePageOptExperiment;
import com.ss.android.ugc.aweme.pad_impl.fold.utils.FoldUtils;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes42.dex */
public final class PadUIService implements IPadUIService {
    public static volatile PadUIService LIZIZ;

    public static PadUIService LJIJI() {
        if (LIZIZ == null) {
            synchronized (PadUIService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PadUIService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.profile.IPadUIService
    public final int LIZJ() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.profile.IPadUIService
    public final InterfaceC19450710wY LJIIJJI() {
        return new C1215270hcY();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.profile.IPadUIService
    public final boolean isFold() {
        return FoldUtils.LJI();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.profile.IPadUIService
    public final boolean isPad() {
        return C0IIG.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.profile.IPadUIService
    public final boolean LIZIZ() {
        Lazy lazy = JXAppendQueryParamsExperiment.LIZ;
        return ((Boolean) JXAppendQueryParamsExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.profile.IPadUIService
    public final C1B4Y LJ() {
        return (C1B4Y) PadDYMLOptExperiment.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.profile.IPadUIService
    public final boolean LJFF() {
        Lazy lazy = FixFlippedViewPagerRecomputeScrollPositionExperiment.LIZ;
        return ((Boolean) FixFlippedViewPagerRecomputeScrollPositionExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.profile.IPadUIService
    public final C13KS LJI() {
        return (C13KS) PadJXOutFlowDrop3ExperimentV2.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.profile.IPadUIService
    public final C1B7N LJIIIIZZ() {
        return (C1B7N) PadJXOutFlowDrop3Experiment.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.profile.IPadUIService
    public final C814970VrI LJIIIZ() {
        return (C814970VrI) PadJXOutFlowRequestCountExperiment.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.profile.IPadUIService
    public final boolean LIZ() {
        if (C0IIG.LIZ() && ((Number) PadJXTheaterOptExperiment.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.profile.IPadUIService
    public final boolean LJIILIIL() {
        if (FoldUtils.LJI() && LargeScreenCommonExperiment.LIZ().LIZIZ() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.profile.IPadUIService
    public final boolean LJIIJ() {
        if (isPad()) {
            if (((Number) PadJXMLOptExperiment.LIZ.getValue()).intValue() == 1) {
                return true;
            }
            return false;
        }
        if (FoldUtils.LJI() && LargeScreenCommonExperiment.LIZ().LIZJ() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.profile.IPadUIService
    public final boolean LJIILJJIL() {
        if (isPad()) {
            if (Intrinsics.areEqual("profile", "profile") && ((Number) PadProfilePageOptExperiment.LIZ.getValue()).intValue() == 1) {
                return true;
            }
            return false;
        }
        if (FoldUtils.LJI() && Intrinsics.areEqual("profile", "profile") && ((Number) FoldProfilePageOptExperiment.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.profile.IPadUIService
    public final void LIZLLL(RecyclerView recyclerView, boolean z) {
        PadUIManager.LIZIZ(recyclerView, z, null);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.profile.IPadUIService
    public final int LJIIL(BreakPointClass breakPointClass, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Lazy lazy = PadUIManager.LIZ;
        if (breakPointClass == null) {
            return -1;
        }
        return PadUIManager.LJ(breakPointClass.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.profile.IPadUIService
    public final void LJIIZILJ(RecyclerView recyclerView, View view) {
        C09LG c09lg;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Lazy lazy = PadUIManager.LIZ;
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Intrinsics.checkNotNull(recyclerView);
        BreakPointConfig breakPointConfig = new BreakPointConfig(recyclerView.getContext());
        duxWindowAdaptManager.getClass();
        BreakPointClass breakPointClassLJIILIIL = DuxWindowAdaptManager.LJIILIIL(breakPointConfig);
        if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJFF) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJI) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJII)) {
            c09lg = C09LG.LJ;
        } else {
            c09lg = C09LG.LIZLLL;
        }
        recyclerView.setPadding(0, recyclerView.getPaddingTop(), 0, recyclerView.getPaddingBottom());
        PadUIManager.LIZ(recyclerView, new C1405505Vi(c09lg.LIZIZ, c09lg.LIZJ));
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.leftMargin = c09lg.LIZIZ;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            }
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0129  */
    @Override // com.ss.android.ugc.aweme.pad_api.profile.IPadUIService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(androidx.recyclerview.widget.RecyclerView r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.profile.PadUIService.LJIILL(androidx.recyclerview.widget.RecyclerView, boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.pad_api.profile.IPadUIService
    public final void LJIILLIIL(RecyclerView recyclerView, C2391509Io defaultItemDecoration) {
        int itemCount;
        int itemCount2;
        Pair pair;
        RecyclerView.Adapter adapter;
        RecyclerView.Adapter adapter2;
        Intrinsics.checkNotNullParameter(defaultItemDecoration, "defaultItemDecoration");
        Lazy lazy = PadUIManager.LIZ;
        if (recyclerView != null && (adapter2 = recyclerView.getAdapter()) != null) {
            itemCount = adapter2.getItemCount();
        } else {
            itemCount = 0;
        }
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            itemCount2 = adapter.getItemCount();
        } else {
            itemCount2 = 0;
        }
        C192407109a.LIZ = itemCount2;
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Intrinsics.checkNotNull(recyclerView);
        BreakPointConfig breakPointConfig = new BreakPointConfig(recyclerView.getContext());
        duxWindowAdaptManager.getClass();
        BreakPointClass breakPointClassLJIILIIL = DuxWindowAdaptManager.LJIILIIL(breakPointConfig);
        AvailableWindowSize availableWindowSizeLJI = DuxWindowAdaptManager.LJI(null);
        if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJI) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJII) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIIIZZ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIIZ)) {
            if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIJJI)) {
                pair = new Pair(0, 0);
            } else if (itemCount <= 2) {
                int iRoundToInt = (availableWindowSizeLJI.LIZJ - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * itemCount)) / 5;
                pair = new Pair(Integer.valueOf(iRoundToInt * 2), Integer.valueOf(iRoundToInt));
            } else if (itemCount > 8) {
                double dRoundToInt = (availableWindowSizeLJI.LIZJ - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 8.5d)) / 8.5d;
                pair = new Pair(Integer.valueOf((int) (dRoundToInt / 2)), Integer.valueOf((int) dRoundToInt));
            } else {
                int iRoundToInt2 = (availableWindowSizeLJI.LIZJ - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * itemCount)) / itemCount;
                pair = new Pair(Integer.valueOf(iRoundToInt2 / 2), Integer.valueOf(iRoundToInt2));
            }
        } else if (itemCount <= 2) {
            int iRoundToInt3 = (availableWindowSizeLJI.LIZJ - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * itemCount)) / 5;
            pair = new Pair(Integer.valueOf(iRoundToInt3 * 2), Integer.valueOf(iRoundToInt3));
        } else if (itemCount > 6) {
            double dRoundToInt2 = (availableWindowSizeLJI.LIZJ - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 6.5d)) / 6.5d;
            pair = new Pair(Integer.valueOf((int) (dRoundToInt2 / 2)), Integer.valueOf((int) dRoundToInt2));
        } else {
            int iRoundToInt4 = (availableWindowSizeLJI.LIZJ - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * itemCount)) / itemCount;
            pair = new Pair(Integer.valueOf(iRoundToInt4 / 2), Integer.valueOf(iRoundToInt4));
        }
        if (((Number) pair.getFirst()).intValue() == 0) {
            PadUIManager.LIZ(recyclerView, defaultItemDecoration);
            recyclerView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), recyclerView.getPaddingBottom());
        } else {
            recyclerView.setPadding(0, recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), recyclerView.getPaddingBottom());
            PadUIManager.LIZ(recyclerView, new C1405505Vi(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue()));
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.profile.IPadUIService
    public final void LJIJ(RecyclerView recyclerView, boolean z, Integer num) {
        PadUIManager.LIZIZ(recyclerView, z, num);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.profile.IPadUIService
    public final void LJII(View view, ConstraintLayout constraintLayout, View view2) {
        C09LG c09lg;
        int i;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        Lazy lazy = PadUIManager.LIZ;
        if (view == null && view2 == null && constraintLayout == null) {
            return;
        }
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Intrinsics.checkNotNull(view);
        BreakPointConfig breakPointConfig = new BreakPointConfig(view.getContext());
        duxWindowAdaptManager.getClass();
        BreakPointClass breakPointClassLJIILIIL = DuxWindowAdaptManager.LJIILIIL(breakPointConfig);
        if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJFF) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJI) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJII)) {
            c09lg = C09LG.LJ;
            i = 5;
        } else {
            c09lg = C09LG.LIZLLL;
            i = 4;
        }
        ViewGroup.LayoutParams layoutParams2 = null;
        int i2 = DuxWindowAdaptManager.LJI(null).LIZJ;
        int i3 = c09lg.LIZIZ;
        int i4 = c09lg.LIZJ;
        int iRoundToInt = (((int) (((i2 - (i3 * 2)) - ((r3 - 1) * i4)) / c09lg.LIZ)) * i) + ((i - 1) * i4);
        float f = 140;
        if (iRoundToInt < MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            float f2 = 480;
            if (iRoundToInt > MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        }
        int i5 = (int) (iRoundToInt * 0.5625f);
        if (constraintLayout != null) {
            layoutParams = constraintLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams3.width = iRoundToInt;
            if (constraintLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, marginLayoutParams3);
            }
        }
        if (view2 != null) {
            layoutParams2 = view2.getLayoutParams();
        }
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams2.width = iRoundToInt;
            marginLayoutParams2.height = i5;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams2);
            }
        }
        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        if (!(layoutParams3 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) == null) {
            return;
        }
        marginLayoutParams.rightMargin = 0;
        marginLayoutParams.width = iRoundToInt;
        marginLayoutParams.height = -2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
    }
}
