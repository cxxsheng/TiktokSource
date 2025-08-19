package com.ss.android.ugc.aweme.closefriends.feed.utils;

import X.C1400530mRM;
import X.C1400540mRN;
import X.C1400550mRO;
import X.C1400560mRP;
import X.C14HE;
import X.C2045407t3;
import X.InterfaceC1400570mRQ;
import X.InterfaceC1400590mRS;
import X.InterfaceC1400690mRc;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentResizeUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC1400570mRQ LIZIZ(InterfaceC1400690mRc interfaceC1400690mRc) {
        InterfaceC1400570mRQ interfaceC1400570mRQLIZJ = null;
        if (interfaceC1400690mRc != null) {
            if (!(interfaceC1400690mRc instanceof InterfaceC1400590mRS)) {
                interfaceC1400690mRc = null;
            }
            InterfaceC1400590mRS interfaceC1400590mRS = (InterfaceC1400590mRS) interfaceC1400690mRc;
            if (interfaceC1400590mRS != null) {
                interfaceC1400570mRQLIZJ = interfaceC1400590mRS.LIZJ();
            }
        }
        if (!Intrinsics.areEqual(interfaceC1400570mRQLIZJ, C1400540mRN.LIZ)) {
            C1400560mRP c1400560mRP = C1400560mRP.LIZ;
            if (!Intrinsics.areEqual(interfaceC1400570mRQLIZJ, c1400560mRP)) {
                C1400550mRO c1400550mRO = C1400550mRO.LIZ;
                if (!Intrinsics.areEqual(interfaceC1400570mRQLIZJ, c1400550mRO) && (interfaceC1400570mRQLIZJ instanceof C1400530mRM) && ((C1400530mRM) interfaceC1400570mRQLIZJ).LIZ < 0.875f) {
                    return c1400560mRP;
                }
                return c1400550mRO;
            }
        }
        return C1400560mRP.LIZ;
    }

    public static void LIZLLL(View view, InterfaceC1400690mRc interfaceC1400690mRc) {
        View view2;
        ViewGroup.LayoutParams layoutParams;
        if (view != null && view.getContext() != null) {
            Object parent = view.getParent();
            if (!(parent instanceof ViewGroup) || (view2 = (View) parent) == null || (layoutParams = view.getLayoutParams()) == null) {
                return;
            }
            if (view2.getWidth() > 0 && view2.getHeight() > 0) {
                view2.getWidth();
                view2.getHeight();
                Context context = view.getContext();
                Pair pairLIZJ = LIZJ(interfaceC1400690mRc, context, ScreenUtils.getScreenWidth2(context), C14HE.LJIJI);
                layoutParams.width = ((Number) pairLIZJ.getFirst()).intValue();
                layoutParams.height = ((Number) pairLIZJ.getSecond()).intValue();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                return;
            }
            C2045407t3.LIZ(view2, new ALambdaS554S0200000_29(view, interfaceC1400690mRc, 19));
        }
    }

    public static Pair LIZ(InterfaceC1400690mRc interfaceC1400690mRc, int i, int i2) {
        float value = LIZIZ(interfaceC1400690mRc).getValue();
        int i3 = (int) (i / value);
        if (i3 <= i2) {
            return TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i3));
        }
        return TuplesKt.to(Integer.valueOf((int) (i2 * value)), Integer.valueOf(i2));
    }

    public static void LJ(View view, VerticalViewPager verticalViewPager, InterfaceC1400690mRc interfaceC1400690mRc) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || view.getContext() == null || verticalViewPager == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        Pair pairLIZJ = LIZJ(interfaceC1400690mRc, view.getContext(), ScreenUtils.getScreenWidth2(view.getContext()), ScreenUtils.getScreenHeight(view.getContext()));
        layoutParams.width = ((Number) pairLIZJ.getFirst()).intValue();
        layoutParams.height = ((Number) pairLIZJ.getSecond()).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public static void LJFF(View view, VerticalViewPager verticalViewPager, InterfaceC1400690mRc interfaceC1400690mRc) {
        ViewGroup.LayoutParams layoutParams;
        int screenWidth2;
        int screenHeight;
        if (view == null || view.getContext() == null || verticalViewPager == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        if (verticalViewPager.getWidth() > 0) {
            screenWidth2 = verticalViewPager.getWidth();
        } else {
            screenWidth2 = ScreenUtils.getScreenWidth2(view.getContext());
        }
        if (verticalViewPager.getHeight() > 0) {
            screenHeight = verticalViewPager.getHeight();
        } else {
            screenHeight = ScreenUtils.getScreenHeight(view.getContext());
        }
        view.getContext();
        Pair pairLIZ = LIZ(interfaceC1400690mRc, screenWidth2, screenHeight);
        layoutParams.width = ((Number) pairLIZ.getFirst()).intValue();
        layoutParams.height = ((Number) pairLIZ.getSecond()).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(android.view.View r6, android.view.View r7, X.InterfaceC1400690mRc r8) {
        /*
            if (r6 == 0) goto Ld1
            android.content.Context r0 = r6.getContext()
            if (r0 == 0) goto Ld1
            if (r7 != 0) goto Lb
            return
        Lb:
            android.view.ViewParent r3 = r6.getParent()
            boolean r0 = r3 instanceof android.view.ViewGroup
            r4 = 0
            if (r0 == 0) goto Ld0
            android.view.View r3 = (android.view.View) r3
            if (r3 == 0) goto Ld0
            android.view.ViewGroup$LayoutParams r2 = r6.getLayoutParams()
            if (r2 != 0) goto L1f
            return
        L1f:
            int r0 = r3.getWidth()
            if (r0 <= 0) goto Lc6
            int r0 = r3.getHeight()
            if (r0 <= 0) goto Lc6
            r6.getContext()
            int r5 = r7.getMeasuredWidth()
            int r3 = r7.getMeasuredHeight()
            X.0mRQ r0 = LIZIZ(r8)
            float r1 = r0.getValue()
            if (r8 == 0) goto Lbf
            boolean r0 = r8 instanceof X.InterfaceC1400590mRS
            if (r0 != 0) goto L45
            r8 = r4
        L45:
            X.0mRS r8 = (X.InterfaceC1400590mRS) r8
            if (r8 == 0) goto Lbf
            X.0mRQ r0 = r8.LIZJ()
            if (r0 == 0) goto Lbf
            float r0 = r0.getValue()
            java.lang.Float r4 = java.lang.Float.valueOf(r0)
        L57:
            float r0 = (float) r5
            float r0 = r0 / r1
            int r0 = (int) r0
            if (r0 > r3) goto Laf
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r3 = kotlin.TuplesKt.to(r1, r0)
        L68:
            java.lang.Object r0 = r3.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            java.lang.Object r0 = r3.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            r0.intValue()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            float r1 = (float) r1
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Float"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
            float r0 = r4.floatValue()
            float r1 = r1 / r0
            int r0 = (int) r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r3, r0)
            java.lang.Object r0 = r1.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r2.width = r0
            java.lang.Object r0 = r1.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r2.height = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r6, r2)
            return
        Laf:
            float r0 = (float) r3
            float r0 = r0 * r1
            int r0 = (int) r0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            kotlin.Pair r3 = kotlin.TuplesKt.to(r1, r0)
            goto L68
        Lbf:
            r0 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r4 = java.lang.Float.valueOf(r0)
            goto L57
        Lc6:
            kotlin.jvm.internal.ALambdaS303S0300000_29 r1 = new kotlin.jvm.internal.ALambdaS303S0300000_29
            r0 = 5
            r1.<init>(r6, r7, r8, r0)
            X.C2045407t3.LIZ(r3, r1)
            return
        Ld0:
            return
        Ld1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.feed.utils.MomentResizeUtil.LJI(android.view.View, android.view.View, X.0mRc):void");
    }

    public static Pair LIZJ(InterfaceC1400690mRc interfaceC1400690mRc, Context context, int i, int i2) {
        float value = LIZIZ(interfaceC1400690mRc).getValue();
        if ((context != null && ((PhotosScaleService.INSTANCE.isFlexibleScreen(context) && i > i2) || (PadCommonServiceImpl.LIZJ().isPad() && context.getResources().getConfiguration().orientation == 2))) || PadCommonServiceImpl.LIZJ().isPad() || IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            if (i > DimensUtilKt.LIZIZ(480)) {
                i = DimensUtilKt.LIZIZ(480);
            }
            return TuplesKt.to(Integer.valueOf(i), Integer.valueOf((int) (i / value)));
        }
        int i3 = (int) (i / value);
        if (i3 <= i2) {
            return TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i3));
        }
        return TuplesKt.to(Integer.valueOf((int) (i2 * value)), Integer.valueOf(i2));
    }
}
