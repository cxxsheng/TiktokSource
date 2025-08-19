package com.ss.android.ugc.aweme.c2feed.helper;

import X.InterpolatorC1218690hi4;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;
import android.view.animation.Interpolator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class C2PreviewHorizontalScrollHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(35));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(36));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(33));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(34));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(32));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(391));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class SlideEnd {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SlideEnd[] $VALUES;
        public static final SlideEnd CENTER;
        public static final SlideEnd LEFT;
        public static final SlideEnd LEFT_REBOUND;
        public static final SlideEnd NONE;
        public static final SlideEnd RIGHT;
        public static final SlideEnd RIGHT_REBOUND;

        public static EnumEntries<SlideEnd> getEntries() {
            return $ENTRIES;
        }

        public static SlideEnd[] values() {
            return (SlideEnd[]) $VALUES.clone();
        }

        static {
            SlideEnd slideEnd = new SlideEnd("NONE", 0);
            NONE = slideEnd;
            SlideEnd slideEnd2 = new SlideEnd("LEFT_REBOUND", 1);
            LEFT_REBOUND = slideEnd2;
            SlideEnd slideEnd3 = new SlideEnd("LEFT", 2);
            LEFT = slideEnd3;
            SlideEnd slideEnd4 = new SlideEnd("CENTER", 3);
            CENTER = slideEnd4;
            SlideEnd slideEnd5 = new SlideEnd("RIGHT", 4);
            RIGHT = slideEnd5;
            SlideEnd slideEnd6 = new SlideEnd("RIGHT_REBOUND", 5);
            RIGHT_REBOUND = slideEnd6;
            SlideEnd[] slideEndArr = {slideEnd, slideEnd2, slideEnd3, slideEnd4, slideEnd5, slideEnd6};
            $VALUES = slideEndArr;
            $ENTRIES = EnumEntriesKt.enumEntries(slideEndArr);
        }

        public static SlideEnd valueOf(String str) {
            return (SlideEnd) Enum.valueOf(SlideEnd.class, str);
        }

        public SlideEnd(String str, int i) {
        }
    }

    public static float LIZ() {
        return ((Number) LJ.getValue()).floatValue();
    }

    public static float LIZIZ() {
        return ((Number) LJFF.getValue()).floatValue();
    }

    public static float LIZJ() {
        return ((Number) LIZ.getValue()).floatValue();
    }

    public static float LIZLLL() {
        return ((Number) LIZIZ.getValue()).floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static float LJ(float r11, float r12, int r13, boolean r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2feed.helper.C2PreviewHorizontalScrollHelper.LJ(float, float, int, boolean, boolean):float");
    }

    public static ObjectAnimator LJI(View view, float f, float f2, long j, SlideEnd slideEnd, boolean z) {
        TimeInterpolator interpolatorC1218690hi4;
        if (!z && (slideEnd == SlideEnd.RIGHT_REBOUND || slideEnd == SlideEnd.LEFT_REBOUND)) {
            interpolatorC1218690hi4 = new Interpolator() { // from class: X.0hi3
                @Override // android.animation.TimeInterpolator
                public final float getInterpolation(float f3) {
                    float f4 = f3 - 1.0f;
                    return (f4 * f4 * (((1 + 3.0f) * f4) + 3.0f)) + 1.0f;
                }
            };
        } else {
            interpolatorC1218690hi4 = new InterpolatorC1218690hi4(0.01f, 0.17f, 0.16f, 0.91f);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_X, (f2 - f) + view.getTranslationX());
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(interpolatorC1218690hi4);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0057 A[PHI: r1
      0x0057: PHI (r1v5 float) = (r1v2 float), (r1v7 float) binds: [B:44:0x00a2, B:20:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b0 A[PHI: r2
      0x00b0: PHI (r2v2 float) = (r2v1 float), (r2v3 float) binds: [B:47:0x00a8, B:50:0x00ae] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(android.view.View r7, com.bytedance.dux.text.DuxTextView r8, float r9, float r10, boolean r11, int r12) {
        /*
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "titleView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
            r0.getClass()
            r0 = 1114636288(0x42700000, float:60.0)
            int r3 = X.C1865690yXc.LIZ(r0)
            com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate r5 = com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate.INSTANCE
            boolean r0 = r5.isFoldDevice()
            r2 = 1
            r1 = 0
            if (r0 == 0) goto Lcc
            int r4 = r5.getFoldStatus()
            r0 = 3
            if (r4 != r0) goto Lcc
            int r0 = r5.getFoldType()
            if (r0 != r2) goto Lcc
            r6 = 1
        L2d:
            if (r11 == 0) goto Lb2
            float r5 = LIZLLL()
            float r4 = LIZJ()
        L37:
            if (r6 == 0) goto L3e
            float r0 = (float) r3
            float r10 = r10 - r0
            int r0 = r3 * 2
            int r12 = r12 - r0
        L3e:
            r3 = 0
            int r0 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r0 <= 0) goto L8c
            float r2 = LJ(r9, r10, r12, r2, r11)
            float r1 = (float) r12
            float r1 = r1 * r4
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 <= 0) goto L59
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lab
            float r0 = r10 - r2
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lab
        L57:
            float r3 = r10 - r1
        L59:
            boolean r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewAnimOpt.LIZ()
            if (r0 == 0) goto L6d
            if (r11 != 0) goto L7e
            boolean r0 = r8 instanceof X.C1216910hfC
            if (r0 == 0) goto L6d
            r0 = r8
            X.0hfC r0 = (X.C1216910hfC) r0
            if (r0 == 0) goto L6d
            r0.setRealViewPagerWidth(r12)
        L6d:
            float r0 = r7.getTranslationX()
            float r0 = r0 - r3
            r7.setTranslationX(r0)
            float r0 = r8.getTranslationX()
            float r0 = r0 - r3
            r8.setTranslationX(r0)
            return
        L7e:
            boolean r0 = r8 instanceof X.C1216910hfC
            if (r0 == 0) goto L6d
            r1 = r8
            X.0hfC r1 = (X.C1216910hfC) r1
            if (r1 == 0) goto L6d
            r0 = -1
            r1.setRealViewPagerWidth(r0)
            goto L6d
        L8c:
            int r0 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r0 >= 0) goto L59
            float r2 = LJ(r9, r10, r12, r1, r11)
            float r1 = (float) r12
            float r1 = r1 * r5
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 >= 0) goto L59
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 >= 0) goto La5
            float r0 = r10 - r2
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto La5
            goto L57
        La5:
            float r10 = r10 - r2
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 > 0) goto L59
            goto Lb0
        Lab:
            float r10 = r10 - r2
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 < 0) goto L59
        Lb0:
            r3 = r2
            goto L59
        Lb2:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.c2feed.helper.C2PreviewHorizontalScrollHelper.LIZLLL
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r5 = r0.floatValue()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.c2feed.helper.C2PreviewHorizontalScrollHelper.LIZJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r4 = r0.floatValue()
            goto L37
        Lcc:
            r6 = 0
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2feed.helper.C2PreviewHorizontalScrollHelper.LJII(android.view.View, com.bytedance.dux.text.DuxTextView, float, float, boolean, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.animation.ObjectAnimator[] LJFF(android.view.View r27, android.view.View r28, com.bytedance.dux.text.DuxTextView r29, com.bytedance.dux.text.DuxTextView r30, float r31, float r32, int r33, int r34) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2feed.helper.C2PreviewHorizontalScrollHelper.LJFF(android.view.View, android.view.View, com.bytedance.dux.text.DuxTextView, com.bytedance.dux.text.DuxTextView, float, float, int, int):android.animation.ObjectAnimator[]");
    }
}
