package com.ss.android.ugc.aweme.shortvideo.ratio;

import X.C695360R9f;
import X.C695370R9g;
import X.C695380R9h;
import X.C701330RWe;
import X.InterpolatorC699070RNm;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import com.ss.android.ugc.aweme.property.RatioSupport1TO1;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.view.RoundedCornerMaskView;
import kotlin.jvm.internal.ALambdaS582S0200000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public final class RecordRatioUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(ShortVideoContext shortVideoContext) {
        if (shortVideoContext == null) {
            return true;
        }
        return !C701330RWe.LJIJJ(shortVideoContext);
    }

    public static boolean LJFF(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (LIZIZ(shortVideoContext) && !LIZIZ(shortVideoContext)) {
            return true;
        }
        return false;
    }

    public static boolean LJI(ShortVideoContext shortVideoContext) {
        if (!RatioSupport1TO1.LIZ() && ((shortVideoContext == null || !Intrinsics.areEqual(shortVideoContext.LJJIIJZLJL(), Boolean.TRUE)) && !C701330RWe.LJJJZ(shortVideoContext))) {
            return false;
        }
        return true;
    }

    public static C695380R9h LIZJ(Context context, ShortVideoContext shortVideoContext) {
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        C695370R9g c695370R9gLIZLLL = LIZLLL(context, shortVideoContext, new ALambdaS582S0200000_4(intRef, intRef2, 10));
        return new C695380R9h(c695370R9gLIZLLL.LIZ, c695370R9gLIZLLL.LIZIZ, c695370R9gLIZLLL.LIZJ, c695370R9gLIZLLL.LIZLLL, intRef.element, intRef2.element);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0161 A[PHI: r2
      0x0161: PHI (r2v2 float) = (r2v1 float), (r2v5 float), (r2v5 float), (r2v5 float), (r2v5 float), (r2v5 float), (r2v5 float) binds: [B:71:0x015d, B:32:0x0083, B:34:0x0089, B:36:0x008f, B:38:0x0095, B:40:0x009b, B:42:0x00a1] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C695370R9g LIZLLL(android.content.Context r14, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r15, kotlin.jvm.functions.Function2 r16) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioUtils.LIZLLL(android.content.Context, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext, kotlin.jvm.functions.Function2):X.0R9g");
    }

    public static Animator LIZ(final RoundedCornerMaskView topMaskView, C695360R9f shrinkMaskViewData, C695360R9f expandMaskViewData, boolean z) {
        ValueAnimator valueAnimatorOfFloat;
        Intrinsics.checkNotNullParameter(topMaskView, "topMaskView");
        Intrinsics.checkNotNullParameter(shrinkMaskViewData, "shrinkMaskViewData");
        Intrinsics.checkNotNullParameter(expandMaskViewData, "expandMaskViewData");
        final float f = shrinkMaskViewData.LIZJ;
        final int i = shrinkMaskViewData.LIZ;
        final int i2 = expandMaskViewData.LIZ;
        final int i3 = expandMaskViewData.LIZIZ;
        final int i4 = shrinkMaskViewData.LIZIZ;
        if (z) {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(100.0f, 0.0f);
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 100.0f);
        }
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0R9i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator an) {
                Intrinsics.checkNotNullParameter(an, "an");
                Object animatedValue = an.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                int i5 = i;
                float f2 = (((i5 - r0) / 100.0f) * fFloatValue) + i2;
                int i6 = i4;
                int i7 = i3;
                topMaskView.LIZ((f / 100.0f) * fFloatValue, (int) f2, (int) ((((i6 - i7) / 100.0f) * fFloatValue) + i7));
            }
        });
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC699070RNm(0.25d, 0.1d, 0.1d));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }
}
