package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.C1372020lhN;
import X.C1372070lhS;
import X.C1372080lhT;
import X.InterfaceC1372170lhc;
import android.content.Context;
import android.util.TypedValue;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.editor.SubtitleRecyclerView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public final class HighLightLayoutManager extends LinearLayoutManager {
    public final SubtitleRecyclerView a;
    public final InterfaceC1372170lhc b;
    public boolean c;

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onScrollStateChanged(int i) {
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        C1372080lhT c1372080lhT;
        if (i == 1) {
            this.c = this.b.getPlayState();
            this.b.pause();
            return;
        }
        if (!this.a.a || i != 0 || (iFindFirstVisibleItemPosition = findFirstVisibleItemPosition()) > (iFindLastVisibleItemPosition = findLastVisibleItemPosition())) {
            return;
        }
        while (true) {
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.a.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
            if ((viewHolderFindViewHolderForAdapterPosition instanceof C1372080lhT) && (c1372080lhT = (C1372080lhT) viewHolderFindViewHolderForAdapterPosition) != null && c1372080lhT.b) {
                if (iFindFirstVisibleItemPosition == -1) {
                    return;
                }
                this.b.scrollToPosition(iFindFirstVisibleItemPosition);
                if (!this.c) {
                    return;
                }
                this.b.play();
                return;
            }
            if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                return;
            } else {
                iFindFirstVisibleItemPosition++;
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        final Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0BQi
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int calculateTimeForScrolling(int i2) {
                return 100;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int calculateDtToFit(int i2, int i3, int i4, int i5, int i6) {
                return (i4 - i2) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 46, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        };
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HighLightLayoutManager(SubtitleRecyclerView recyclerView, C1372070lhS adapter, Context context, C1372020lhN callback) {
        super(context, 1, false);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = recyclerView;
        this.b = callback;
    }
}
