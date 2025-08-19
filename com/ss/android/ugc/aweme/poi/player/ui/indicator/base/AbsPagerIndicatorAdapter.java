package com.ss.android.ugc.aweme.poi.player.ui.indicator.base;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.ss.android.ugc.aweme.poi.player.ui.indicator.PoiPagerIndicator;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS95S0201000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public abstract class AbsPagerIndicatorAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final int a;
    public int b;
    public int c;
    public float d;
    public int f;
    public float g;
    public float i;
    public final List<PoiPagerIndicator> e = new ArrayList();
    public int h = -1;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.e).size();
    }

    public final void LLLLIL(int i, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        int i2 = this.b;
        if (i2 == Integer.MAX_VALUE) {
            holder.itemView.setAlpha(1.0f);
            return;
        }
        int iMax = Math.max(i2 / 2, 1);
        if (Math.abs(i - this.f) < iMax) {
            holder.itemView.setAlpha(1.0f);
        } else if (this.c > 0 && Math.abs(i - this.f) == iMax) {
            holder.itemView.setAlpha(this.d);
        } else {
            holder.itemView.setAlpha(0.0f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        float indicatorSize;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder(holder, i, payloads);
        if (i >= 0 && i < ((ArrayList) this.e).size()) {
            PoiPagerIndicator poiPagerIndicator = (PoiPagerIndicator) ((ArrayList) this.e).get(i);
            Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) payloads);
            if (!Intrinsics.areEqual(objFirstOrNull, "pay_loads_indicator_color") && !Intrinsics.areEqual(objFirstOrNull, "pay_loads_indicator_selected_color") && !Intrinsics.areEqual(objFirstOrNull, "pay_loads_indicator_radius")) {
                if (!Intrinsics.areEqual(objFirstOrNull, "pay_loads_indicator_size") && !Intrinsics.areEqual(objFirstOrNull, "pay_loads_indicator_factor")) {
                    if (Intrinsics.areEqual(objFirstOrNull, "pay_loads_indicator_visible_count") || Intrinsics.areEqual(objFirstOrNull, "pay_loads_indicator_edge_alpha_count") || Intrinsics.areEqual(objFirstOrNull, "pay_loads_indicator_edge_alpha")) {
                        LLLLIL(i, holder);
                        return;
                    }
                    return;
                }
                ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                if (i == this.f) {
                    indicatorSize = poiPagerIndicator.getIndicatorSelectedSize();
                } else {
                    indicatorSize = poiPagerIndicator.getIndicatorSize();
                }
                layoutParams2.width = (int) indicatorSize;
                layoutParams2.height = (int) poiPagerIndicator.getIndicatorSize();
                return;
            }
            holder.itemView.setBackground(DrawableDslKt.shapeDrawable(new ALambdaS95S0201000_51(poiPagerIndicator, i, this, 6)));
        }
    }

    public AbsPagerIndicatorAdapter(int i, int i2, int i3, float f) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
    }
}
