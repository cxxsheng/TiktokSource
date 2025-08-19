package com.bytedance.dux.panel.header;

import X.C1111104Gc;
import X.C840620WrZ;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.divider.DuxDivider;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.tools.SimpleColorFilter;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.ALambdaS35S0001000_20;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes14.dex */
public class BasicPanelDefaultHeader extends BasicPanelHeader {
    public final AppCompatImageView LJII;
    public final TextView LJIIIIZZ;
    public final ImageView LJIIIZ;
    public final DuxDivider LJIIJ;
    public final View LJIIJJI;
    public final View LJIIL;
    public final View LJIILIIL;

    @Override // com.bytedance.dux.panel.header.BasicPanelHeader
    public final View LIZLLL() {
        return this.LJIILIIL;
    }

    public final ImageView getBackView() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.dux.panel.header.BasicPanelHeader
    public final String LIZJ() {
        return this.LJIIIIZZ.getText().toString();
    }

    @Deprecated(message = "use switchIconStyle instead", replaceWith = @ReplaceWith(expression = "switchIconStyle(iconColor, bgColor, needBg)", imports = {}))
    public final void LJIIIZ() {
        SimpleColorFilter simpleColorFilter = new SimpleColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LIZIZ(), R.color.ConstTextInverse));
        Drawable drawable = ContextCompat.getDrawable(LIZIZ(), R.drawable.__res_0x7f0817f9);
        this.LJIIIZ.setColorFilter(simpleColorFilter);
        this.LJII.setColorFilter(simpleColorFilter);
        this.LJIIIZ.setBackground(drawable);
        this.LJII.setBackground(drawable);
    }

    @Deprecated(message = "use switchIconStyle instead", replaceWith = @ReplaceWith(expression = "switchIconStyle(iconColor, bgColor, needBg)", imports = {}))
    public final void switchToBlackIconStyle() {
        SimpleColorFilter simpleColorFilter = new SimpleColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LIZIZ(), R.color.TextReverse));
        Drawable drawable = ContextCompat.getDrawable(LIZIZ(), R.drawable.__res_0x7f0817f8);
        this.LJIIIZ.setColorFilter(simpleColorFilter);
        this.LJII.setColorFilter(simpleColorFilter);
        this.LJIIIZ.setBackground(drawable);
        this.LJII.setBackground(drawable);
    }

    public final void LJI() {
        if (!this.LIZLLL) {
            return;
        }
        ALambdaS35S0001000_20 aLambdaS35S0001000_20 = new ALambdaS35S0001000_20(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        aLambdaS35S0001000_20.invoke(this.LJIIIZ);
        aLambdaS35S0001000_20.invoke(this.LJII);
        C1111104Gc.LIZJ(this.LJIIIIZZ, 17.0f);
    }

    public final void LJFF(int i) {
        this.LJIILIIL.setBackgroundColor(i);
    }

    public final void setTitleColor(int i) {
        this.LJIIIIZZ.setTextColor(i);
    }

    public final void showDivider(boolean z) {
        ViewExtensionsKt.LJIIIIZZ(this.LJIIJ);
    }

    public final void setTypeface(Typeface typeface) {
        Intrinsics.checkNotNullParameter(typeface, "typeface");
        this.LJIIIIZZ.setTypeface(typeface);
    }

    public final void setOnCloseClickListener(View.OnClickListener onClickListener) {
        ViewExtensionsKt.expandTouchArea(this.LJII, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJII, onClickListener);
    }

    public final void setTitleSize(float f, int i) {
        this.LJIIIIZZ.setTextSize(i, f);
    }

    public final void setTitle(CharSequence charSequence, int i) {
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        setTitle$default(this, charSequence, null, null, 6, null);
        this.LJIIIIZZ.setGravity(i);
    }

    public final void LJII(CharSequence charSequence, Drawable drawable, Boolean bool) {
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        this.LJIIIIZZ.setText(charSequence);
        if (drawable != null) {
            drawable.setBounds(0, 0, 70, 70);
        }
        this.LJIIIIZZ.setCompoundDrawables(drawable, null, null, null);
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            this.LJIIIIZZ.setTypeface(Typeface.defaultFromStyle(1));
        }
    }

    public final void LJIIIIZZ(Integer num, Integer num2, boolean z) {
        if (num != null) {
            ColorStateList colorStateList = ContextCompat.getColorStateList(LIZIZ(), num.intValue());
            this.LJIIIZ.setImageTintList(colorStateList);
            this.LJII.setImageTintList(colorStateList);
        }
        Drawable drawable = null;
        if (!z) {
            this.LJIIIZ.setBackground(null);
            this.LJII.setBackground(null);
            return;
        }
        if (num2 != null) {
            ColorStateList colorStateList2 = ContextCompat.getColorStateList(LIZIZ(), num2.intValue());
            Drawable drawable2 = ContextCompat.getDrawable(LIZIZ(), R.drawable.__res_0x7f081845);
            if (drawable2 != null) {
                Intrinsics.checkNotNull(drawable2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                ((GradientDrawable) drawable2).setColor(colorStateList2);
                drawable = drawable2;
            }
            this.LJIIIZ.setBackground(drawable);
            this.LJII.setBackground(drawable);
        }
    }

    public static /* synthetic */ void setTitle$default(BasicPanelDefaultHeader basicPanelDefaultHeader, CharSequence charSequence, Drawable drawable, Boolean bool, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                drawable = null;
            }
            if ((i & 4) != 0) {
                bool = Boolean.FALSE;
            }
            basicPanelDefaultHeader.LJII(charSequence, drawable, bool);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTitle");
    }

    public static /* synthetic */ void switchIconStyle$default(BasicPanelDefaultHeader basicPanelDefaultHeader, Integer num, Integer num2, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                num = null;
            }
            if ((i & 2) != 0) {
                num2 = null;
            }
            basicPanelDefaultHeader.LJIIIIZZ(num, num2, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: switchIconStyle");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BasicPanelDefaultHeader(Context context, View.OnClickListener onClickListener, CharSequence charSequence, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z3 = z2;
        boolean z4 = z;
        CharSequence charSequence2 = charSequence;
        View.OnClickListener onClickListener2 = (i & 2) != 0 ? null : onClickListener;
        charSequence2 = (i & 4) != 0 ? null : charSequence2;
        z4 = (i & 8) != 0 ? false : z4;
        z3 = (i & 16) != 0 ? false : z3;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, z4, z3, 0);
        final View viewInflate = View.inflate(BasicPanelHeader.LIZ(this, context), R.layout.__res_0x7f0d0be5, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.LJIILIIL = viewInflate;
        C840620WrZ.LIZ(R.attr.__res_0x7f040539, R.dimen.__res_0x7f070511, LIZIZ());
        viewInflate.setBackgroundColor(0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJII = appCompatImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIIIIZZ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iv_back);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJIIIZ = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJIIJ = (DuxDivider) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j70);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJIIJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qfn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.LJIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, layoutParams);
            float f = 12;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            if (onClickListener2 != null) {
                setOnCloseClickListener(onClickListener2);
            }
            if (!TextUtils.isEmpty(charSequence2)) {
                Intrinsics.checkNotNull(charSequence2);
                setTitle$default(this, charSequence2, null, null, 6, null);
            }
            if (ViewCompat.isAttachedToWindow(viewInflate)) {
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                ViewExtensionsKt.increaseHitAreaForViews(viewInflate, iRoundToInt, iRoundToInt, imageView, appCompatImageView);
            } else {
                viewInflate.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0WrX
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View view) {
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View view) {
                        viewInflate.removeOnAttachStateChangeListener(this);
                        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        BasicPanelDefaultHeader basicPanelDefaultHeader = this;
                        ViewExtensionsKt.increaseHitAreaForViews(basicPanelDefaultHeader.LJIILIIL, iRoundToInt2, iRoundToInt2, basicPanelDefaultHeader.LJIIIZ, basicPanelDefaultHeader.LJII);
                    }
                });
            }
            LJI();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }
}
