package com.bytedance.ies.ugc.aweme.dito.core;

import X.C1910040zh9;
import X.C1910070zhC;
import X.C1910320zhb;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoItemDecoration extends RecyclerView.ItemDecoration {
    public final DitoViewModel a;
    public final boolean b;
    public final Function0<Integer> c;
    public final C1910040zh9 d;

    public DitoItemDecoration(DitoViewModel viewModel, boolean z, Function0<Integer> getFirstItemTopOffset) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(getFirstItemTopOffset, "getFirstItemTopOffset");
        this.a = viewModel;
        this.b = z;
        this.c = getFirstItemTopOffset;
        this.d = new C1910040zh9(viewModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0329  */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r14, androidx.recyclerview.widget.RecyclerView r15, androidx.recyclerview.widget.RecyclerView.State r16) {
        /*
            Method dump skipped, instructions count: 948
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.core.DitoItemDecoration.onDraw(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        BaseDitoModel baseDitoModel;
        int spanIndex;
        boolean z;
        StaggeredGridLayoutManager.LayoutParams layoutParams;
        boolean z2;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        Object tag = view.getTag();
        StaggeredGridLayoutManager.LayoutParams layoutParams2 = null;
        if ((tag instanceof BaseDitoModel) && (baseDitoModel = (BaseDitoModel) tag) != null) {
            if (this.b && parent.getChildAdapterPosition(view) == 0) {
                outRect.top = this.c.invoke().intValue();
            }
            DitoNode ditoNode = baseDitoModel.LIZIZ.LIZ;
            if (ditoNode != null && ditoNode.getMultiColumn()) {
                ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                if ((layoutParams3 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams3) != null) {
                    DitoUIUtils ditoUIUtils = DitoUIUtils.INSTANCE;
                    C1910320zhb c1910320zhb = baseDitoModel.LIZIZ;
                    int iLJII = DitoExtUtilsKt.LJII(this.a);
                    int spanIndex2 = layoutParams.getSpanIndex();
                    Map<String, List<String>> mapLIZIZ = this.a.LIZIZ();
                    C1910070zhC c1910070zhC = this.a.LJIIJ().LJIILLIIL;
                    if (c1910070zhC != null && c1910070zhC.LIZIZ) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ALambdaS510S0200000_37 aLambdaS510S0200000_37 = new ALambdaS510S0200000_37(this, (DitoItemDecoration) baseDitoModel, (BaseDitoModel<?>) 20);
                    ditoUIUtils.getClass();
                    DitoUIUtils.LIZ(view, c1910320zhb, iLJII, spanIndex2, mapLIZIZ, z2, aLambdaS510S0200000_37);
                    return;
                }
                return;
            }
            ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
            if (layoutParams4 instanceof StaggeredGridLayoutManager.LayoutParams) {
                layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams4;
            }
            DitoUIUtils ditoUIUtils2 = DitoUIUtils.INSTANCE;
            C1910320zhb c1910320zhb2 = baseDitoModel.LIZIZ;
            int iLJII2 = DitoExtUtilsKt.LJII(this.a);
            if (layoutParams2 != null) {
                spanIndex = layoutParams2.getSpanIndex();
            } else {
                spanIndex = 0;
            }
            Map<String, List<String>> mapLIZIZ2 = this.a.LIZIZ();
            C1910070zhC c1910070zhC2 = this.a.LJIIJ().LJIILLIIL;
            if (c1910070zhC2 != null && c1910070zhC2.LIZIZ) {
                z = true;
            } else {
                z = false;
            }
            ALambdaS510S0200000_37 aLambdaS510S0200000_372 = new ALambdaS510S0200000_37(this, (DitoItemDecoration) baseDitoModel, (BaseDitoModel<?>) 21);
            ditoUIUtils2.getClass();
            DitoUIUtils.LIZ(view, c1910320zhb2, iLJII2, spanIndex, mapLIZIZ2, z, aLambdaS510S0200000_372);
        }
    }
}
