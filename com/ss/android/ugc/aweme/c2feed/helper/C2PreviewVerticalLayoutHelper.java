package com.ss.android.ugc.aweme.c2feed.helper;

import X.C0G0D;
import X.C1865690yXc;
import X.C1921660zzt;
import X.C1BJ0;
import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewVerticalLayoutConfig;
import com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes42.dex */
public final class C2PreviewVerticalLayoutHelper {
    public static final C2PreviewVerticalLayoutHelper LIZ = new C2PreviewVerticalLayoutHelper();
    public static final float LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final PathInterpolator LIZJ = new PathInterpolator(0.33f, 1.0f, 0.68f, 1.0f);
    public static Float LIZLLL;
    public static Float LJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class VerticalPreviewItemType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ VerticalPreviewItemType[] $VALUES;
        public static final VerticalPreviewItemType BOTTOM_CARD;
        public static final VerticalPreviewItemType BUTTON;
        public static final VerticalPreviewItemType CONFIG_BUTTON;
        public static final VerticalPreviewItemType TITLE;
        public static final VerticalPreviewItemType TOP_CARD;

        public static EnumEntries<VerticalPreviewItemType> getEntries() {
            return $ENTRIES;
        }

        public static VerticalPreviewItemType[] values() {
            return (VerticalPreviewItemType[]) $VALUES.clone();
        }

        static {
            VerticalPreviewItemType verticalPreviewItemType = new VerticalPreviewItemType("TITLE", 0);
            TITLE = verticalPreviewItemType;
            VerticalPreviewItemType verticalPreviewItemType2 = new VerticalPreviewItemType("TOP_CARD", 1);
            TOP_CARD = verticalPreviewItemType2;
            VerticalPreviewItemType verticalPreviewItemType3 = new VerticalPreviewItemType("BOTTOM_CARD", 2);
            BOTTOM_CARD = verticalPreviewItemType3;
            VerticalPreviewItemType verticalPreviewItemType4 = new VerticalPreviewItemType("BUTTON", 3);
            BUTTON = verticalPreviewItemType4;
            VerticalPreviewItemType verticalPreviewItemType5 = new VerticalPreviewItemType("CONFIG_BUTTON", 4);
            CONFIG_BUTTON = verticalPreviewItemType5;
            VerticalPreviewItemType[] verticalPreviewItemTypeArr = {verticalPreviewItemType, verticalPreviewItemType2, verticalPreviewItemType3, verticalPreviewItemType4, verticalPreviewItemType5};
            $VALUES = verticalPreviewItemTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(verticalPreviewItemTypeArr);
        }

        public static VerticalPreviewItemType valueOf(String str) {
            return (VerticalPreviewItemType) Enum.valueOf(VerticalPreviewItemType.class, str);
        }

        public VerticalPreviewItemType(String str, int i) {
        }
    }

    public static long LIZIZ() {
        Long lValueOf = Long.valueOf((long) (C0G0D.LJFF(((C1921660zzt) C2PreviewVerticalLayoutConfig.LIZIZ.getValue()).LIZIZ()) * 1000));
        if (lValueOf.longValue() > 0) {
            return lValueOf.longValue();
        }
        return 300L;
    }

    public static int LJIIIZ(int i) {
        C2ViewHelper.LIZ.getClass();
        return (i - C2ViewHelper.LJII(null)) - C2ViewHelper.LJ();
    }

    public static long LIZJ(Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return 150L;
        }
        Long lValueOf = Long.valueOf((long) (C0G0D.LJFF(((C1921660zzt) C2PreviewVerticalLayoutConfig.LIZIZ.getValue()).LIZJ()) * 1000));
        if (lValueOf.longValue() > 0) {
            return lValueOf.longValue();
        }
        return 300L;
    }

    public static FrameLayout.LayoutParams LJ(View refreshButton, FrameLayout frameLayout) {
        int screenHeight;
        Intrinsics.checkNotNullParameter(refreshButton, "refreshButton");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        C2PreviewVerticalLayoutHelper c2PreviewVerticalLayoutHelper = LIZ;
        if (frameLayout != null) {
            screenHeight = frameLayout.getHeight();
        } else {
            screenHeight = ScreenUtils.getScreenHeight(refreshButton.getContext());
        }
        VerticalPreviewItemType verticalPreviewItemType = VerticalPreviewItemType.BUTTON;
        c2PreviewVerticalLayoutHelper.getClass();
        layoutParams.setMargins(0, (int) LJII(screenHeight, verticalPreviewItemType), 0, 0);
        layoutParams.gravity = 49;
        return layoutParams;
    }

    public static FrameLayout.LayoutParams LIZ(View configButton, FrameLayout frameLayout) {
        int screenHeight;
        int screenWidth;
        Intrinsics.checkNotNullParameter(configButton, "configButton");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        C2PreviewVerticalLayoutHelper c2PreviewVerticalLayoutHelper = LIZ;
        if (frameLayout != null) {
            screenHeight = frameLayout.getHeight();
        } else {
            screenHeight = ScreenUtils.getScreenHeight(configButton.getContext());
        }
        VerticalPreviewItemType verticalPreviewItemType = VerticalPreviewItemType.CONFIG_BUTTON;
        c2PreviewVerticalLayoutHelper.getClass();
        int iLJII = (int) LJII(screenHeight, verticalPreviewItemType);
        if (frameLayout != null) {
            screenWidth = frameLayout.getWidth();
        } else {
            screenWidth = ScreenUtils.getScreenWidth(configButton.getContext());
        }
        layoutParams.setMargins((int) LJIIIIZZ(screenWidth, verticalPreviewItemType), iLJII, 0, 0);
        layoutParams.gravity = 8388659;
        return layoutParams;
    }

    public static FrameLayout.LayoutParams LJI(DuxTextView titleView, FrameLayout frameLayout) {
        int screenHeight;
        int screenWidth;
        Intrinsics.checkNotNullParameter(titleView, "titleView");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        C2PreviewVerticalLayoutHelper c2PreviewVerticalLayoutHelper = LIZ;
        if (frameLayout != null) {
            screenHeight = frameLayout.getHeight();
        } else {
            screenHeight = ScreenUtils.getScreenHeight(titleView.getContext());
        }
        VerticalPreviewItemType verticalPreviewItemType = VerticalPreviewItemType.TITLE;
        c2PreviewVerticalLayoutHelper.getClass();
        int iLJII = (int) LJII(screenHeight, verticalPreviewItemType);
        if (frameLayout != null) {
            screenWidth = frameLayout.getWidth();
        } else {
            screenWidth = ScreenUtils.getScreenWidth(titleView.getContext());
        }
        layoutParams.setMargins((int) LJIIIIZZ(screenWidth, verticalPreviewItemType), iLJII, 0, 0);
        layoutParams.gravity = 8388659;
        return layoutParams;
    }

    public static float LJII(int i, VerticalPreviewItemType itemType) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        C2ViewHelper.LIZ.getClass();
        int iLJII = C2ViewHelper.LJII(null);
        int iLJ = (i - iLJII) - C2ViewHelper.LJ();
        float f3 = iLJ;
        float f4 = 0.03f * f3;
        float f5 = f3 * 0.78f;
        AhaUtil.Companion.getClass();
        int iLIZ = C1865690yXc.LIZ(28.0f);
        int iLIZ2 = C1865690yXc.LIZ(20.0f);
        int iLIZ3 = C1865690yXc.LIZ(40.0f);
        int iLIZ4 = C1865690yXc.LIZ(12.0f);
        int i2 = C1BJ0.LIZ[itemType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3 && i2 != 4) {
                    if (i2 == 5) {
                        f2 = iLJII;
                        f = (iLJ - iLIZ3) - iLIZ4;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    return iLJII + f4;
                }
            } else {
                return iLJII + f5;
            }
        } else {
            f = iLJII + f4 + iLIZ;
            f2 = iLIZ2;
        }
        return f2 + f;
    }

    public static float LJIIIIZZ(int i, VerticalPreviewItemType verticalPreviewItemType) {
        float f;
        float f2;
        float f3;
        int i2;
        AhaUtil.Companion.getClass();
        int iLIZ = C1865690yXc.LIZ(20.0f);
        int iLIZ2 = C1865690yXc.LIZ(80.0f);
        int iLIZ3 = C1865690yXc.LIZ(20.0f);
        int iLIZ4 = C1865690yXc.LIZ(140.0f);
        int i3 = C1BJ0.LIZ[verticalPreviewItemType.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 == 5) {
                            i2 = (i - iLIZ4) / 2;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        i2 = (i - iLIZ2) - iLIZ3;
                    }
                    return i2;
                }
                return iLIZ;
            }
            f = i;
            f2 = 1;
            f3 = 0.92f;
        } else {
            f = i;
            f2 = 1;
            f3 = 0.88f;
        }
        return (f * (f2 - f3)) / 2.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.animation.ValueAnimator[] LIZLLL(android.view.View r29, android.view.View r30, android.view.View r31, android.view.View r32) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2feed.helper.C2PreviewVerticalLayoutHelper.LIZLLL(android.view.View, android.view.View, android.view.View, android.view.View):android.animation.ValueAnimator[]");
    }

    public static ValueAnimator[] LJFF(View single, View view, View view2, View view3, Boolean bool) {
        int iRoundToInt;
        int paddingBottom;
        int iRoundToInt2;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        float fFloatValue5;
        float fFloatValue6;
        Intrinsics.checkNotNullParameter(single, "single");
        Intrinsics.checkNotNullParameter(view, "double");
        C2MoveAnimHelper c2MoveAnimHelper = C2MoveAnimHelper.LIZ;
        if (view2 != null) {
            iRoundToInt = view2.getPaddingTop();
        } else {
            iRoundToInt = (int) (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) / 0.88f);
        }
        c2MoveAnimHelper.getClass();
        int iLJIIL = C2MoveAnimHelper.LJIIL();
        if (view2 != null) {
            paddingBottom = view2.getPaddingBottom();
        } else {
            paddingBottom = 0;
        }
        int iLJIIIZ = C2MoveAnimHelper.LJIIIZ();
        long jLIZJ = LIZJ(bool);
        PathInterpolator pathInterpolator = LIZJ;
        c2MoveAnimHelper.getClass();
        ValueAnimator valueAnimatorLIZLLL = C2MoveAnimHelper.LIZLLL(view2, iRoundToInt, iLJIIL, paddingBottom, iLJIIIZ, jLIZJ, pathInterpolator, false, null);
        if (view3 != null) {
            iRoundToInt2 = view3.getPaddingTop();
        } else {
            C2ViewHelper.LIZ.getClass();
            iRoundToInt2 = (int) ((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) / 0.88f) - C2ViewHelper.LJII(null));
        }
        long jLIZJ2 = LIZJ(bool);
        c2MoveAnimHelper.getClass();
        ValueAnimator valueAnimatorLIZLLL2 = C2MoveAnimHelper.LIZLLL(view3, iRoundToInt2, 0, 0, 0, jLIZJ2, pathInterpolator, false, null);
        ValueAnimator valueAnimatorLJFF = C2MoveAnimHelper.LJFF(view2, 1.0f, LIZJ(bool), pathInterpolator);
        float fLJIILLIIL = C2MoveAnimHelper.LJIILLIIL();
        Float f = LIZLLL;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        int i = (int) (fLJIILLIIL * fFloatValue);
        float fLJIILJJIL = C2MoveAnimHelper.LJIILJJIL();
        Float f2 = LIZLLL;
        if (f2 != null) {
            fFloatValue2 = f2.floatValue();
        } else {
            fFloatValue2 = 1.0f;
        }
        int i2 = (int) (fLJIILJJIL * fFloatValue2);
        float f3 = LIZIZ;
        Float f4 = LIZLLL;
        if (f4 != null) {
            fFloatValue3 = f4.floatValue();
        } else {
            fFloatValue3 = 1.0f;
        }
        ValueAnimator valueAnimatorLIZIZ = C2MoveAnimHelper.LIZIZ(c2MoveAnimHelper, single, i, i2, f3 * fFloatValue3, 0, 0, 0.0f, LIZJ(bool), pathInterpolator, false, null, 3072);
        float fLJIILLIIL2 = C2MoveAnimHelper.LJIILLIIL();
        Float f5 = LJ;
        if (f5 != null) {
            fFloatValue4 = f5.floatValue();
        } else {
            fFloatValue4 = 1.0f;
        }
        int i3 = (int) (fLJIILLIIL2 * fFloatValue4);
        float fLJIILJJIL2 = C2MoveAnimHelper.LJIILJJIL();
        Float f6 = LJ;
        if (f6 != null) {
            fFloatValue5 = f6.floatValue();
        } else {
            fFloatValue5 = 1.0f;
        }
        int i4 = (int) (fLJIILJJIL2 * fFloatValue5);
        Float f7 = LJ;
        if (f7 != null) {
            fFloatValue6 = f7.floatValue();
        } else {
            fFloatValue6 = 1.0f;
        }
        return new ValueAnimator[]{valueAnimatorLIZIZ, valueAnimatorLIZLLL, C2MoveAnimHelper.LIZIZ(c2MoveAnimHelper, view, i3, i4, f3 * fFloatValue6, 0, 0, 0.0f, LIZJ(bool), pathInterpolator, false, null, 3072), valueAnimatorLJFF, valueAnimatorLIZLLL2};
    }
}
