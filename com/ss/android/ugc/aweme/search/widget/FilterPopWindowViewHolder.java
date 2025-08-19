package com.ss.android.ugc.aweme.search.widget;

import X.C1175930gb6;
import X.C1181040gjL;
import X.InterfaceC1181030gjK;
import X.InterfaceC1181090gjQ;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.search.widget.FilterPopWindowViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class FilterPopWindowViewHolder extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int e = 0;
    public final InterfaceC1181090gjQ a;
    public final Lazy b;
    public final Lazy c;
    public C1181040gjL d;

    public final RecyclerView h2() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    public final void i2(Context context) {
        this.d = new C1181040gjL(this.a, context, C1175930gb6.LIZ());
        C1181040gjL c1181040gjL = null;
        if (C1175930gb6.LIZ()) {
            C1181040gjL c1181040gjL2 = this.d;
            if (c1181040gjL2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timeAdapter");
                c1181040gjL2 = null;
            }
            c1181040gjL2.h = new InterfaceC1181030gjK() { // from class: X.0gjH
                @Override // X.InterfaceC1181030gjK
                public final void LIZ(final int i) {
                    if (this.LIZ.h2().getLayoutManager() instanceof GridLayoutManager) {
                        RecyclerView recyclerViewH2 = this.LIZ.h2();
                        final FilterPopWindowViewHolder filterPopWindowViewHolder = this.LIZ;
                        TimonTransmit.android_view_View_post(recyclerViewH2, new Runnable() { // from class: X.0gjI
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (filterPopWindowViewHolder.h2().getLayoutManager() instanceof GridLayoutManager) {
                                    RecyclerView.LayoutManager layoutManager = filterPopWindowViewHolder.h2().getLayoutManager();
                                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                                    ((GridLayoutManager) layoutManager).setSpanCount(i);
                                }
                                filterPopWindowViewHolder.h2().invalidateItemDecorations();
                            }
                        });
                    }
                }
            };
        }
        RecyclerView recyclerViewH2 = h2();
        C1181040gjL c1181040gjL3 = this.d;
        if (c1181040gjL3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeAdapter");
        } else {
            c1181040gjL = c1181040gjL3;
        }
        recyclerViewH2.setAdapter(c1181040gjL);
    }

    public final void j2(Context context) {
        if (C1175930gb6.LIZ()) {
            C1181040gjL c1181040gjL = this.d;
            C1181040gjL c1181040gjL2 = null;
            if (c1181040gjL == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timeAdapter");
                c1181040gjL = null;
            }
            if (c1181040gjL.f) {
                RecyclerView recyclerViewH2 = h2();
                C1181040gjL c1181040gjL3 = this.d;
                if (c1181040gjL3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("timeAdapter");
                } else {
                    c1181040gjL2 = c1181040gjL3;
                }
                recyclerViewH2.setLayoutManager(new GridLayoutManager(context, c1181040gjL2.c, 1, false));
                return;
            }
        }
        h2().setLayoutManager(new LinearLayoutManager(context, 0, false));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterPopWindowViewHolder(View itemView, InterfaceC1181090gjQ itemClickListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.a = itemClickListener;
        RecyclerView.ItemDecoration itemDecoration = new RecyclerView.ItemDecoration() { // from class: X.05Xm
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (parent.getLayoutManager() instanceof GridLayoutManager) {
                    RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                    int spanCount = ((GridLayoutManager) layoutManager).getSpanCount();
                    int i = childAdapterPosition % spanCount;
                    int iLIZ = (int) C938603ev.LIZ(4);
                    if (i == 0) {
                        outRect.right = iLIZ;
                    }
                    int i2 = spanCount - 1;
                    if (i == i2) {
                        outRect.left = iLIZ;
                    }
                    if (i != 0 && i != i2) {
                        outRect.right = iLIZ;
                        outRect.left = iLIZ;
                        return;
                    }
                    return;
                }
                outRect.right = (int) C938603ev.LIZ(8);
            }
        };
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 558));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(itemView, 1150));
        i2(itemView.getContext());
        j2(itemView.getContext());
        h2().addItemDecoration(itemDecoration);
    }
}
