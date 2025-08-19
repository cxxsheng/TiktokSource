package com.ss.android.ugc.aweme.c2feed.helper;

import X.C0G0D;
import X.C1865690yXc;
import X.C1921650zzs;
import X.C2206931BIy;
import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewEntrySettingStyleExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewHorizontalLayoutConfig;
import com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes42.dex */
public final class C2PreviewHorizontalLayoutHelper {
    public static final C2PreviewHorizontalLayoutHelper LIZ = new C2PreviewHorizontalLayoutHelper();
    public static final float LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final PathInterpolator LIZJ = new PathInterpolator(0.33f, 1.0f, 0.68f, 1.0f);
    public static final PathInterpolator LIZLLL = new PathInterpolator(0.33f, 1.0f, 0.68f, 1.0f);
    public static final PathInterpolator LJ = new PathInterpolator(0.33f, 1.0f, 0.68f, 1.0f);
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(245));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(104));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(246));
    public static final int LJIIIIZZ;
    public static final int LJIIIZ;
    public static final int LJIIJ;
    public static final int LJIIJJI;
    public static final int LJIIL;
    public static final int LJIILIIL;
    public static Float LJIILJJIL;
    public static Float LJIILL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class HorizontalPreviewItemType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ HorizontalPreviewItemType[] $VALUES;
        public static final HorizontalPreviewItemType BUTTON;
        public static final HorizontalPreviewItemType LEFT_CARD;
        public static final HorizontalPreviewItemType LEFT_CONFIG_BUTTON;
        public static final HorizontalPreviewItemType LEFT_TITLE;
        public static final HorizontalPreviewItemType RIGHT_CARD;
        public static final HorizontalPreviewItemType RIGHT_CONFIG_BUTTON;
        public static final HorizontalPreviewItemType RIGHT_TITLE;

        public static EnumEntries<HorizontalPreviewItemType> getEntries() {
            return $ENTRIES;
        }

        public static HorizontalPreviewItemType[] values() {
            return (HorizontalPreviewItemType[]) $VALUES.clone();
        }

        static {
            HorizontalPreviewItemType horizontalPreviewItemType = new HorizontalPreviewItemType("RIGHT_TITLE", 0);
            RIGHT_TITLE = horizontalPreviewItemType;
            HorizontalPreviewItemType horizontalPreviewItemType2 = new HorizontalPreviewItemType("LEFT_TITLE", 1);
            LEFT_TITLE = horizontalPreviewItemType2;
            HorizontalPreviewItemType horizontalPreviewItemType3 = new HorizontalPreviewItemType("RIGHT_CARD", 2);
            RIGHT_CARD = horizontalPreviewItemType3;
            HorizontalPreviewItemType horizontalPreviewItemType4 = new HorizontalPreviewItemType("LEFT_CARD", 3);
            LEFT_CARD = horizontalPreviewItemType4;
            HorizontalPreviewItemType horizontalPreviewItemType5 = new HorizontalPreviewItemType("BUTTON", 4);
            BUTTON = horizontalPreviewItemType5;
            HorizontalPreviewItemType horizontalPreviewItemType6 = new HorizontalPreviewItemType("LEFT_CONFIG_BUTTON", 5);
            LEFT_CONFIG_BUTTON = horizontalPreviewItemType6;
            HorizontalPreviewItemType horizontalPreviewItemType7 = new HorizontalPreviewItemType("RIGHT_CONFIG_BUTTON", 6);
            RIGHT_CONFIG_BUTTON = horizontalPreviewItemType7;
            HorizontalPreviewItemType[] horizontalPreviewItemTypeArr = {horizontalPreviewItemType, horizontalPreviewItemType2, horizontalPreviewItemType3, horizontalPreviewItemType4, horizontalPreviewItemType5, horizontalPreviewItemType6, horizontalPreviewItemType7};
            $VALUES = horizontalPreviewItemTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(horizontalPreviewItemTypeArr);
        }

        public static HorizontalPreviewItemType valueOf(String str) {
            return (HorizontalPreviewItemType) Enum.valueOf(HorizontalPreviewItemType.class, str);
        }

        public HorizontalPreviewItemType(String str, int i) {
        }
    }

    public static boolean LIZ() {
        return ((Boolean) LJFF.getValue()).booleanValue();
    }

    public static Interpolator LIZJ() {
        if (LIZ()) {
            return LJ;
        }
        return null;
    }

    public static Interpolator LIZIZ() {
        if (((Boolean) LJI.getValue()).booleanValue()) {
            return LIZLLL;
        }
        if (LIZ()) {
            return LIZJ;
        }
        return null;
    }

    public static long LIZLLL() {
        Long lValueOf = Long.valueOf((long) (C0G0D.LJFF(((C1921650zzs) C2PreviewHorizontalLayoutConfig.LIZIZ.getValue()).LIZ()) * 1000));
        if (lValueOf.longValue() > 0) {
            return lValueOf.longValue();
        }
        if (LIZ()) {
            return 250L;
        }
        return 300L;
    }

    public static long LJ() {
        Long lValueOf = Long.valueOf((long) (C0G0D.LJFF(((C1921650zzs) C2PreviewHorizontalLayoutConfig.LIZIZ.getValue()).LIZIZ()) * 1000));
        if (lValueOf.longValue() > 0) {
            return lValueOf.longValue();
        }
        if (LIZ()) {
            return 250L;
        }
        return 300L;
    }

    public static ValueAnimator LJIILIIL() {
        if (LIZ()) {
            C2MoveAnimHelper c2MoveAnimHelper = C2MoveAnimHelper.LIZ;
            long jLJ = LJ();
            PathInterpolator pathInterpolator = LJ;
            c2MoveAnimHelper.getClass();
            return C2MoveAnimHelper.LJIIZILJ(jLJ, pathInterpolator);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    static {
        AhaUtil.Companion.getClass();
        LJIIIIZZ = C1865690yXc.LIZ(62.0f);
        LJIIIZ = C1865690yXc.LIZ(24.0f);
        LJIIJ = C1865690yXc.LIZ(8.0f);
        LJIIJJI = C1865690yXc.LIZ(8.0f);
        LJIIL = C1865690yXc.LIZ(16.0f);
        LJIILIIL = C1865690yXc.LIZ(663.0f);
    }

    public static int LJIIL(int i) {
        int i2;
        int i3;
        if (C2PreviewEntrySettingStyleExp.LIZIZ()) {
            if (i >= LJIILIIL) {
                i2 = LJIIL + LJIIIZ;
                i3 = LJIIJ;
            } else {
                i2 = LJIIJJI + LJIIIZ;
                i3 = LJIIJ;
            }
            return i2 + i3;
        }
        return 0;
    }

    public static FrameLayout.LayoutParams LJIIJJI(View configButton, FrameLayout frameLayout) {
        int screenHeight;
        Intrinsics.checkNotNullParameter(configButton, "configButton");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(LJIIIIZZ, LJIIIZ);
        C2PreviewHorizontalLayoutHelper c2PreviewHorizontalLayoutHelper = LIZ;
        if (frameLayout != null) {
            screenHeight = frameLayout.getHeight();
        } else {
            screenHeight = ScreenUtils.getScreenHeight(configButton.getContext());
        }
        HorizontalPreviewItemType horizontalPreviewItemType = HorizontalPreviewItemType.RIGHT_CONFIG_BUTTON;
        c2PreviewHorizontalLayoutHelper.getClass();
        int i = 0;
        layoutParams.setMargins(0, (int) LJFF(screenHeight, horizontalPreviewItemType), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        if (!C2PreviewEntrySettingStyleExp.LIZIZ()) {
            i = 8;
        }
        configButton.setVisibility(i);
        layoutParams.gravity = 8388661;
        return layoutParams;
    }

    public static float LJFF(int i, HorizontalPreviewItemType horizontalPreviewItemType) {
        boolean z;
        float f;
        int iLJIIL;
        C2MoveAnimHelper.LIZ.getClass();
        float fLJIILLIIL = C2MoveAnimHelper.LJIILLIIL() * 0.68f;
        float f2 = i;
        float fLJIILJJIL = ((0.68f * f2) - fLJIILLIIL) - (C2MoveAnimHelper.LJIILJJIL() * 0.68f);
        C2ViewHelper.LIZ.getClass();
        int iLJII = C2ViewHelper.LJII(null);
        float f3 = 2;
        float f4 = (f2 * 0.030000031f) / f3;
        AhaUtil.Companion.getClass();
        int iLIZ = C1865690yXc.LIZ(24.0f);
        int iLIZ2 = C1865690yXc.LIZ(12.0f);
        int iLIZ3 = C1865690yXc.LIZ(32.0f);
        int iIntValue = ((Number) LJII.getValue()).intValue();
        int iLIZ4 = C1865690yXc.LIZ(28.0f);
        int iLJ = (i - C2ViewHelper.LJ()) - iLJII;
        float f5 = iLIZ;
        float f6 = iLIZ2;
        float f7 = fLJIILJJIL + f5 + f6;
        float f8 = iLIZ3;
        float fLJIIL = iIntValue + f7 + f8 + LJIIL(iLJ);
        float fLJIIL2 = f7 + LJIIL(iLJ);
        float f9 = iLJ;
        float f10 = f9 - fLJIIL;
        float f11 = iLIZ4;
        float f12 = f10 - f11;
        if (f12 < 0.0f) {
            z = true;
            f = ((f9 - fLJIIL2) / f3) + iLJII;
        } else {
            z = false;
            float f13 = f10 / f3;
            float f14 = iLJII;
            if (f13 < f11) {
                f = f12 + f14;
            } else {
                f = f13 + f14;
            }
        }
        switch (C2206931BIy.LIZ[horizontalPreviewItemType.ordinal()]) {
            case 1:
                f = ((f + f5) + f6) - fLJIILLIIL;
                iLJIIL = LJIIL(iLJ);
                break;
            case 2:
                f = (((f + f5) + f6) + f4) - fLJIILLIIL;
                iLJIIL = LJIIL(iLJ);
                break;
            case 3:
                iLJIIL = LJIIL(iLJ);
                break;
            case 4:
                f += f4;
                iLJIIL = LJIIL(iLJ);
                break;
            case 5:
            case 6:
                if (z) {
                    return -1.0f;
                }
                f = f + f5 + f6 + fLJIILJJIL + f8;
                iLJIIL = LJIIL(iLJ);
                break;
            case 7:
                iLJIIL = LJIIJ;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return iLJIIL + f;
    }

    public static FrameLayout.LayoutParams LJII(View configButton, FrameLayout frameLayout) {
        int screenHeight;
        boolean z;
        int screenWidth;
        Intrinsics.checkNotNullParameter(configButton, "configButton");
        float f = 44;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        C2PreviewHorizontalLayoutHelper c2PreviewHorizontalLayoutHelper = LIZ;
        if (frameLayout != null) {
            screenHeight = frameLayout.getHeight();
        } else {
            screenHeight = ScreenUtils.getScreenHeight(configButton.getContext());
        }
        HorizontalPreviewItemType horizontalPreviewItemType = HorizontalPreviewItemType.LEFT_CONFIG_BUTTON;
        c2PreviewHorizontalLayoutHelper.getClass();
        int iLJFF = (int) LJFF(screenHeight, horizontalPreviewItemType);
        int i = 8;
        if (iLJFF < 0) {
            configButton.setVisibility(8);
        } else {
            IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
            if (iFoldCommonServiceDelegate.isFoldDevice() && iFoldCommonServiceDelegate.getFoldStatus() == 3 && iFoldCommonServiceDelegate.getFoldType() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (frameLayout != null) {
                screenWidth = frameLayout.getWidth();
            } else {
                screenWidth = ScreenUtils.getScreenWidth(configButton.getContext());
            }
            layoutParams.setMargins((int) LJI(screenWidth, HorizontalPreviewItemType.BUTTON, z), iLJFF, 0, 0);
            if (((Number) C2PreviewEntrySettingStyleExp.LIZ.getValue()).intValue() == 1) {
                i = 0;
            }
            configButton.setVisibility(i);
        }
        layoutParams.gravity = 8388659;
        return layoutParams;
    }

    public static FrameLayout.LayoutParams LJIIIZ(View refreshButton, FrameLayout frameLayout) {
        int screenHeight;
        boolean z;
        int screenWidth;
        int iRoundToInt;
        Intrinsics.checkNotNullParameter(refreshButton, "refreshButton");
        LIZ.getClass();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ((Number) LJII.getValue()).intValue());
        if (frameLayout != null) {
            screenHeight = frameLayout.getHeight();
        } else {
            screenHeight = ScreenUtils.getScreenHeight(refreshButton.getContext());
        }
        HorizontalPreviewItemType horizontalPreviewItemType = HorizontalPreviewItemType.BUTTON;
        int iLJFF = (int) LJFF(screenHeight, horizontalPreviewItemType);
        if (iLJFF < 0) {
            refreshButton.setVisibility(8);
        } else {
            IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
            if (iFoldCommonServiceDelegate.isFoldDevice() && iFoldCommonServiceDelegate.getFoldStatus() == 3 && iFoldCommonServiceDelegate.getFoldType() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (frameLayout != null) {
                screenWidth = frameLayout.getWidth();
            } else {
                screenWidth = ScreenUtils.getScreenWidth(refreshButton.getContext());
            }
            int iLJI = (int) LJI(screenWidth, horizontalPreviewItemType, z);
            if (((Number) C2PreviewEntrySettingStyleExp.LIZ.getValue()).intValue() == 1) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + iLJI + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt = iLJI;
            }
            layoutParams.setMargins(iRoundToInt, iLJFF, iLJI, 0);
            refreshButton.setVisibility(0);
        }
        layoutParams.gravity = 8388659;
        return layoutParams;
    }

    public static float LJI(int i, HorizontalPreviewItemType horizontalPreviewItemType, boolean z) {
        float f;
        float f2;
        AhaUtil.Companion.getClass();
        int iLIZ = C1865690yXc.LIZ(20.0f);
        int iLIZ2 = C1865690yXc.LIZ(20.0f);
        int iLIZ3 = C1865690yXc.LIZ(60.0f);
        if (z) {
            f = ((i - (iLIZ3 * 2)) * 0.05f) + iLIZ3;
        } else {
            f = i * 0.05f;
        }
        if (z) {
            f2 = ((i - (iLIZ3 * 2)) * 0.62f) + iLIZ3;
        } else {
            f2 = i * 0.62f;
        }
        switch (C2206931BIy.LIZ[horizontalPreviewItemType.ordinal()]) {
            case 1:
                return f2;
            case 2:
                return f;
            case 3:
                return f2 + iLIZ;
            case 4:
                return f + iLIZ;
            case 5:
            case 6:
                if (z) {
                    iLIZ2 += iLIZ3;
                }
                return iLIZ2;
            case 7:
                return 0.0f;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.widget.FrameLayout.LayoutParams LJIILJJIL(com.bytedance.dux.text.DuxTextView r6, com.ss.android.ugc.aweme.c2feed.helper.C2PreviewHorizontalLayoutHelper.HorizontalPreviewItemType r7, android.widget.FrameLayout r8) {
        /*
            java.lang.String r0 = "titleView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "itemType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            android.widget.FrameLayout$LayoutParams r3 = new android.widget.FrameLayout$LayoutParams
            r0 = -2
            r3.<init>(r0, r0)
            com.ss.android.ugc.aweme.c2feed.helper.C2PreviewHorizontalLayoutHelper r1 = com.ss.android.ugc.aweme.c2feed.helper.C2PreviewHorizontalLayoutHelper.LIZ
            if (r8 == 0) goto L56
            int r0 = r8.getHeight()
        L18:
            r1.getClass()
            float r0 = LJFF(r0, r7)
            int r5 = (int) r0
            com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate r4 = com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate.INSTANCE
            boolean r0 = r4.isFoldDevice()
            r2 = 0
            if (r0 == 0) goto L54
            int r1 = r4.getFoldStatus()
            r0 = 3
            if (r1 != r0) goto L54
            int r0 = r4.getFoldType()
            r1 = 1
            if (r0 != r1) goto L54
        L37:
            if (r8 == 0) goto L4b
            int r0 = r8.getWidth()
        L3d:
            float r0 = LJI(r0, r7, r1)
            int r0 = (int) r0
            r3.setMargins(r0, r5, r2, r2)
            r0 = 8388659(0x800033, float:1.1755015E-38)
            r3.gravity = r0
            return r3
        L4b:
            android.content.Context r0 = r6.getContext()
            int r0 = com.ss.android.ugc.aweme.base.utils.ScreenUtils.getScreenWidth(r0)
            goto L3d
        L54:
            r1 = 0
            goto L37
        L56:
            android.content.Context r0 = r6.getContext()
            int r0 = com.ss.android.ugc.aweme.base.utils.ScreenUtils.getScreenHeight(r0)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2feed.helper.C2PreviewHorizontalLayoutHelper.LJIILJJIL(com.bytedance.dux.text.DuxTextView, com.ss.android.ugc.aweme.c2feed.helper.C2PreviewHorizontalLayoutHelper$HorizontalPreviewItemType, android.widget.FrameLayout):android.widget.FrameLayout$LayoutParams");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.animation.ValueAnimator[] LJIIIIZZ(android.view.View r18, android.view.View r19, android.view.View r20) {
        /*
            java.lang.String r0 = "single"
            r8 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "double"
            r2 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper r7 = com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper.LIZ
            r7.getClass()
            int r11 = com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper.LJIIL()
            int r12 = com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper.LJIILLIIL()
            r0 = 6
            float r3 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            r1 = 1
            float r0 = android.util.TypedValue.applyDimension(r1, r3, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            int r12 = r12 + r0
            int r13 = com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper.LJIIIZ()
            int r14 = com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper.LJIILJJIL()
            long r15 = LIZLLL()
            android.view.animation.Interpolator r17 = LIZIZ()
            r9 = 0
            r19 = 0
            r7.getClass()
            r10 = r20
            r18 = r9
            android.animation.ValueAnimator r6 = com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper.LIZLLL(r10, r11, r12, r13, r14, r15, r17, r18, r19)
            if (r10 == 0) goto Le4
            int r0 = r10.getWidth()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            int r0 = r3.intValue()
            if (r0 <= 0) goto Le4
            int r0 = r3.intValue()
            float r4 = (float) r0
            r0 = 12
            float r3 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r1, r3, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            float r0 = (float) r0
            float r0 = r4 - r0
            float r0 = r0 / r4
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            if (r0 == 0) goto Le4
            float r4 = r0.floatValue()
        L83:
            long r0 = LIZLLL()
            android.view.animation.Interpolator r3 = LIZIZ()
            android.animation.ValueAnimator r5 = com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper.LJFF(r10, r4, r0, r3)
            r11 = 0
            int r12 = com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper.LJIILLIIL()
            int r13 = com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper.LJIILJJIL()
            float r14 = com.ss.android.ugc.aweme.c2feed.helper.C2PreviewHorizontalLayoutHelper.LIZIZ
            long r15 = LIZLLL()
            android.view.animation.Interpolator r17 = LIZIZ()
            r20 = 3584(0xe00, float:5.022E-42)
            r4 = 1
            r10 = r9
            r18 = r9
            android.animation.ValueAnimator r3 = com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper.LIZIZ(r7, r8, r9, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20)
            X.1BJ9 r0 = new android.animation.ValueAnimator.AnimatorUpdateListener() { // from class: X.1BJ9
                static {
                    /*
                        X.1BJ9 r0 = new X.1BJ9
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.1BJ9) X.1BJ9.a X.1BJ9
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1BJ9.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1BJ9.<init>():void");
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(android.animation.ValueAnimator r3) {
                    /*
                        r2 = this;
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                        boolean r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2SwitchPreviewClickOptimizeExp.LIZIZ()
                        if (r0 == 0) goto L19
                        com.ss.android.ugc.aweme.c2feed.helper.C2PreviewHorizontalLayoutHelper r0 = com.ss.android.ugc.aweme.c2feed.helper.C2PreviewHorizontalLayoutHelper.LIZ
                        java.lang.Object r1 = r3.getAnimatedValue()
                        boolean r0 = r1 instanceof java.lang.Float
                        if (r0 == 0) goto L1a
                        java.lang.Float r1 = (java.lang.Float) r1
                    L17:
                        com.ss.android.ugc.aweme.c2feed.helper.C2PreviewHorizontalLayoutHelper.LJIILJJIL = r1
                    L19:
                        return
                    L1a:
                        r1 = 0
                        goto L17
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1BJ9.onAnimationUpdate(android.animation.ValueAnimator):void");
                }
            }
            r3.addUpdateListener(r0)
            int r12 = com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper.LJIILLIIL()
            int r13 = com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper.LJIILJJIL()
            long r15 = LIZLLL()
            android.view.animation.Interpolator r17 = LIZIZ()
            r7 = r7
            r8 = r2
            r9 = r9
            r10 = r9
            r11 = r11
            r14 = r14
            r18 = r9
            r19 = r19
            r20 = r20
            android.animation.ValueAnimator r2 = com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper.LIZIZ(r7, r8, r9, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20)
            X.1BJ8 r0 = new android.animation.ValueAnimator.AnimatorUpdateListener() { // from class: X.1BJ8
                static {
                    /*
                        X.1BJ8 r0 = new X.1BJ8
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.1BJ8) X.1BJ8.a X.1BJ8
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1BJ8.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1BJ8.<init>():void");
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(android.animation.ValueAnimator r3) {
                    /*
                        r2 = this;
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                        boolean r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2SwitchPreviewClickOptimizeExp.LIZIZ()
                        if (r0 == 0) goto L19
                        com.ss.android.ugc.aweme.c2feed.helper.C2PreviewHorizontalLayoutHelper r0 = com.ss.android.ugc.aweme.c2feed.helper.C2PreviewHorizontalLayoutHelper.LIZ
                        java.lang.Object r1 = r3.getAnimatedValue()
                        boolean r0 = r1 instanceof java.lang.Float
                        if (r0 == 0) goto L1a
                        java.lang.Float r1 = (java.lang.Float) r1
                    L17:
                        com.ss.android.ugc.aweme.c2feed.helper.C2PreviewHorizontalLayoutHelper.LJIILL = r1
                    L19:
                        return
                    L1a:
                        r1 = 0
                        goto L17
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1BJ8.onAnimationUpdate(android.animation.ValueAnimator):void");
                }
            }
            r2.addUpdateListener(r0)
            r0 = 4
            android.animation.ValueAnimator[] r1 = new android.animation.ValueAnimator[r0]
            r1[r9] = r6
            r1[r4] = r3
            r0 = 2
            r1[r0] = r2
            r0 = 3
            r1[r0] = r5
            return r1
        Le4:
            r4 = 1065353216(0x3f800000, float:1.0)
            goto L83
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2feed.helper.C2PreviewHorizontalLayoutHelper.LJIIIIZZ(android.view.View, android.view.View, android.view.View):android.animation.ValueAnimator[]");
    }

    public static ValueAnimator[] LJIIJ(View single, View view, View view2) {
        int iLJIILLIIL;
        int iLJIILJJIL;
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
            iLJIILLIIL = view2.getPaddingTop();
        } else {
            c2MoveAnimHelper.getClass();
            iLJIILLIIL = C2MoveAnimHelper.LJIILLIIL() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        c2MoveAnimHelper.getClass();
        int iLJIIL = C2MoveAnimHelper.LJIIL();
        if (view2 != null) {
            iLJIILJJIL = view2.getPaddingBottom();
        } else {
            iLJIILJJIL = C2MoveAnimHelper.LJIILJJIL();
        }
        int iLJIIIZ = C2MoveAnimHelper.LJIIIZ();
        long jLJ = LJ();
        Interpolator interpolatorLIZJ = LIZJ();
        c2MoveAnimHelper.getClass();
        ValueAnimator valueAnimatorLIZLLL = C2MoveAnimHelper.LIZLLL(view2, iLJIILLIIL, iLJIIL, iLJIILJJIL, iLJIIIZ, jLJ, interpolatorLIZJ, false, null);
        ValueAnimator valueAnimatorLJFF = C2MoveAnimHelper.LJFF(view2, 1.0f, LJ(), LIZJ());
        float fLJIILLIIL = C2MoveAnimHelper.LJIILLIIL();
        Float f = LJIILJJIL;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        int i = (int) (fLJIILLIIL * fFloatValue);
        float fLJIILJJIL = C2MoveAnimHelper.LJIILJJIL();
        Float f2 = LJIILJJIL;
        if (f2 != null) {
            fFloatValue2 = f2.floatValue();
        } else {
            fFloatValue2 = 1.0f;
        }
        int i2 = (int) (fLJIILJJIL * fFloatValue2);
        float f3 = LIZIZ;
        Float f4 = LJIILJJIL;
        if (f4 != null) {
            fFloatValue3 = f4.floatValue();
        } else {
            fFloatValue3 = 1.0f;
        }
        ValueAnimator valueAnimatorLIZIZ = C2MoveAnimHelper.LIZIZ(c2MoveAnimHelper, single, i, i2, f3 * fFloatValue3, 0, 0, 0.0f, LJ(), LIZJ(), false, null, 3584);
        float fLJIILLIIL2 = C2MoveAnimHelper.LJIILLIIL();
        Float f5 = LJIILL;
        if (f5 != null) {
            fFloatValue4 = f5.floatValue();
        } else {
            fFloatValue4 = 1.0f;
        }
        int i3 = (int) (fLJIILLIIL2 * fFloatValue4);
        float fLJIILJJIL2 = C2MoveAnimHelper.LJIILJJIL();
        Float f6 = LJIILL;
        if (f6 != null) {
            fFloatValue5 = f6.floatValue();
        } else {
            fFloatValue5 = 1.0f;
        }
        int i4 = (int) (fLJIILJJIL2 * fFloatValue5);
        Float f7 = LJIILL;
        if (f7 != null) {
            fFloatValue6 = f7.floatValue();
        } else {
            fFloatValue6 = 1.0f;
        }
        return new ValueAnimator[]{valueAnimatorLIZIZ, valueAnimatorLIZLLL, C2MoveAnimHelper.LIZIZ(c2MoveAnimHelper, view, i3, i4, f3 * fFloatValue6, 0, 0, 0.0f, LJ(), LIZJ(), false, null, 3584), valueAnimatorLJFF};
    }
}
