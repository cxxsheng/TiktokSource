package com.ss.android.ugc.aweme.poi.player.ui.indicator;

import X.C1044620dBJ;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.player.ui.indicator.base.AbsPagerIndicatorAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS95S0201000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class PoiRecyclerIndicatorAdapter extends AbsPagerIndicatorAdapter {
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d299a, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0LZF
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        int indicatorColor;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i >= 0 && i < ((ArrayList) this.e).size()) {
            PoiPagerIndicator poiPagerIndicator = (PoiPagerIndicator) ((ArrayList) this.e).get(i);
            View view = holder.itemView;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = (int) poiPagerIndicator.getIndicatorSize();
                layoutParams.height = (int) poiPagerIndicator.getIndicatorSize();
            } else {
                layoutParams = new ViewGroup.LayoutParams((int) poiPagerIndicator.getIndicatorSize(), (int) poiPagerIndicator.getIndicatorSize());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            View view2 = holder.itemView;
            Drawable background = view2.getBackground();
            if (background != null) {
                GradientDrawable gradientDrawable = (GradientDrawable) background;
                gradientDrawable.setCornerRadius(poiPagerIndicator.getIndicatorRadius());
                if (i == this.f) {
                    indicatorColor = poiPagerIndicator.getIndicatorSelectedColor();
                } else {
                    indicatorColor = poiPagerIndicator.getIndicatorColor();
                }
                gradientDrawable.setColor(indicatorColor);
            } else {
                background = DrawableDslKt.shapeDrawable(new ALambdaS95S0201000_51(poiPagerIndicator, i, this, 5));
            }
            view2.setBackground(background);
            LLLLIL(i, holder);
            if (i == this.f) {
                if (this.g == 0.0f) {
                    this.g = poiPagerIndicator.getIndicatorSelectedSize();
                }
                if (this.a == 0) {
                    C1044620dBJ.LJJJZ(holder.itemView, (int) this.g);
                    return;
                } else {
                    C1044620dBJ.LJJJLL(holder.itemView, (int) this.g);
                    return;
                }
            }
            if (i == this.h) {
                if (this.a == 0) {
                    C1044620dBJ.LJJJZ(holder.itemView, (int) this.i);
                    return;
                } else {
                    C1044620dBJ.LJJJLL(holder.itemView, (int) this.i);
                    return;
                }
            }
            if (this.a == 0) {
                C1044620dBJ.LJJJZ(holder.itemView, (int) poiPagerIndicator.getIndicatorSize());
            } else {
                C1044620dBJ.LJJJLL(holder.itemView, (int) poiPagerIndicator.getIndicatorSize());
            }
        }
    }

    public PoiRecyclerIndicatorAdapter(int i, int i2, int i3, float f) {
        super(i, i2, i3, f);
    }
}
