package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes13.dex */
public final class UiSizeChangeExtKt {
    public static final void LJIILL(View view) {
        if ((view instanceof ViewGroup) && view != null) {
            ((ViewGroup) view).setClipChildren(false);
        }
    }

    public static final void LJIILLIIL(View view) {
        if ((view instanceof ViewGroup) && view != null) {
            ((ViewGroup) view).setClipToPadding(false);
        }
    }

    public static final View LJIJ(View view) {
        return LJIIL(view, -1, -2);
    }

    public static final View LIZ(View view) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 1;
        } else if (layoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) layoutParams).gravity = 1;
        } else if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.leftToLeft = 0;
            layoutParams2.rightToLeft = 0;
        } else if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams).addRule(14);
        }
        if (view == null) {
            return null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        return view;
    }

    public static final int dp(int i, Context context) {
        return (int) UIUtils.dip2Px(context, i);
    }

    public static final View LJIIZILJ(int i, View view) {
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        }
        return null;
    }

    public static void LIZIZ(View view, Float f) {
        LJI(LJIIZILJ(R.id.dvq, view), null, null, null, f, 1.0f);
    }

    public static final void LJIIJ(View view, Float f, Float f2) {
        LJIILJJIL(view, f, f2, 1.0f);
    }

    public static final View LJIIL(View view, Integer num, Integer num2) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (num != null) {
                layoutParams.width = num.intValue();
            }
            if (num2 != null) {
                layoutParams.height = num2.intValue();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            return view;
        }
        return null;
    }

    public static final void LIZJ(View view, int i, Float f, Float f2) {
        LIZLLL(view, i, f, f2, 1.0f);
    }

    public static void LJIIJJI(View view, Float f, Float f2, int i) {
        if ((i & 1) != 0) {
            f = null;
        }
        if ((i & 2) != 0) {
            f2 = null;
        }
        LJIILJJIL(view, f, f2, 1.0f);
    }

    public static final View LJIILJJIL(View view, Float f, Float f2, float f3) {
        ViewGroup.LayoutParams layoutParams;
        if ((f != null || f2 != null) && view != null && (layoutParams = view.getLayoutParams()) != null) {
            if (f != null) {
                layoutParams.width = (int) (((int) UIUtils.dip2Px(view.getContext(), f.floatValue())) * f3);
            }
            if (f2 != null) {
                layoutParams.height = (int) (((int) UIUtils.dip2Px(view.getContext(), f2.floatValue())) * f3);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        return view;
    }

    public static final void LIZLLL(View view, int i, Float f, Float f2, float f3) {
        LJIILJJIL(LJIIZILJ(i, view), f, f2, f3);
    }

    public static final void LJ(View view, Float f, Float f2, Float f3, Float f4) {
        LJI(view, f, f2, f3, f4, 1.0f);
    }

    public static final View LJIIIIZZ(View view, Float f, Float f2, Float f3, Float f4) {
        int iDip2Px;
        int paddingTop;
        int paddingRight;
        int paddingBottom;
        if (view == null) {
            return view;
        }
        if (f == null) {
            if (f2 == null && f3 == null && f4 == null) {
                return view;
            }
            iDip2Px = view.getPaddingLeft();
        } else {
            iDip2Px = (int) UIUtils.dip2Px(view.getContext(), f.floatValue());
        }
        int i = (int) (iDip2Px * 1.0f);
        if (f2 != null) {
            paddingTop = (int) UIUtils.dip2Px(view.getContext(), f2.floatValue());
        } else {
            paddingTop = view.getPaddingTop();
        }
        int i2 = (int) (paddingTop * 1.0f);
        if (f3 != null) {
            paddingRight = (int) UIUtils.dip2Px(view.getContext(), f3.floatValue());
        } else {
            paddingRight = view.getPaddingRight();
        }
        int i3 = (int) (paddingRight * 1.0f);
        if (f4 != null) {
            paddingBottom = (int) UIUtils.dip2Px(view.getContext(), f4.floatValue());
        } else {
            paddingBottom = view.getPaddingBottom();
        }
        view.setPadding(i, i2, i3, (int) (paddingBottom * 1.0f));
        return view;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJI(android.view.View r3, java.lang.Float r4, java.lang.Float r5, java.lang.Float r6, java.lang.Float r7, float r8) {
        /*
            r2 = 0
            if (r3 == 0) goto L7
            android.view.ViewGroup$LayoutParams r2 = r3.getLayoutParams()
        L7:
            boolean r0 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L6c
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            if (r2 == 0) goto L6c
            if (r4 != 0) goto L18
            if (r5 != 0) goto L1a
            if (r6 != 0) goto L42
            if (r7 != 0) goto L56
            return
        L18:
            if (r5 == 0) goto L2c
        L1a:
            float r1 = r5.floatValue()
            android.content.Context r0 = r3.getContext()
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r0, r1)
            int r0 = (int) r0
            float r0 = (float) r0
            float r0 = r0 * r8
            int r0 = (int) r0
            r2.topMargin = r0
        L2c:
            if (r4 == 0) goto L40
            float r1 = r4.floatValue()
            android.content.Context r0 = r3.getContext()
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r0, r1)
            int r0 = (int) r0
            float r0 = (float) r0
            float r0 = r0 * r8
            int r0 = (int) r0
            r2.leftMargin = r0
        L40:
            if (r6 == 0) goto L54
        L42:
            float r1 = r6.floatValue()
            android.content.Context r0 = r3.getContext()
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r0, r1)
            int r0 = (int) r0
            float r0 = (float) r0
            float r0 = r0 * r8
            int r0 = (int) r0
            r2.rightMargin = r0
        L54:
            if (r7 == 0) goto L68
        L56:
            float r1 = r7.floatValue()
            android.content.Context r0 = r3.getContext()
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r0, r1)
            int r0 = (int) r0
            float r0 = (float) r0
            float r0 = r0 * r8
            int r0 = (int) r0
            r2.bottomMargin = r0
        L68:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r3, r2)
            return
        L6c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt.LJI(android.view.View, java.lang.Float, java.lang.Float, java.lang.Float, java.lang.Float, float):void");
    }
}
