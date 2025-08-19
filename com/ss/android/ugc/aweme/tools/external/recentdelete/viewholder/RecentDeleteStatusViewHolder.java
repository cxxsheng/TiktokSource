package com.ss.android.ugc.aweme.tools.external.recentdelete.viewholder;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.highperformanceview.layout.MeasureOnceFrameLayout;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class RecentDeleteStatusViewHolder extends RecyclerView.ViewHolder {
    public final Context a;
    public final int b;
    public final FrameLayout c;
    public boolean d;
    public boolean e;
    public final Lazy f;
    public final int g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final List<View> k;

    public final void h2(boolean z) {
        this.e = z;
        if (z) {
            this.c.setVisibility(0);
        } else {
            i2(null);
        }
    }

    public final void i2(View view) {
        int i;
        boolean z = true;
        if (!this.d) {
            Iterator<T> it = this.k.iterator();
            while (it.hasNext()) {
                this.c.addView((View) it.next());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, new RecyclerView.LayoutParams(-1, -2));
            this.d = true;
        }
        Iterator<T> it2 = this.k.iterator();
        while (true) {
            i = 8;
            if (!it2.hasNext()) {
                break;
            }
            View view2 = (View) it2.next();
            if (Intrinsics.areEqual(view2, view)) {
                view2.setVisibility(0);
                z = false;
            } else {
                view2.setVisibility(8);
            }
        }
        FrameLayout frameLayout = this.c;
        if (!z) {
            i = 0;
        }
        frameLayout.setVisibility(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RecentDeleteStatusViewHolder(Context context, int i) {
        super(new MeasureOnceFrameLayout(context, null));
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = i;
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
        this.c = (FrameLayout) view;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 980));
        this.f = lazy;
        this.g = ScreenUtils.getNavigationBarHeight(context);
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 982));
        this.h = lazy2;
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 983));
        this.i = lazy3;
        Lazy lazy4 = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 981));
        this.j = lazy4;
        Object value = lazy2.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Object value2 = lazy3.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        this.k = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{lazy.getValue(), value, value2, lazy4.getValue()});
    }
}
