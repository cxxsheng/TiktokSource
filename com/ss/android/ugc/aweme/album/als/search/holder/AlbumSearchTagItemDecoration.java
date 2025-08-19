package com.ss.android.ugc.aweme.album.als.search.holder;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AlbumSearchTagItemDecoration extends RecyclerView.ItemDecoration {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(63));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(64));

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.Adapter adapter = parent.getAdapter();
        if (adapter != null) {
            int itemCount = adapter.getItemCount();
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            if (childAdapterPosition == 0) {
                outRect.left = ((Number) this.a.getValue()).intValue();
            } else {
                outRect.left = ((Number) this.b.getValue()).intValue();
            }
            if (itemCount > 0 && itemCount - 1 != childAdapterPosition) {
                outRect.right = ((Number) this.b.getValue()).intValue();
            } else {
                if (childAdapterPosition < itemCount - 1) {
                    return;
                }
                outRect.right = ((Number) this.a.getValue()).intValue();
            }
        }
    }
}
