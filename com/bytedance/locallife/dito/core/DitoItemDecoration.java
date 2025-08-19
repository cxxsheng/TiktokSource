package com.bytedance.locallife.dito.core;

import X.C1910060zhB;
import X.C1910080zhD;
import X.C1910330zhc;
import X.C1910470zhq;
import X.C1912220zkf;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.model.BaseDitoModel;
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
    public final C1910060zhB d;

    public DitoItemDecoration(DitoViewModel viewModel, boolean z, Function0<Integer> getFirstItemTopOffset) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(getFirstItemTopOffset, "getFirstItemTopOffset");
        this.a = viewModel;
        this.b = z;
        this.c = getFirstItemTopOffset;
        this.d = new C1910060zhB(viewModel);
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
    /* JADX WARN: Removed duplicated region for block: B:164:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0326  */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r14, androidx.recyclerview.widget.RecyclerView r15, androidx.recyclerview.widget.RecyclerView.State r16) {
        /*
            Method dump skipped, instructions count: 942
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.dito.core.DitoItemDecoration.onDraw(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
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
                    boolean z3 = C1910470zhq.LIZ;
                    C1910330zhc c1910330zhc = baseDitoModel.LIZIZ;
                    int iLJI = C1912220zkf.LJI(this.a);
                    int spanIndex2 = layoutParams.getSpanIndex();
                    Map<String, List<String>> mapLIZ = this.a.LIZ();
                    C1910080zhD c1910080zhD = this.a.LJIIL().LJIILLIIL;
                    if (c1910080zhD != null && c1910080zhD.LIZIZ) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    C1910470zhq.LIZ(view, c1910330zhc, iLJI, spanIndex2, mapLIZ, z2, new ALambdaS510S0200000_37(this, (DitoItemDecoration) baseDitoModel, (BaseDitoModel<?>) 32));
                    return;
                }
                return;
            }
            ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
            if (layoutParams4 instanceof StaggeredGridLayoutManager.LayoutParams) {
                layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams4;
            }
            boolean z4 = C1910470zhq.LIZ;
            C1910330zhc c1910330zhc2 = baseDitoModel.LIZIZ;
            int iLJI2 = C1912220zkf.LJI(this.a);
            if (layoutParams2 != null) {
                spanIndex = layoutParams2.getSpanIndex();
            } else {
                spanIndex = 0;
            }
            Map<String, List<String>> mapLIZ2 = this.a.LIZ();
            C1910080zhD c1910080zhD2 = this.a.LJIIL().LJIILLIIL;
            if (c1910080zhD2 != null && c1910080zhD2.LIZIZ) {
                z = true;
            } else {
                z = false;
            }
            C1910470zhq.LIZ(view, c1910330zhc2, iLJI2, spanIndex, mapLIZ2, z, new ALambdaS510S0200000_37(this, (DitoItemDecoration) baseDitoModel, (BaseDitoModel<?>) 33));
        }
    }
}
