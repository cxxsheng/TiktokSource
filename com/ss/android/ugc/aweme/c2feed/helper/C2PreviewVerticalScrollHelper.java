package com.ss.android.ugc.aweme.c2feed.helper;

import X.C1865690yXc;
import X.InterpolatorC1218690hi4;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;
import android.view.animation.Interpolator;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.c2feed.helper.C2PreviewVerticalLayoutHelper;
import com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2PreviewVerticalScrollHelper {
    public static final C2PreviewVerticalScrollHelper LIZ = new C2PreviewVerticalScrollHelper();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class SlideEnd {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SlideEnd[] $VALUES;
        public static final SlideEnd BOTTOM_REBOUND;
        public static final SlideEnd CENTER;
        public static final SlideEnd NONE;
        public static final SlideEnd TOP_REBOUND;

        public static EnumEntries<SlideEnd> getEntries() {
            return $ENTRIES;
        }

        public static SlideEnd[] values() {
            return (SlideEnd[]) $VALUES.clone();
        }

        static {
            SlideEnd slideEnd = new SlideEnd("NONE", 0);
            NONE = slideEnd;
            SlideEnd slideEnd2 = new SlideEnd("TOP_REBOUND", 1);
            TOP_REBOUND = slideEnd2;
            SlideEnd slideEnd3 = new SlideEnd("CENTER", 2);
            CENTER = slideEnd3;
            SlideEnd slideEnd4 = new SlideEnd("BOTTOM_REBOUND", 3);
            BOTTOM_REBOUND = slideEnd4;
            SlideEnd[] slideEndArr = {slideEnd, slideEnd2, slideEnd3, slideEnd4};
            $VALUES = slideEndArr;
            $ENTRIES = EnumEntriesKt.enumEntries(slideEndArr);
        }

        public static SlideEnd valueOf(String str) {
            return (SlideEnd) Enum.valueOf(SlideEnd.class, str);
        }

        public SlideEnd(String str, int i) {
        }
    }

    public static float LJI() {
        AhaUtil.Companion.getClass();
        return (C1865690yXc.LIZ(10.0f) - C1865690yXc.LIZ(2.0f)) / (C1865690yXc.LIZ(50.0f) - C1865690yXc.LIZ(18.0f));
    }

    public static float LIZ(int i) {
        C2PreviewVerticalLayoutHelper.LIZ.getClass();
        float fLJIIIZ = C2PreviewVerticalLayoutHelper.LJIIIZ(i);
        return (0.3f * fLJIIIZ) / (fLJIIIZ * 0.22000003f);
    }

    public static float LIZLLL(int i) {
        C2PreviewVerticalLayoutHelper.LIZ.getClass();
        int iLJIIIZ = C2PreviewVerticalLayoutHelper.LJIIIZ(i);
        AhaUtil.Companion.getClass();
        return (C1865690yXc.LIZ(20.0f) - C1865690yXc.LIZ(10.0f)) / (((iLJIIIZ * 0.75f) - C1865690yXc.LIZ(28.0f)) - C1865690yXc.LIZ(50.0f));
    }

    public static float LIZIZ(int i, Float f, Integer num) {
        C2ViewHelper.LIZ.getClass();
        int iLJII = C2ViewHelper.LJII(null);
        C2PreviewVerticalLayoutHelper c2PreviewVerticalLayoutHelper = C2PreviewVerticalLayoutHelper.LIZ;
        C2PreviewVerticalLayoutHelper.VerticalPreviewItemType verticalPreviewItemType = C2PreviewVerticalLayoutHelper.VerticalPreviewItemType.TITLE;
        c2PreviewVerticalLayoutHelper.getClass();
        float fLJII = C2PreviewVerticalLayoutHelper.LJII(i, verticalPreviewItemType);
        int iLJIIIZ = C2PreviewVerticalLayoutHelper.LJIIIZ(i);
        AhaUtil.Companion.getClass();
        int iLIZ = C1865690yXc.LIZ(28.0f);
        if (f != null) {
            if (num != null) {
                return iLIZ + fLJII + C1865690yXc.LIZ(num.intValue()) + (iLJIIIZ * f.floatValue());
            }
            return iLJII + (iLJIIIZ * f.floatValue());
        }
        if (num != null) {
            return iLIZ + fLJII + C1865690yXc.LIZ(num.intValue());
        }
        return 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0071 A[PHI: r1
      0x0071: PHI (r1v3 float) = (r1v2 float), (r1v4 float) binds: [B:29:0x006f, B:17:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(android.view.View r12, float r13, float r14, boolean r15, int r16) {
        /*
            r11 = this;
            r7 = r14
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r0 = 2
            r1 = 0
            r10 = r15
            r8 = r16
            r5 = r11
            if (r10 == 0) goto L73
            r0 = 18
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5.getClass()
            float r4 = LIZIZ(r8, r1, r0)
            r0 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r5.getClass()
            float r3 = LIZIZ(r8, r0, r1)
        L28:
            r2 = 0
            r6 = r13
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 <= 0) goto L52
            r9 = 0
            float r1 = r5.LJ(r6, r7, r8, r9, r10)
            int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r0 <= 0) goto L43
            int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r0 <= 0) goto L4c
            float r0 = r7 - r1
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 >= 0) goto L4c
            float r2 = r7 - r4
        L43:
            float r0 = r12.getTranslationY()
            float r0 = r0 - r2
            r12.setTranslationY(r0)
            return
        L4c:
            float r7 = r7 - r1
            int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r0 < 0) goto L43
            goto L71
        L52:
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 >= 0) goto L43
            r9 = 1
            float r1 = r5.LJ(r6, r7, r8, r9, r10)
            int r0 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r0 >= 0) goto L43
            int r0 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r0 >= 0) goto L6c
            float r0 = r7 - r1
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L6c
            float r2 = r7 - r3
            goto L43
        L6c:
            float r7 = r7 - r1
            int r0 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r0 > 0) goto L43
        L71:
            r2 = r1
            goto L43
        L73:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5.getClass()
            float r4 = LIZIZ(r8, r1, r0)
            r0 = 1050253722(0x3e99999a, float:0.3)
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            r0 = 20
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            float r3 = LIZIZ(r8, r1, r0)
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2feed.helper.C2PreviewVerticalScrollHelper.LJIIIIZZ(android.view.View, float, float, boolean, int):void");
    }

    public final float LJ(float f, float f2, int i, boolean z, boolean z2) {
        float fLJI;
        float fLIZIZ;
        float fLIZLLL;
        float fLJI2;
        float f3;
        float fLIZ;
        float fLIZIZ2;
        float fLIZIZ3;
        float fLIZ2;
        float fLIZIZ4;
        float fLIZLLL2;
        float fLIZ3;
        float f4;
        float f5;
        Float fValueOf = Float.valueOf(0.78f);
        if (z && z2) {
            getClass();
            if (f2 < LIZIZ(i, null, 50)) {
                float f6 = f * 0.3f;
                float f7 = f2 - f6;
                getClass();
                if (f7 < LIZIZ(i, null, 50)) {
                    return f6;
                }
            }
            getClass();
            if (f2 < LIZIZ(i, null, 50)) {
                float f8 = f2 - (f * 0.3f);
                getClass();
                if (f8 >= LIZIZ(i, null, 50)) {
                    getClass();
                    fLIZIZ3 = LIZIZ(i, null, 50);
                    f4 = f2 - fLIZIZ3;
                    f5 = f - (f4 / 0.3f);
                }
            }
            getClass();
            if (f2 >= LIZIZ(i, null, 50)) {
                getClass();
                if (f2 < LIZIZ(i, fValueOf, null)) {
                    float f9 = f2 - f;
                    getClass();
                    if (f9 < LIZIZ(i, fValueOf, null)) {
                        return f;
                    }
                }
            }
            getClass();
            if (f2 < LIZIZ(i, fValueOf, null)) {
                float f10 = f2 - f;
                getClass();
                if (f10 >= LIZIZ(i, fValueOf, null)) {
                    getClass();
                    fLIZIZ2 = LIZIZ(i, fValueOf, null);
                    f4 = f2 - fLIZIZ2;
                    f5 = (f - f4) * 0.3f;
                }
            }
            getClass();
            if (f2 < LIZIZ(i, fValueOf, null)) {
                return 0.0f;
            }
            return f * 0.3f;
        }
        if (z) {
            if (!z2) {
                getClass();
                if (f2 < LIZIZ(i, null, 10)) {
                    f3 = f * 0.3f;
                    float fLJI3 = f2 - (LJI() * f3);
                    getClass();
                    if (fLJI3 < LIZIZ(i, null, 10)) {
                        fLIZ = LJI();
                        return f3 * fLIZ;
                    }
                }
                getClass();
                if (f2 < LIZIZ(i, null, 10)) {
                    float fLJI4 = f2 - ((f * 0.3f) * LJI());
                    getClass();
                    if (fLJI4 >= LIZIZ(i, null, 10)) {
                        getClass();
                        fLIZIZ4 = f2 - LIZIZ(i, null, 10);
                        fLIZLLL2 = f - ((fLIZIZ4 / 0.3f) / LJI());
                        fLIZ3 = LIZLLL(i);
                    }
                    return fLIZIZ4 + (fLIZLLL2 * fLIZ3);
                }
                getClass();
                if (f2 >= LIZIZ(i, null, 10)) {
                    getClass();
                    if (f2 < LIZIZ(i, null, 20)) {
                        float fLIZLLL3 = f2 - (LIZLLL(i) * f);
                        getClass();
                        if (fLIZLLL3 < LIZIZ(i, null, 20)) {
                            fLIZ2 = LIZLLL(i);
                        }
                        return f * fLIZ2;
                    }
                }
                getClass();
                if (f2 < LIZIZ(i, null, 20)) {
                    float fLIZLLL4 = f2 - (LIZLLL(i) * f);
                    getClass();
                    if (fLIZLLL4 >= LIZIZ(i, null, 20)) {
                        getClass();
                        fLIZIZ4 = f2 - LIZIZ(i, null, 20);
                        fLIZLLL2 = (f - (fLIZIZ4 / LIZLLL(i))) * 0.3f;
                        fLIZ3 = LIZ(i);
                        return fLIZIZ4 + (fLIZLLL2 * fLIZ3);
                    }
                }
                getClass();
                if (f2 >= LIZIZ(i, null, 20)) {
                    f *= 0.3f;
                    fLIZ2 = LIZ(i);
                    return f * fLIZ2;
                }
            }
            return 0.0f;
        }
        if (z2) {
            getClass();
            if (f2 > LIZIZ(i, fValueOf, null)) {
                float f11 = f * 0.3f;
                float f12 = f2 - f11;
                getClass();
                if (f12 > LIZIZ(i, fValueOf, null)) {
                    return f11;
                }
            }
            getClass();
            if (f2 > LIZIZ(i, fValueOf, null)) {
                float f13 = f2 - (f * 0.3f);
                getClass();
                if (f13 <= LIZIZ(i, fValueOf, null)) {
                    getClass();
                    fLIZIZ3 = LIZIZ(i, fValueOf, null);
                    f4 = f2 - fLIZIZ3;
                    f5 = f - (f4 / 0.3f);
                }
            }
            getClass();
            if (f2 <= LIZIZ(i, fValueOf, null)) {
                getClass();
                if (f2 > LIZIZ(i, null, 50)) {
                    float f14 = f2 - f;
                    getClass();
                    if (f14 > LIZIZ(i, null, 50)) {
                        return f;
                    }
                }
            }
            getClass();
            if (f2 > LIZIZ(i, null, 50)) {
                float f15 = f2 - f;
                getClass();
                if (f15 <= LIZIZ(i, null, 50)) {
                    getClass();
                    fLIZIZ2 = LIZIZ(i, null, 50);
                    f4 = f2 - fLIZIZ2;
                    f5 = (f - f4) * 0.3f;
                }
            }
            getClass();
            if (f2 > LIZIZ(i, null, 50)) {
                return 0.0f;
            }
            return f * 0.3f;
        }
        getClass();
        if (f2 > LIZIZ(i, null, 20)) {
            f3 = f * 0.3f;
            float fLIZ4 = f2 - (LIZ(i) * f3);
            getClass();
            if (fLIZ4 > LIZIZ(i, null, 20)) {
                fLIZ = LIZ(i);
                return f3 * fLIZ;
            }
        }
        getClass();
        if (f2 > LIZIZ(i, null, 20)) {
            float fLIZ5 = f2 - ((f * 0.3f) * LIZ(i));
            getClass();
            if (fLIZ5 <= LIZIZ(i, null, 20)) {
                getClass();
                fLIZIZ = f2 - LIZIZ(i, null, 20);
                fLIZLLL = f - ((fLIZIZ / 0.3f) / LIZ(i));
                fLJI2 = LIZLLL(i);
            }
            return (fLIZLLL * fLJI2) + fLIZIZ;
        }
        getClass();
        if (f2 <= LIZIZ(i, null, 20)) {
            getClass();
            if (f2 > LIZIZ(i, null, 10)) {
                float fLIZLLL5 = f2 - (LIZLLL(i) * f);
                getClass();
                if (fLIZLLL5 > LIZIZ(i, null, 10)) {
                    fLJI = LIZLLL(i);
                }
                return f * fLJI;
            }
        }
        getClass();
        if (f2 > LIZIZ(i, null, 10)) {
            float fLIZLLL6 = f2 - (LIZLLL(i) * f);
            getClass();
            if (fLIZLLL6 <= LIZIZ(i, null, 10)) {
                getClass();
                fLIZIZ = f2 - LIZIZ(i, null, 10);
                fLIZLLL = (f - (fLIZIZ / LIZLLL(i))) * 0.3f;
                fLJI2 = LJI();
                return (fLIZLLL * fLJI2) + fLIZIZ;
            }
        }
        getClass();
        if (f2 <= LIZIZ(i, null, 10)) {
            f *= 0.3f;
            fLJI = LJI();
            return f * fLJI;
        }
        return 0.0f;
        return f5 + f4;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.ObjectAnimator[] LJFF(float r29, float r30, int r31, int r32, android.view.View r33, android.view.View r34) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2feed.helper.C2PreviewVerticalScrollHelper.LJFF(float, float, int, int, android.view.View, android.view.View):android.animation.ObjectAnimator[]");
    }

    public static ObjectAnimator LJII(View view, float f, float f2, long j, SlideEnd slideEnd, boolean z, boolean z2) {
        TimeInterpolator interpolatorC1218690hi4;
        if (!z2 && !z && (slideEnd == SlideEnd.TOP_REBOUND || slideEnd == SlideEnd.BOTTOM_REBOUND)) {
            interpolatorC1218690hi4 = new Interpolator() { // from class: X.1BJN
                @Override // android.animation.TimeInterpolator
                public final float getInterpolation(float f3) {
                    float f4 = f3 - 1.0f;
                    return (f4 * f4 * (((1 + 2.0f) * f4) + 2.0f)) + 1.0f;
                }
            };
        } else {
            interpolatorC1218690hi4 = new InterpolatorC1218690hi4(0.01f, 0.17f, 0.16f, 0.91f);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, (f2 - f) + view.getTranslationY());
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(interpolatorC1218690hi4);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }
}
