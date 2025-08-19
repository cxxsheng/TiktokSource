package com.ss.android.ugc.aweme.familiar.tab.framework.factory;

import X.C1D1D;
import X.C2253121D0p;
import X.InterfaceC1103540eiL;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class DefaultTabLayout implements C1D1D {
    public final C2253121D0p LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    @Override // X.C1D1D
    public final RecyclerView.ItemAnimator LIZ() {
        return null;
    }

    @Override // X.C1D1D
    public final InterfaceC1103540eiL LIZIZ() {
        return null;
    }

    @Override // X.C1D1D
    public final RecyclerView.ItemDecoration LIZJ() {
        return new RecyclerView.ItemDecoration() { // from class: X.0OC5
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                GridLayoutManager gridLayoutManager;
                GridLayoutManager.LayoutParams layoutParams;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                if ((layoutManager instanceof GridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null) {
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    if ((layoutParams2 instanceof GridLayoutManager.LayoutParams) && (layoutParams = (GridLayoutManager.LayoutParams) layoutParams2) != null) {
                        int spanCount = gridLayoutManager.getSpanCount();
                        if (1 == layoutParams.getSpanSize()) {
                            int spanIndex = layoutParams.getSpanIndex();
                            int i = this.a.LIZJ;
                            outRect.left = (spanIndex * i) / spanCount;
                            outRect.right = i - (((spanIndex + 1) * i) / spanCount);
                            outRect.top = i;
                        }
                    }
                }
            }
        };
    }

    @Override // X.C1D1D
    public final RecyclerView.LayoutManager LJ() {
        final Context context = this.LIZ.LJIIIZ;
        final int i = this.LIZIZ;
        return new WrapGridLayoutManager(context, i) { // from class: com.ss.android.ugc.aweme.familiar.tab.framework.factory.DefaultTabLayout$layoutManager$1
            @Override // com.ss.android.ugc.aweme.views.WrapGridLayoutManager, androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
                try {
                    super.onLayoutChildren(recycler, state);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fa.tab.fra1.fac.DefaultTabLayout$layoutManager$1", "olaychi", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        };
    }

    public DefaultTabLayout(C2253121D0p c2253121D0p) {
        int iDip2Px = (int) UIUtils.dip2Px(c2253121D0p.LJIIIZ, 1.5f);
        this.LIZ = c2253121D0p;
        this.LIZIZ = 3;
        this.LIZJ = iDip2Px;
    }
}
