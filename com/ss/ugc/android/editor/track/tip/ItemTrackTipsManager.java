package com.ss.ugc.android.editor.track.tip;

import X.C0SW1;
import X.C501510Jes;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ItemTrackTipsManager {
    public final ViewGroup LIZ;
    public ImageView LIZIZ;
    public TextView LIZJ;
    public TextView LIZLLL;
    public TextView LJ;
    public final LinearLayout LJFF;
    public final RelativeLayout.LayoutParams LJI;
    public final ViewGroup.MarginLayoutParams LJII;
    public final ViewGroup.MarginLayoutParams LJIIIIZZ;
    public final ViewGroup.MarginLayoutParams LJIIIZ;
    public final ViewGroup.MarginLayoutParams LJIIJ;
    public int LJIIJJI;
    public int LJIIL;

    public final void LIZJ() {
        C501510Jes.LIZ(0L, new ALambdaS848S0100000_17(this, 1400));
    }

    public final Drawable LIZ() throws Resources.NotFoundException {
        Drawable drawable = this.LIZ.getContext().getResources().getDrawable(R.drawable.__res_0x7f080dd9);
        Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
        return drawable;
    }

    public final void LIZIZ() {
        TextView textView = this.LIZJ;
        if (textView != null) {
            this.LJI.width = this.LJIIL;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LJFF, textView);
            LIZJ();
        }
    }

    public ItemTrackTipsManager(ViewGroup container, ViewGroup frameLayout) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
        this.LIZ = container;
        LinearLayout linearLayout = new LinearLayout(container.getContext());
        this.LJFF = linearLayout;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        this.LJI = layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        this.LJII = marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams2.setMarginStart(10);
        this.LJIIIIZZ = marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3 = new ViewGroup.MarginLayoutParams(-2, -2);
        this.LJIIIZ = marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4 = new ViewGroup.MarginLayoutParams(-2, -2);
        this.LJIIJ = marginLayoutParams4;
        linearLayout.setOrientation(0);
        layoutParams.topMargin = C0SW1.LIZ(7.0f);
        layoutParams.addRule(5, frameLayout.getId());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        container.addView(linearLayout, layoutParams);
        marginLayoutParams3.leftMargin = C0SW1.LIZ(4.0f);
        marginLayoutParams.leftMargin = C0SW1.LIZ(4.0f);
        marginLayoutParams4.leftMargin = C0SW1.LIZ(4.0f);
        int dimensionPixelSize = container.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070ab4);
        marginLayoutParams4.height = dimensionPixelSize;
        marginLayoutParams.height = dimensionPixelSize;
        marginLayoutParams3.height = dimensionPixelSize;
        Integer num = ThemeStore.LJIIJ().LJJIJIIJIL;
        if (num != null) {
            num.intValue();
        }
    }

    public final void LIZLLL(int i, String text) {
        TextView textView;
        TextView textView2;
        int childCount;
        Intrinsics.checkNotNullParameter(text, "text");
        if (this.LIZJ == null) {
            TextView textView3 = new TextView(this.LIZ.getContext());
            this.LIZJ = textView3;
            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView3.getResources(), R.color.__res_0x7f060095));
            textView3.setBackground(LIZ());
            textView3.setTextSize(1, 8.0f);
            textView3.setGravity(17);
            textView3.setPadding(C0SW1.LIZ(4.0f), 0, C0SW1.LIZ(4.0f), 0);
            textView3.setCompoundDrawablePadding(C0SW1.LIZ(2.0f));
            textView3.setMaxLines(1);
        }
        TextView textView4 = this.LIZJ;
        if (textView4 != null) {
            this.LJI.width = this.LJIIL;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LJFF, textView4);
            ImageView imageView = this.LIZIZ;
            if (imageView != null) {
                LinearLayout linearLayout = this.LJFF;
                Intrinsics.checkNotNull(imageView);
                childCount = linearLayout.indexOfChild(imageView);
            } else {
                childCount = this.LJFF.getChildCount();
            }
            this.LJFF.addView(textView4, childCount, this.LJIIIZ);
            LIZJ();
        }
        if (!TextUtils.isEmpty(text) && (textView2 = this.LIZJ) != null) {
            textView2.setText(text);
        }
        if (i != 0 && (textView = this.LIZJ) != null) {
            textView.setCompoundDrawablesWithIntrinsicBounds(i, 0, 0, 0);
        }
    }
}
