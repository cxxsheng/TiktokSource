package com.ss.android.ugc.aweme.profile.adapter;

import X.C098S;
import X.C1DY7;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class AmeDecorationStaggeredV2 extends RecyclerView.ItemDecoration {
    public static final Lazy<Integer> b = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(494));
    public static final Lazy<Integer> c = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(493));
    public static final Lazy<Integer> d = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(495));
    public final PostAwemeAdapter a;

    public AmeDecorationStaggeredV2(PostAwemeAdapter postAwemeAdapter) {
        this.a = postAwemeAdapter;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        StaggeredGridLayoutManager.LayoutParams layoutParams;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        Boolean boolValueOf2 = null;
        if ((layoutParams2 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams2) != null) {
            int spanIndex = layoutParams.getSpanIndex();
            if (!layoutParams.isFullSpan()) {
                if (spanIndex == 0) {
                    outRect.left = C1DY7.LIZ();
                    outRect.right = c.getValue().intValue();
                } else {
                    outRect.right = C1DY7.LIZ();
                    outRect.left = c.getValue().intValue();
                }
                PostAwemeAdapter postAwemeAdapter = this.a;
                if (postAwemeAdapter != null) {
                    boolValueOf = Boolean.valueOf(postAwemeAdapter.LLZ());
                } else {
                    boolValueOf = null;
                }
                if (!C098S.LIZIZ(boolValueOf)) {
                    PostAwemeAdapter postAwemeAdapter2 = this.a;
                    if (postAwemeAdapter2 != null) {
                        boolValueOf2 = Boolean.valueOf(postAwemeAdapter2.LLZLI());
                    }
                    if (!C098S.LIZIZ(boolValueOf2)) {
                        outRect.top = d.getValue().intValue();
                        return;
                    }
                }
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition != 1 && childAdapterPosition != 2) {
                    outRect.top = d.getValue().intValue();
                } else {
                    outRect.top = 0;
                }
            }
        }
    }
}
