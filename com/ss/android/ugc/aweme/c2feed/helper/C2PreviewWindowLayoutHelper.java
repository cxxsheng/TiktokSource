package com.ss.android.ugc.aweme.c2feed.helper;

import X.C0G0D;
import X.C1865690yXc;
import X.C1BJ1;
import X.C902903Ya;
import Y.AUListenerS213S0100000_29;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.Property;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.c2feed.helper.C2PreviewWindowLayoutHelper;
import com.ss.android.ugc.aweme.c2feed.ui.XTabContainerCustomViewPager;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewSmallWindowWithoutRefreshExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewWindowLayoutConfig;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2SwitchPreviewClickOptimizeExp;
import com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes42.dex */
public final class C2PreviewWindowLayoutHelper {
    public static final C2PreviewWindowLayoutHelper LIZ = new C2PreviewWindowLayoutHelper();
    public static final float LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final float LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final PathInterpolator LIZLLL = new PathInterpolator(0.33f, 1.0f, 0.68f, 1.0f);
    public static final DecelerateInterpolator LJ = new DecelerateInterpolator(2.0f);
    public static Float LJFF;
    public static Float LJI;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class WindowPreviewItemType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ WindowPreviewItemType[] $VALUES;
        public static final WindowPreviewItemType CONFIG_BUTTON;
        public static final WindowPreviewItemType LARGE_CARD;
        public static final WindowPreviewItemType SMALL_CARD;
        public static final WindowPreviewItemType TITLE;

        public static EnumEntries<WindowPreviewItemType> getEntries() {
            return $ENTRIES;
        }

        public static WindowPreviewItemType[] values() {
            return (WindowPreviewItemType[]) $VALUES.clone();
        }

        static {
            WindowPreviewItemType windowPreviewItemType = new WindowPreviewItemType("TITLE", 0);
            TITLE = windowPreviewItemType;
            WindowPreviewItemType windowPreviewItemType2 = new WindowPreviewItemType("LARGE_CARD", 1);
            LARGE_CARD = windowPreviewItemType2;
            WindowPreviewItemType windowPreviewItemType3 = new WindowPreviewItemType("SMALL_CARD", 2);
            SMALL_CARD = windowPreviewItemType3;
            WindowPreviewItemType windowPreviewItemType4 = new WindowPreviewItemType("CONFIG_BUTTON", 3);
            CONFIG_BUTTON = windowPreviewItemType4;
            WindowPreviewItemType[] windowPreviewItemTypeArr = {windowPreviewItemType, windowPreviewItemType2, windowPreviewItemType3, windowPreviewItemType4};
            $VALUES = windowPreviewItemTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(windowPreviewItemTypeArr);
        }

        public static WindowPreviewItemType valueOf(String str) {
            return (WindowPreviewItemType) Enum.valueOf(WindowPreviewItemType.class, str);
        }

        public WindowPreviewItemType(String str, int i) {
        }
    }

    public static long LIZJ() {
        Long lValueOf = Long.valueOf((long) (C0G0D.LJFF(C2PreviewWindowLayoutConfig.LIZIZ().LIZ()) * 1000));
        if (lValueOf.longValue() > 0) {
            return lValueOf.longValue();
        }
        return 300L;
    }

    public static long LJIIJ() {
        Long lValueOf = Long.valueOf((long) (C0G0D.LJFF(C2PreviewWindowLayoutConfig.LIZIZ().LJIIL()) * 1000));
        if (lValueOf.longValue() > 0) {
            return lValueOf.longValue();
        }
        return 300L;
    }

    public static View LJFF(Context context) {
        if (context == null) {
            return new View(context);
        }
        View view = new View(context);
        String strLJII = C2PreviewWindowLayoutConfig.LIZIZ().LJII();
        if (strLJII == null) {
            strLJII = "#000000";
        }
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLJII));
        view.setAlpha(C2PreviewWindowLayoutConfig.LJ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, -1));
        C2MoveAnimHelper.LIZ.getClass();
        ViewExtensionFunctionsKt.setMargin(view, 0, 0, 0, C2MoveAnimHelper.LJIILJJIL());
        return view;
    }

    public static View LJIIIZ(Context context) throws Throwable {
        if (context == null) {
            return new View(context);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d157a, null, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new FrameLayout.LayoutParams(-1, -1));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4___res_0x7f0acadd);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0608c3));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
            C2MoveAnimHelper.LIZ.getClass();
            ViewExtensionFunctionsKt.setMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0, C2MoveAnimHelper.LJIILLIIL(), 0, C2MoveAnimHelper.LJIILJJIL());
            if (((Boolean) C2PreviewSmallWindowWithoutRefreshExp.LIZ.getValue()).booleanValue()) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4_6_res_0x7f0acad7);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            C2MoveAnimHelper.LIZ.getClass();
            C2MoveAnimHelper.LJJIFFI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4_7_res_0x7f0acad8);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            C2MoveAnimHelper.LIZ.getClass();
            C2MoveAnimHelper.LJJIFFI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        }
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static long LIZLLL(Boolean bool, Boolean bool2) {
        Boolean bool3 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool2, bool3)) {
            if (Intrinsics.areEqual(bool, bool3)) {
                return 150L;
            }
            Long lValueOf = Long.valueOf((long) (C0G0D.LJFF(C2PreviewWindowLayoutConfig.LIZIZ().LIZIZ()) * 1000));
            if (lValueOf.longValue() > 0) {
                return lValueOf.longValue();
            }
            return 300L;
        }
        return 300L;
    }

    public static long LJIIJJI(Boolean bool, Boolean bool2) {
        Boolean bool3 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool2, bool3)) {
            if (Intrinsics.areEqual(bool, bool3)) {
                return 150L;
            }
            Long lValueOf = Long.valueOf((long) (C0G0D.LJFF(C2PreviewWindowLayoutConfig.LIZIZ().LJIILIIL()) * 1000));
            if (lValueOf.longValue() > 0) {
                return lValueOf.longValue();
            }
            return 200L;
        }
        return 200L;
    }

    public static FrameLayout.LayoutParams LIZIZ(View configButton, FrameLayout frameLayout) {
        int screenHeight;
        int screenWidth;
        Intrinsics.checkNotNullParameter(configButton, "configButton");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        C2PreviewWindowLayoutHelper c2PreviewWindowLayoutHelper = LIZ;
        if (frameLayout != null) {
            screenHeight = frameLayout.getHeight();
        } else {
            screenHeight = ScreenUtils.getScreenHeight(configButton.getContext());
        }
        WindowPreviewItemType windowPreviewItemType = WindowPreviewItemType.CONFIG_BUTTON;
        c2PreviewWindowLayoutHelper.getClass();
        int iLJIILIIL = (int) LJIILIIL(screenHeight, windowPreviewItemType);
        if (frameLayout != null) {
            screenWidth = frameLayout.getWidth();
        } else {
            screenWidth = ScreenUtils.getScreenWidth(configButton.getContext());
        }
        layoutParams.setMargins((int) LJIILJJIL(screenWidth, windowPreviewItemType), iLJIILIIL, 0, 0);
        layoutParams.gravity = 8388659;
        return layoutParams;
    }

    public static FrameLayout.LayoutParams LJIIL(DuxTextView titleView, FrameLayout frameLayout) {
        int screenHeight;
        int screenWidth;
        Intrinsics.checkNotNullParameter(titleView, "titleView");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        C2PreviewWindowLayoutHelper c2PreviewWindowLayoutHelper = LIZ;
        if (frameLayout != null) {
            screenHeight = frameLayout.getHeight();
        } else {
            screenHeight = ScreenUtils.getScreenHeight(titleView.getContext());
        }
        WindowPreviewItemType windowPreviewItemType = WindowPreviewItemType.TITLE;
        c2PreviewWindowLayoutHelper.getClass();
        int iLJIILIIL = (int) LJIILIIL(screenHeight, windowPreviewItemType);
        if (frameLayout != null) {
            screenWidth = frameLayout.getWidth();
        } else {
            screenWidth = ScreenUtils.getScreenWidth(titleView.getContext());
        }
        layoutParams.setMargins((int) LJIILJJIL(screenWidth, windowPreviewItemType), iLJIILIIL, 0, 0);
        layoutParams.gravity = 8388659;
        return layoutParams;
    }

    public static float LJIILJJIL(int i, WindowPreviewItemType windowPreviewItemType) {
        AhaUtil.Companion.getClass();
        int iLIZ = C1865690yXc.LIZ(80.0f);
        int iLIZ2 = C1865690yXc.LIZ(12.0f);
        int i2 = C1BJ1.LIZ[windowPreviewItemType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        return (i - iLIZ) - ((i * (1 - 0.82f)) / 2.0f);
                    }
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                return iLIZ2;
            }
        }
        return (i * (1 - 0.82f)) / 2.0f;
    }

    public static float LJIILIIL(int i, WindowPreviewItemType windowPreviewItemType) {
        C2ViewHelper.LIZ.getClass();
        int iLJII = C2ViewHelper.LJII(null);
        int iLJ = C2ViewHelper.LJ();
        C2MoveAnimHelper.LIZ.getClass();
        float fLJIILLIIL = C2MoveAnimHelper.LJIILLIIL() * 0.82f;
        float fLJIILLIIL2 = C2MoveAnimHelper.LJIILLIIL() * 0.24f;
        float f = i;
        float fLJIILJJIL = ((0.82f * f) - fLJIILLIIL) - (C2MoveAnimHelper.LJIILJJIL() * 0.82f);
        float fLJIILJJIL2 = ((f * 0.24f) - fLJIILLIIL2) - (C2MoveAnimHelper.LJIILJJIL() * 0.24f);
        AhaUtil.Companion.getClass();
        int iLIZ = C1865690yXc.LIZ(28.0f);
        int iLIZ2 = C1865690yXc.LIZ(12.0f);
        int iLIZ3 = C1865690yXc.LIZ(20.0f);
        float f2 = (((((i - iLJII) - iLJ) - iLIZ3) - iLIZ) - fLJIILJJIL) / 2.0f;
        int i2 = C1BJ1.LIZ[windowPreviewItemType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3 && i2 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                return iLJII + f2;
            }
            return (((i - iLJ) - fLJIILJJIL2) - iLIZ2) - fLJIILLIIL2;
        }
        return (((iLJII + f2) + iLIZ) + iLIZ3) - fLJIILLIIL;
    }

    public static ObjectAnimator LJ(View mask, C2PreviewViewModel c2PreviewViewModel, boolean z) {
        float fLJ;
        MutableLiveData<Float> mutableLiveData;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(mask, "mask");
        float fLJ2 = C2PreviewWindowLayoutConfig.LJ();
        if (!z) {
            fLJ = C2PreviewWindowLayoutConfig.LJ();
            fLJ2 = 0.0f;
        } else {
            fLJ = 0.0f;
            mask.setAlpha(fLJ2);
            if (c2PreviewViewModel != null && (mutableLiveData = c2PreviewViewModel.f8792m) != null) {
                mutableLiveData.setValue(Float.valueOf(fLJ2));
            }
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(mask, (Property<View, Float>) View.ALPHA, fLJ2, fLJ);
        LIZ.getClass();
        objectAnimatorOfFloat.setDuration(LJIIJ() / 2);
        long jLJIIJ = LJIIJ();
        Float fLIZJ = C2PreviewWindowLayoutConfig.LIZIZ().LIZJ();
        if (fLIZJ != null) {
            fFloatValue = fLIZJ.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        float f = fFloatValue * 1000;
        float f2 = jLJIIJ - f;
        if (f2 > 0.0f && f > 0.0f) {
            objectAnimatorOfFloat.setDuration((long) f2);
            objectAnimatorOfFloat.setStartDelay((long) f);
        }
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        C902903Ya.LIZ(objectAnimatorOfFloat, new ALambdaS502S0200000_29(mask, c2PreviewViewModel, 9));
        objectAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(c2PreviewViewModel, 37));
        return objectAnimatorOfFloat;
    }

    public static ObjectAnimator[] LIZ(View refreshButton, XTabContainerCustomViewPager xTabContainerCustomViewPager, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(refreshButton, "refreshButton");
        if (xTabContainerCustomViewPager == null) {
            return new ObjectAnimator[0];
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(refreshButton, (Property<View, Float>) View.ALPHA, 0.0f);
        objectAnimatorOfFloat.setInterpolator(LIZLLL);
        LIZ.getClass();
        objectAnimatorOfFloat.setDuration(LIZLLL(bool, bool2));
        return new ObjectAnimator[]{objectAnimatorOfFloat};
    }

    public static ValueAnimator[] LJI(View single, View view, View view2, boolean z, int i, List list) {
        long jLJIIJ;
        long jLIZJ;
        boolean z2;
        List list2;
        float f;
        List list3;
        float f2;
        List list4 = list;
        Intrinsics.checkNotNullParameter(single, "single");
        Intrinsics.checkNotNullParameter(view, "double");
        if (z) {
            jLJIIJ = LIZJ();
        } else {
            jLJIIJ = LJIIJ();
        }
        if (z) {
            jLIZJ = LJIIJ();
        } else {
            jLIZJ = LIZJ();
        }
        C2MoveAnimHelper c2MoveAnimHelper = C2MoveAnimHelper.LIZ;
        c2MoveAnimHelper.getClass();
        Integer numValueOf = Integer.valueOf(C2MoveAnimHelper.LJIILJJIL() - i);
        if (numValueOf.intValue() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            numValueOf = null;
        }
        int iLJI = C0G0D.LJI(numValueOf);
        int iLJIIL = C2MoveAnimHelper.LJIIL();
        int iLJIILLIIL = C2MoveAnimHelper.LJIILLIIL();
        int iLJIIIZ = C2MoveAnimHelper.LJIIIZ();
        DecelerateInterpolator decelerateInterpolator = LJ;
        if (z) {
            list2 = list4;
        } else {
            list2 = null;
        }
        ValueAnimator valueAnimatorLIZLLL = C2MoveAnimHelper.LIZLLL(view2, iLJIIL, iLJIILLIIL, iLJIIIZ, iLJI, jLJIIJ, decelerateInterpolator, true, list2);
        float f3 = LIZIZ;
        if (z) {
            f = f3 / 0.24f;
        } else {
            f = f3 / 0.82f;
        }
        int iLJIILLIIL2 = C2MoveAnimHelper.LJIILLIIL();
        int iLJIILJJIL = C2MoveAnimHelper.LJIILJJIL();
        if (z) {
            list3 = null;
        } else {
            list3 = list4;
        }
        ValueAnimator valueAnimatorLIZIZ = C2MoveAnimHelper.LIZIZ(c2MoveAnimHelper, single, 0, 0, 0.0f, iLJIILLIIL2, iLJIILJJIL, f, jLIZJ, decelerateInterpolator, true, list3, 512);
        valueAnimatorLIZIZ.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1BJD
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Float f4;
                Intrinsics.checkNotNullParameter(it, "it");
                if (C2SwitchPreviewClickOptimizeExp.LIZIZ()) {
                    C2PreviewWindowLayoutHelper c2PreviewWindowLayoutHelper = C2PreviewWindowLayoutHelper.LIZ;
                    Object animatedValue = it.getAnimatedValue();
                    if (animatedValue instanceof Float) {
                        f4 = (Float) animatedValue;
                    } else {
                        f4 = null;
                    }
                    C2PreviewWindowLayoutHelper.LJFF = f4;
                }
            }
        });
        int iLJIILLIIL3 = C2MoveAnimHelper.LJIILLIIL() + i;
        Integer numValueOf2 = Integer.valueOf(C2MoveAnimHelper.LJIILJJIL() - i);
        if (numValueOf2.intValue() <= 0) {
            numValueOf2 = null;
        }
        int iLJI2 = C0G0D.LJI(numValueOf2);
        if (z) {
            f2 = f3 / 0.82f;
        } else {
            f2 = f3 / 0.24f;
        }
        if (!z) {
            list4 = null;
        }
        ValueAnimator valueAnimatorLIZIZ2 = C2MoveAnimHelper.LIZIZ(c2MoveAnimHelper, view, 0, 0, 0.0f, iLJIILLIIL3, iLJI2, f2, jLJIIJ, decelerateInterpolator, true, list4, 512);
        valueAnimatorLIZIZ2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1BJC
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Float f4;
                Intrinsics.checkNotNullParameter(it, "it");
                if (C2SwitchPreviewClickOptimizeExp.LIZIZ()) {
                    C2PreviewWindowLayoutHelper c2PreviewWindowLayoutHelper = C2PreviewWindowLayoutHelper.LIZ;
                    Object animatedValue = it.getAnimatedValue();
                    if (animatedValue instanceof Float) {
                        f4 = (Float) animatedValue;
                    } else {
                        f4 = null;
                    }
                    C2PreviewWindowLayoutHelper.LJI = f4;
                }
            }
        });
        return new ValueAnimator[]{valueAnimatorLIZLLL, valueAnimatorLIZIZ, valueAnimatorLIZIZ2};
    }

    public static ValueAnimator[] LJII(View single, View view, View view2, boolean z, Boolean bool, Boolean bool2, int i, boolean z2, List list) {
        long jLJIIJJI;
        long jLIZLLL;
        boolean z3;
        int iLJIILLIIL;
        List list2;
        float f;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        List list3;
        float f2;
        float fFloatValue4;
        float fFloatValue5;
        List list4 = list;
        Intrinsics.checkNotNullParameter(single, "single");
        Intrinsics.checkNotNullParameter(view, "double");
        if (z) {
            jLJIIJJI = LIZLLL(bool, bool2);
        } else {
            jLJIIJJI = LJIIJJI(bool, bool2);
        }
        if (z) {
            jLIZLLL = LJIIJJI(bool, bool2);
        } else {
            jLIZLLL = LIZLLL(bool, bool2);
        }
        C2MoveAnimHelper c2MoveAnimHelper = C2MoveAnimHelper.LIZ;
        c2MoveAnimHelper.getClass();
        Integer numValueOf = Integer.valueOf(C2MoveAnimHelper.LJIILJJIL() - i);
        if (numValueOf.intValue() > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            numValueOf = null;
        }
        int iLJI = C0G0D.LJI(numValueOf);
        if (view2 != null) {
            iLJIILLIIL = view2.getPaddingTop();
        } else {
            iLJIILLIIL = C2MoveAnimHelper.LJIILLIIL();
        }
        int iLJIIL = C2MoveAnimHelper.LJIIL();
        if (view2 != null) {
            iLJI = view2.getPaddingBottom();
        }
        int iLJIIIZ = C2MoveAnimHelper.LJIIIZ();
        DecelerateInterpolator decelerateInterpolator = LJ;
        if (z) {
            list2 = list4;
        } else {
            list2 = null;
        }
        ValueAnimator valueAnimatorLIZLLL = C2MoveAnimHelper.LIZLLL(view2, iLJIILLIIL, iLJIIL, iLJI, iLJIIIZ, jLJIIJJI, decelerateInterpolator, z2, list2);
        float f3 = LIZIZ;
        if (z) {
            f = f3 / 0.24f;
        } else {
            f = f3 / 0.82f;
        }
        float fLJIILLIIL = C2MoveAnimHelper.LJIILLIIL();
        Float f4 = LJFF;
        float fFloatValue6 = 1.0f;
        if (f4 != null) {
            fFloatValue = f4.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        int i2 = (int) (fLJIILLIIL * fFloatValue);
        float fLJIILJJIL = C2MoveAnimHelper.LJIILJJIL();
        Float f5 = LJFF;
        if (f5 != null) {
            fFloatValue2 = f5.floatValue();
        } else {
            fFloatValue2 = 1.0f;
        }
        int i3 = (int) (fLJIILJJIL * fFloatValue2);
        Float f6 = LJFF;
        if (f6 != null) {
            fFloatValue3 = f6.floatValue();
        } else {
            fFloatValue3 = 1.0f;
        }
        float f7 = f * fFloatValue3;
        if (z) {
            list3 = null;
        } else {
            list3 = list4;
        }
        ValueAnimator valueAnimatorLIZIZ = C2MoveAnimHelper.LIZIZ(c2MoveAnimHelper, single, i2, i3, f7, 0, 0, 0.0f, jLIZLLL, decelerateInterpolator, z2, list3, 512);
        int iLJIILLIIL2 = C2MoveAnimHelper.LJIILLIIL() + i;
        Integer numValueOf2 = Integer.valueOf(C2MoveAnimHelper.LJIILJJIL() - i);
        if (numValueOf2.intValue() <= 0) {
            numValueOf2 = null;
        }
        int iLJI2 = C0G0D.LJI(numValueOf2);
        if (z) {
            f2 = f3 / 0.82f;
        } else {
            f2 = f3 / 0.24f;
        }
        float f8 = iLJIILLIIL2;
        Float f9 = LJI;
        if (f9 != null) {
            fFloatValue4 = f9.floatValue();
        } else {
            fFloatValue4 = 1.0f;
        }
        int i4 = (int) (f8 * fFloatValue4);
        float f10 = iLJI2;
        Float f11 = LJI;
        if (f11 != null) {
            fFloatValue5 = f11.floatValue();
        } else {
            fFloatValue5 = 1.0f;
        }
        int i5 = (int) (f10 * fFloatValue5);
        Float f12 = LJI;
        if (f12 != null) {
            fFloatValue6 = f12.floatValue();
        }
        float f13 = f2 * fFloatValue6;
        if (!z) {
            list4 = null;
        }
        return new ValueAnimator[]{valueAnimatorLIZIZ, valueAnimatorLIZLLL, C2MoveAnimHelper.LIZIZ(c2MoveAnimHelper, view, i4, i5, f13, 0, 0, 0.0f, jLJIIJJI, decelerateInterpolator, z2, list4, 512)};
    }
}
