package com.ss.android.ugc.aweme.profile.adapter;

import X.C10JV;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.vivo.push.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class AmeDecoration2Staggered extends RecyclerView.ItemDecoration {
    public static final Lazy<Integer> a = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(503));
    public static final Lazy<Integer> b = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(502));
    public static final Lazy<Integer> c = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(BuildConfig.VERSION_CODE));

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        StaggeredGridLayoutManager.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if ((layoutParams2 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams2) != null) {
            int spanIndex = layoutParams.getSpanIndex();
            if (!layoutParams.isFullSpan()) {
                if (spanIndex == 0) {
                    outRect.left = C10JV.LIZ() + a.getValue().intValue();
                    outRect.right = C10JV.LIZ();
                } else {
                    outRect.right = C10JV.LIZ() + a.getValue().intValue();
                    outRect.left = C10JV.LIZ();
                }
            }
            outRect.top = c.getValue().intValue();
        }
    }
}
