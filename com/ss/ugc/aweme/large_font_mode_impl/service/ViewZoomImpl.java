package com.ss.ugc.aweme.large_font_mode_impl.service;

import X.InterfaceC955550are;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy;
import com.ss.ugc.aweme.large_font_mode_impl.service.ViewZoomImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes38.dex */
public final class ViewZoomImpl implements InterfaceC955550are {
    public static final ViewZoomImpl LIZ = new ViewZoomImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(352));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(353));

    public static FontMode LJ() {
        return (FontMode) LIZIZ.getValue();
    }

    @Override // X.InterfaceC955550are
    public final void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (((Boolean) LIZJ.getValue()).booleanValue() && LJ().getViewZoom() != 1.0f) {
            LJI(view, 1 / LJ().getViewZoom(), 1.0f, NoZoomStrategy.NO_VIEW_ZOOM, true, false, false);
        }
    }

    @Override // X.InterfaceC955550are
    public final float LIZIZ(Number num) {
        Intrinsics.checkNotNullParameter(num, "num");
        if (((Boolean) LIZJ.getValue()).booleanValue() && LJ().getViewZoom() != 1.0f) {
            return num.floatValue() / LJ().getViewZoom();
        }
        return num.floatValue();
    }

    public static void LJII(TextView textView, float f) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        float textSize = textView.getTextSize();
        float fDip2Px = UIUtils.dip2Px(textView.getContext(), UIUtils.px2dip(textView.getContext(), textSize) * f);
        if (textSize > 0.0f) {
            textView.setTextSize(0, fDip2Px);
        }
    }

    @Override // X.InterfaceC955550are
    public final void LIZJ(final ViewGroup view, final NoZoomStrategy noZoomStrategy) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(noZoomStrategy, "noZoomStrategy");
        if (((Boolean) LIZJ.getValue()).booleanValue() && LJ().getViewZoom() != 1.0f) {
            Object tag = view.getTag(R.id.n94);
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(tag, bool)) {
                view.setTag(R.id.n94, bool);
                view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.15je
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        float f = 1;
                        ViewZoomImpl.LJFF(ViewZoomImpl.LIZ, view, f / ViewZoomImpl.LJ().getViewZoom(), f / ViewZoomImpl.LJ().getFontScale(), noZoomStrategy, true, false, false, false, 224);
                    }
                });
                float f = 1;
                LJFF(this, view, f / LJ().getViewZoom(), f / LJ().getFontScale(), noZoomStrategy, true, false, false, false, 224);
            }
        }
    }

    @Override // X.InterfaceC955550are
    public final void LIZLLL(View view, float f, float f2, NoZoomStrategy noZoomStrategy, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(noZoomStrategy, "noZoomStrategy");
        if (view instanceof ViewGroup) {
            LJFF(this, (ViewGroup) view, f, f2, noZoomStrategy, z, z2, false, z3, 64);
        } else {
            LJI(view, f, f2, noZoomStrategy, z, z2, z3);
        }
    }

    public static void LJI(View view, float f, float f2, NoZoomStrategy noZoomStrategy, boolean z, boolean z2, boolean z3) {
        boolean z4;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(noZoomStrategy, "noZoomStrategy");
        Object tag = view.getTag(R.id.n93);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(tag, bool) && !z2) {
            return;
        }
        view.setTag(R.id.n93, bool);
        if (noZoomStrategy.getNoViewZoom()) {
            if (view.getLayoutParams() != null) {
                int i = view.getLayoutParams().width;
                int i2 = view.getLayoutParams().height;
                if (i > 0) {
                    view.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(i * f);
                }
                if (i2 > 0) {
                    view.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(i2 * f);
                }
            }
            if (!z3) {
                boolean z5 = false;
                if (((view.getPaddingStart() == view.getPaddingLeft() && view.getPaddingRight() == view.getPaddingEnd()) || (view.getPaddingLeft() == 0 && view.getPaddingRight() == 0 && (view.getPaddingStart() != 0 || view.getPaddingEnd() != 0))) && view.isPaddingRelative()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(view.getPaddingTop() * f);
                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(view.getPaddingBottom() * f);
                if (z4) {
                    view.setPaddingRelative(MathKt__MathJVMKt.roundToInt(view.getPaddingStart() * f), iRoundToInt, MathKt__MathJVMKt.roundToInt(view.getPaddingEnd() * f), iRoundToInt2);
                } else {
                    view.setPadding(MathKt__MathJVMKt.roundToInt(view.getPaddingLeft() * f), iRoundToInt, MathKt__MathJVMKt.roundToInt(view.getPaddingRight() * f), iRoundToInt2);
                }
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (((marginLayoutParams.leftMargin == marginLayoutParams.getMarginStart() && marginLayoutParams.rightMargin == marginLayoutParams.getMarginEnd()) || (marginLayoutParams.leftMargin == 0 && marginLayoutParams.rightMargin == 0 && (marginLayoutParams.getMarginStart() != 0 || marginLayoutParams.getMarginEnd() != 0))) && marginLayoutParams.isMarginRelative()) {
                        z5 = true;
                    }
                    marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(marginLayoutParams.topMargin * f);
                    marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(marginLayoutParams.bottomMargin * f);
                    marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(marginLayoutParams.leftMargin * f);
                    marginLayoutParams.rightMargin = MathKt__MathJVMKt.roundToInt(marginLayoutParams.rightMargin * f);
                    if (z5) {
                        marginLayoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(marginLayoutParams.getMarginStart() * f));
                        marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(marginLayoutParams.getMarginEnd() * f));
                    }
                }
            }
            if ((view instanceof TextView) && !noZoomStrategy.getIgnoreTextSize()) {
                LJII((TextView) view, f);
            }
        }
        if ((view instanceof TextView) && noZoomStrategy.getNoFontScale()) {
            LJII((TextView) view, f2);
        }
        if (z) {
            view.requestLayout();
        }
    }

    public static void LJFF(ViewZoomImpl viewZoomImpl, ViewGroup view, float f, float f2, NoZoomStrategy noZoomStrategy, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        boolean z5 = z3;
        boolean z6 = z4;
        NoZoomStrategy strategy = noZoomStrategy;
        float f3 = f2;
        if ((i & 4) != 0) {
            f3 = 1.0f;
        }
        if ((i & 8) != 0) {
            strategy = NoZoomStrategy.NO_VIEW_ZOOM;
        }
        boolean z7 = true;
        if ((i & 16) != 0) {
            z = true;
        }
        if ((i & 32) == 0) {
            z7 = z2;
        }
        if ((i & 64) != 0) {
            z5 = false;
        }
        if ((i & 128) != 0) {
            z6 = false;
        }
        viewZoomImpl.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        if (z7) {
            LJI(view, f, f3, strategy, false, z5, z6);
        }
        int childCount = view.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(view, i2);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
            boolean z8 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup;
            ViewZoomImpl viewZoomImpl2 = LIZ;
            if (z8) {
                LJFF(viewZoomImpl2, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, f, f3, strategy, false, false, z5, z6, 32);
            } else {
                LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, f, f3, strategy, false, z5, z6);
            }
        }
        if (z) {
            view.requestLayout();
        }
    }
}
