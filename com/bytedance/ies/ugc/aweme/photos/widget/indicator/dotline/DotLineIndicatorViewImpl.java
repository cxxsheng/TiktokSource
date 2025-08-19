package com.bytedance.ies.ugc.aweme.photos.widget.indicator.dotline;

import X.AbstractC1014010cNw;
import X.C2231801CGp;
import X.C975170bNI;
import X.InterfaceC1395540mJJ;
import Y.AUListenerS4S0100001_23;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes43.dex */
public final class DotLineIndicatorViewImpl extends AbstractC1014010cNw<View> implements InterfaceC1395540mJJ {
    public static final C975170bNI LJIIJJI = new C975170bNI();
    public int LIZIZ;
    public int LIZJ;
    public float LIZLLL;
    public float LJ;
    public final Map<Integer, Integer> LJFF;
    public final Paint LJI;
    public final Paint LJII;
    public final Paint LJIIIIZZ;
    public final RectF LJIIIZ;
    public final RectF LJIIJ;

    @Override // X.InterfaceC1395540mJJ
    public final int getCount() {
        return this.LIZIZ;
    }

    public final int LJIIIZ() {
        return LJI(9);
    }

    public final int LJIIJ() {
        return LJI(11);
    }

    public final int LJIIJJI() {
        return LJI(16);
    }

    public final float LJIILIIL() {
        return this.LIZJ + this.LIZLLL;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SizeType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SizeType[] $VALUES;
        public static final SizeType BIG;
        public static final SizeType MID;
        public static final SizeType SMALL;

        public static EnumEntries<SizeType> getEntries() {
            return $ENTRIES;
        }

        public static SizeType[] values() {
            return (SizeType[]) $VALUES.clone();
        }

        static {
            SizeType sizeType = new SizeType("BIG", 0);
            BIG = sizeType;
            SizeType sizeType2 = new SizeType("MID", 1);
            MID = sizeType2;
            SizeType sizeType3 = new SizeType("SMALL", 2);
            SMALL = sizeType3;
            SizeType[] sizeTypeArr = {sizeType, sizeType2, sizeType3};
            $VALUES = sizeTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sizeTypeArr);
        }

        public static SizeType valueOf(String str) {
            return (SizeType) Enum.valueOf(SizeType.class, str);
        }

        public SizeType(String str, int i) {
        }
    }

    public final boolean LJII() {
        if (this.LIZIZ > LJI(15)) {
            return true;
        }
        return false;
    }

    public final int LJIIIIZZ() {
        return LJI(8) + LJI(2) + LJI(20);
    }

    public final int LJIILL() {
        return (RangesKt___RangesKt.coerceAtLeast(this.LIZIZ - 1, 0) * LJIIIZ()) + LJI(7) + (LJIIIIZZ() * 2);
    }

    public final int LJIILJJIL() {
        return ((LJI(25) + LJI(2) + LJI(20)) * 2) + Math.max(LJIIZILJ(SizeType.BIG), Math.max(LJIIZILJ(SizeType.MID), LJIIZILJ(SizeType.SMALL)));
    }

    @Override // X.InterfaceC1395540mJJ
    public final void setCount(int i) {
        this.LIZIZ = i;
        this.LJ = 0.0f;
        this.LIZ.requestLayout();
        this.LIZ.invalidate();
    }

    public final int LJI(int i) {
        Integer num = this.LJFF.get(Integer.valueOf(i));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int LJIILLIIL(SizeType sizeType) {
        int i = C2231801CGp.LIZ[sizeType.ordinal()];
        int i2 = 3;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    i2 = 21;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i2 = 10;
            }
        }
        return LJI(i2);
    }

    public final int LJIIZILJ(SizeType sizeType) {
        int i;
        int i2 = C2231801CGp.LIZ[sizeType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    i = 22;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = 12;
            }
        } else {
            i = 4;
        }
        return LJI(i);
    }

    public final int LJIJ(SizeType sizeType) {
        int i;
        int i2 = C2231801CGp.LIZ[sizeType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    i = 23;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = 13;
            }
        } else {
            i = 5;
        }
        return LJI(i);
    }

    public final int LJIJI(SizeType sizeType) {
        int i;
        int i2 = C2231801CGp.LIZ[sizeType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    i = 24;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = 14;
            }
        } else {
            i = 6;
        }
        return LJI(i);
    }

    public final float LJIIL(int i) {
        boolean z;
        int iLJI;
        int iLJI2;
        float f = i;
        float fLJIIIZ = (LJIIIZ() * f) + LJIIIIZZ();
        if (this.LIZLLL == ((int) r1)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (f > LJIILIIL()) {
                iLJI2 = LJI(7);
            } else {
                C975170bNI c975170bNI = LJIIJJI;
                float fLJIILIIL = LJIILIIL();
                c975170bNI.getClass();
                if (i != C975170bNI.LJ(fLJIILIIL)) {
                    return fLJIIIZ;
                }
                iLJI2 = LJI(7) / 2;
            }
            return fLJIIIZ + iLJI2;
        }
        C975170bNI c975170bNI2 = LJIIJJI;
        float fLJIILIIL2 = LJIILIIL();
        c975170bNI2.getClass();
        if (i > C975170bNI.LIZLLL(fLJIILIIL2)) {
            iLJI = LJI(7);
        } else {
            if (i < C975170bNI.LJ(LJIILIIL())) {
                return fLJIIIZ;
            }
            if (i == C975170bNI.LJ(LJIILIIL())) {
                return C975170bNI.LIZIZ((LJI(7) / 2) + fLJIIIZ, fLJIIIZ, C975170bNI.LIZJ(this.LIZLLL));
            }
            if (i == C975170bNI.LIZLLL(LJIILIIL())) {
                return C975170bNI.LIZIZ(LJI(7) + fLJIIIZ, fLJIIIZ + (LJI(7) / 2), C975170bNI.LIZJ(this.LIZLLL));
            }
            iLJI = LJI(7) / 2;
        }
        return fLJIIIZ + iLJI;
    }

    @Override // X.InterfaceC1395540mJJ
    public final void LIZ(Canvas canvas) {
        boolean z;
        float f;
        float fLJIJI;
        float fLJIIZILJ;
        float fLJIJ;
        int iLJIILLIIL;
        SizeType sizeType;
        SizeType sizeType2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f2 = this.LIZIZ - 1.0f;
        float fLJIILIIL = LJIILIIL();
        int i = 1;
        if (0.0f <= fLJIILIIL && fLJIILIIL <= f2) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(this.LIZIZ, LJI(15));
            C975170bNI c975170bNI = LJIIJJI;
            float f3 = this.LIZLLL;
            c975170bNI.getClass();
            float fLIZJ = C975170bNI.LIZJ(f3);
            for (int i2 = 0; i2 < iCoerceAtMost; i2++) {
                if (i2 == 0) {
                    int iLJIIIIZZ = LJIIIIZZ();
                    int iLJI = (LJI(7) / 2) + iLJIIIIZZ;
                    LJIIJJI.getClass();
                    f = (int) ((iLJIIIIZZ * (i - fLIZJ)) + (iLJI * fLIZJ));
                    if (!LJII()) {
                        sizeType2 = SizeType.MID;
                    } else {
                        sizeType2 = SizeType.SMALL;
                    }
                    int iLJIJI = LJIJI(sizeType2);
                    int iLJIIZILJ = LJIIZILJ(sizeType2);
                    int iLJIJ = LJIJ(sizeType2);
                    int iLJIILLIIL2 = LJIILLIIL(sizeType2);
                    SizeType sizeType3 = SizeType.BIG;
                    int iLJIJI2 = LJIJI(sizeType3);
                    int iLJIIZILJ2 = LJIIZILJ(sizeType3);
                    int iLJIJ2 = LJIJ(sizeType3);
                    int iLJIILLIIL3 = LJIILLIIL(sizeType3);
                    fLJIJI = C975170bNI.LIZIZ(iLJIJI, iLJIJI2, fLIZJ);
                    fLJIIZILJ = C975170bNI.LIZIZ(iLJIIZILJ, iLJIIZILJ2, fLIZJ);
                    fLJIJ = C975170bNI.LIZIZ(iLJIJ, iLJIJ2, fLIZJ);
                    iLJIILLIIL = C975170bNI.LIZ(fLIZJ, iLJIILLIIL2, iLJIILLIIL3);
                } else if (i2 == iCoerceAtMost - 1) {
                    int iLJIIIIZZ2 = LJIIIIZZ() + (LJIIIZ() * i2) + (LJI(7) / 2);
                    int iLJI2 = (LJI(7) / 2) + iLJIIIIZZ2;
                    LJIIJJI.getClass();
                    f = (int) ((iLJIIIIZZ2 * (i - fLIZJ)) + (iLJI2 * fLIZJ));
                    SizeType sizeType4 = SizeType.BIG;
                    int iLJIJI3 = LJIJI(sizeType4);
                    int iLJIIZILJ3 = LJIIZILJ(sizeType4);
                    int iLJIJ3 = LJIJ(sizeType4);
                    int iLJIILLIIL4 = LJIILLIIL(sizeType4);
                    if (!LJII()) {
                        sizeType = SizeType.MID;
                    } else {
                        sizeType = SizeType.SMALL;
                    }
                    int iLJIJI4 = LJIJI(sizeType);
                    int iLJIIZILJ4 = LJIIZILJ(sizeType);
                    int iLJIJ4 = LJIJ(sizeType);
                    int iLJIILLIIL5 = LJIILLIIL(sizeType);
                    fLJIJI = C975170bNI.LIZIZ(iLJIJI3, iLJIJI4, fLIZJ);
                    fLJIIZILJ = C975170bNI.LIZIZ(iLJIIZILJ3, iLJIIZILJ4, fLIZJ);
                    fLJIJ = C975170bNI.LIZIZ(iLJIJ3, iLJIJ4, fLIZJ);
                    iLJIILLIIL = C975170bNI.LIZ(fLIZJ, iLJIILLIIL4, iLJIILLIIL5);
                } else {
                    int iLJIIIIZZ3 = LJIIIIZZ() + (LJIIIZ() * i2);
                    int iLJI3 = LJI(7) + iLJIIIIZZ3;
                    LJIIJJI.getClass();
                    f = (int) ((iLJIIIIZZ3 * (i - fLIZJ)) + (iLJI3 * fLIZJ));
                    SizeType sizeType5 = SizeType.MID;
                    fLJIJI = LJIJI(sizeType5);
                    fLJIIZILJ = LJIIZILJ(sizeType5);
                    fLJIJ = LJIJ(sizeType5);
                    iLJIILLIIL = LJIILLIIL(sizeType5);
                    float f4 = 2;
                    float f5 = fLJIJI / f4;
                    float f6 = fLJIIZILJ / f4;
                    LJ(f - f5, (LJIILJJIL() / f4) - f6, f5 + f, f6 + (LJIILJJIL() / f4), fLJIJ, iLJIILLIIL, canvas);
                }
                i = 1;
                float f42 = 2;
                float f52 = fLJIJI / f42;
                float f62 = fLJIIZILJ / f42;
                LJ(f - f52, (LJIILJJIL() / f42) - f62, f52 + f, f62 + (LJIILJJIL() / f42), fLJIJ, iLJIILLIIL, canvas);
            }
            return;
        }
        if (this.LIZ.getWidth() >= LJIILL()) {
            this.LJ = 0.0f;
        } else {
            float fLJIILIIL2 = (LJIILIIL() * LJIIIZ()) + (LJI(7) / 2) + LJIIIIZZ();
            float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(((fLJIILIIL2 - (LJIIJJI() * LJIIIZ())) - (LJI(7) / 2)) - LJIIIIZZ(), 0.0f);
            float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(fLJIILIIL2 + (LJIIJJI() * LJIIIZ()) + (LJI(7) / 2) + LJIIIIZZ(), LJIILL());
            int iLJIILL = (LJIILL() - this.LIZ.getWidth()) / 2;
            int width = this.LIZ.getWidth() + iLJIILL;
            float f7 = iLJIILL;
            if (this.LJ + fCoerceAtLeast < f7) {
                this.LJ = f7 - fCoerceAtLeast;
            }
            float f8 = width;
            if (this.LJ + fCoerceAtMost > f8) {
                this.LJ = f8 - fCoerceAtMost;
            }
        }
        int iSave = canvas.save();
        try {
            float f9 = 2;
            canvas.translate(((this.LIZ.getWidth() / f9) - (LJIILL() / 2)) + this.LJ, canvas.getHeight() / f9);
            int i3 = this.LIZIZ;
            for (int i4 = 0; i4 < i3; i4++) {
                LJFF(i4, canvas);
            }
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // X.InterfaceC1395540mJJ
    public final void LIZJ(int i, float f) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate = this.LIZ.animate();
        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorAnimate, "animate(...)");
        viewPropertyAnimatorAnimate.cancel();
        this.LIZJ = i;
        this.LIZ.invalidate();
        this.LIZLLL = f;
        this.LIZ.invalidate();
    }

    @Override // X.InterfaceC1395540mJJ
    public final void LIZLLL(int i, boolean z) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate = this.LIZ.animate();
        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorAnimate, "animate(...)");
        viewPropertyAnimatorAnimate.cancel();
        int i2 = this.LIZJ;
        this.LIZJ = i;
        this.LIZ.invalidate();
        if (!z) {
            this.LIZLLL = 0.0f;
            this.LIZ.invalidate();
            return;
        }
        this.LIZLLL += i2 - i;
        this.LIZ.invalidate();
        float f = this.LIZLLL;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = this.LIZ.animate();
        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorAnimate2, "animate(...)");
        viewPropertyAnimatorAnimate2.setDuration(LJI(0)).setUpdateListener(new AUListenerS4S0100001_23(this, f, 0)).start();
    }

    public final void LJFF(int i, Canvas canvas) {
        int iSave = canvas.save();
        try {
            canvas.translate(LJIIL(i), 0.0f);
            ALambdaS931S0100000_47 aLambdaS931S0100000_47 = new ALambdaS931S0100000_47(this, 54);
            C975170bNI c975170bNI = LJIIJJI;
            float fLJIJJ = LJIJJ(i, new DotLineIndicatorViewImpl$realIndexToAttr$1(c975170bNI), aLambdaS931S0100000_47);
            float fLJIJJ2 = LJIJJ(i, new DotLineIndicatorViewImpl$realIndexToAttr$1(c975170bNI), new ALambdaS931S0100000_47(this, 52));
            float f = 2;
            LJ((-fLJIJJ) / f, (-fLJIJJ2) / f, fLJIJJ / f, fLJIJJ2 / f, LJIJJ(i, new DotLineIndicatorViewImpl$realIndexToAttr$1(c975170bNI), new ALambdaS931S0100000_47(this, 53)), LJIJJ(i, new DotLineIndicatorViewImpl$realIndexToColor$1(c975170bNI), new ALambdaS931S0100000_47(this, 51)), canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DotLineIndicatorViewImpl(View owner, AttributeSet attributeSet) {
        super(owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LJFF = new LinkedHashMap();
        this.LJI = new Paint();
        this.LJII = new Paint();
        this.LJIIIIZZ = new Paint();
        this.LJIIIZ = new RectF();
        this.LJIIJ = new RectF();
        if (attributeSet != null) {
            Context context = this.LIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04012e, R.attr.__res_0x7f0401cd, R.attr.__res_0x7f0401d0, R.attr.__res_0x7f04020b, R.attr.__res_0x7f040210, R.attr.__res_0x7f040211, R.attr.__res_0x7f040212, R.attr.__res_0x7f0404dc, R.attr.__res_0x7f040662, R.attr.__res_0x7f040711, R.attr.__res_0x7f040906, R.attr.__res_0x7f040907, R.attr.__res_0x7f040908, R.attr.__res_0x7f040909, R.attr.__res_0x7f04090a, R.attr.__res_0x7f040957, R.attr.__res_0x7f040a0a, R.attr.__res_0x7f040c12, R.attr.__res_0x7f040c19, R.attr.__res_0x7f040c1a, R.attr.__res_0x7f040c1c, R.attr.__res_0x7f040c66, R.attr.__res_0x7f040c6b, R.attr.__res_0x7f040c6c, R.attr.__res_0x7f040c6e, R.attr.__res_0x7f040eea});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            int i = 0;
            while (true) {
                Integer numValueOf = null;
                if (i >= indexCount) {
                    break;
                }
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(index);
                if (typedValuePeekValue != null && (numValueOf = Integer.valueOf(typedValuePeekValue.type)) != null && numValueOf.intValue() == 5) {
                    this.LJFF.put(Integer.valueOf(index), Integer.valueOf(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0)));
                } else {
                    IntRange intRange = new IntRange(28, 31);
                    if (numValueOf != null) {
                        if (intRange.contains(numValueOf.intValue())) {
                            this.LJFF.put(Integer.valueOf(index), Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0)));
                        } else if (numValueOf.intValue() == 16) {
                            this.LJFF.put(Integer.valueOf(index), Integer.valueOf(typedArrayObtainStyledAttributes.getInt(index, 0)));
                        }
                    }
                }
                i++;
            }
            typedArrayObtainStyledAttributes.recycle();
            this.LJII.setColor(0);
            if (LJI(1) != 0 && LJI(2) > 0) {
                this.LJII.setColor(LJI(1));
            }
            this.LJIIIIZZ.setColor(0);
            this.LJIIIIZZ.setMaskFilter(null);
            if (LJI(17) != 0 && LJI(20) > 0) {
                this.LJIIIIZZ.setColor(LJI(17));
                this.LJIIIIZZ.setMaskFilter(new BlurMaskFilter(LJI(20), BlurMaskFilter.Blur.OUTER));
            }
        }
    }

    @Override // X.InterfaceC1395540mJJ
    public final void LIZIZ(int i, int i2, Function2<? super Integer, ? super Integer, Unit> setMeasuredDimension) {
        Intrinsics.checkNotNullParameter(setMeasuredDimension, "setMeasuredDimension");
        setMeasuredDimension.invoke(Integer.valueOf(View.resolveSizeAndState((RangesKt___RangesKt.coerceAtLeast(Math.min(LJI(15), this.LIZIZ) - 1, 0) * LJIIIZ()) + LJI(7) + (LJIIIIZZ() * 2), i, 0)), Integer.valueOf(View.resolveSizeAndState(LJIILJJIL(), i2, 0)));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIJJ(int r13, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Float, java.lang.Integer> r14, kotlin.jvm.functions.Function1<? super com.bytedance.ies.ugc.aweme.photos.widget.indicator.dotline.DotLineIndicatorViewImpl.SizeType, java.lang.Integer> r15) {
        /*
            Method dump skipped, instructions count: 802
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.widget.indicator.dotline.DotLineIndicatorViewImpl.LJIJJ(int, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1):int");
    }

    public final void LJ(float f, float f2, float f3, float f4, float f5, int i, Canvas canvas) {
        float f6;
        RectF rectF = this.LJIIIZ;
        this.LJI.setColor(i);
        this.LJIIIZ.set(f, f2, f3, f4);
        int iLJI = LJI(2);
        if (LJI(1) != 0 && iLJI > 0) {
            rectF = this.LJIIJ;
            float f7 = iLJI;
            f6 = f5 + f7;
            RectF rectF2 = this.LJIIIZ;
            rectF.set(rectF2.left - f7, rectF2.top - f7, rectF2.right + f7, rectF2.bottom + f7);
            RectF rectF3 = this.LJIIJ;
            RectF rectF4 = this.LJIIIZ;
            Paint paint = this.LJII;
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    canvas.drawDoubleRoundRect(rectF3, f6, f6, rectF4, f5, f5, paint);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.w.ind1.dot.dot1", "drarin", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "DotLineIndicator drawRing");
                    }
                }
            } else {
                canvas.drawRoundRect(rectF3, f6, f6, paint);
            }
        } else {
            f6 = f5;
        }
        canvas.drawRoundRect(this.LJIIIZ, f5, f5, this.LJI);
        if (LJI(17) != 0 && LJI(20) > 0) {
            canvas.drawRoundRect(rectF, f6, f6, this.LJIIIIZZ);
        }
    }
}
