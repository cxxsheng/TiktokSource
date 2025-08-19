package com.ss.android.ugc.aweme.album.als.search.holder;

import X.C765500Tth;
import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AlbumSearchTagLinearLayoutManager extends LinearLayoutManager {
    public final Lazy a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumSearchTagLinearLayoutManager(Context context) {
        super(context, 0, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(65));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
        if (findViewByPosition(i) == null) {
            super.scrollToPosition(i);
        } else {
            scrollToPositionWithOffset(i, (int) ((getWidth() / 2.0f) - (((Number) this.a.getValue()).intValue() + (r0.getMeasuredWidth() / 2.0f))));
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        final Context contextLIZIZ;
        if (recyclerView == null || (contextLIZIZ = recyclerView.getContext()) == null) {
            contextLIZIZ = C765500Tth.LIZIZ();
        }
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(contextLIZIZ) { // from class: X.0Qh3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextLIZIZ);
                Intrinsics.checkNotNullParameter(contextLIZIZ, "context");
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int calculateDtToFit(int i2, int i3, int i4, int i5, int i6) {
                return (i4 + ((i5 - i4) / 2)) - (i2 + ((i3 - i2) / 2));
            }
        };
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }
}
