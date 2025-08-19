package com.lynx.tasm.behavior.ui.utils;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.PathEffect;
import androidx.core.view.ViewCompat;

/* loaded from: classes46.dex */
public enum BorderStyle {
    SOLID,
    DASHED,
    DOTTED,
    DOUBLE,
    GROOVE,
    RIDGE,
    INSET,
    OUTSET,
    HIDDEN,
    NONE;

    public static int brightColor(int i) {
        return i | 8421504;
    }

    public static int darkenColor(int i) {
        return (i & ViewCompat.MEASURED_STATE_MASK) | ((16711422 & i) >> 1);
    }

    public static boolean isDarkColor(int i) {
        return (i & 15790320) == 0;
    }

    public boolean isSolidDashedOrDotted() {
        int i = AnonymousClass1.$SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle[ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return true;
        }
        return false;
    }

    /* renamed from: com.lynx.tasm.behavior.ui.utils.BorderStyle$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle;

        static {
            int[] iArr = new int[BorderStyle.values().length];
            $SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle = iArr;
            try {
                iArr[BorderStyle.DASHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle[BorderStyle.DOTTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle[BorderStyle.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle[BorderStyle.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle[BorderStyle.HIDDEN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle[BorderStyle.INSET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle[BorderStyle.OUTSET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle[BorderStyle.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle[BorderStyle.GROOVE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle[BorderStyle.RIDGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public static BorderStyle parse(int i) {
        if (i >= 0 && i <= NONE.ordinal()) {
            return values()[i];
        }
        return null;
    }

    public PathEffect getPathEffect(float f) {
        int i = AnonymousClass1.$SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle[ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return new DashPathEffect(new float[]{f, f, f, f}, 0.0f);
        }
        float f2 = f * 3.0f;
        return new DashPathEffect(new float[]{f2, f2, f2, f2}, 0.0f);
    }

    public PathEffect getPathEffectAutoAdjust(float f, float f2) {
        int i;
        if (this != DASHED && this != DOTTED) {
            return null;
        }
        if (f < 1.0f) {
            f = 1.0f;
        }
        if (this == DOTTED) {
            i = 2;
        } else {
            i = 6;
        }
        int i2 = (((int) (((f2 / ((f * i) * 0.5f)) - 0.5f) * 0.5f)) * 2) + 1;
        if (i2 <= 1) {
            return null;
        }
        float f3 = f2 / i2;
        return new DashPathEffect(new float[]{f3, f3}, 0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030 A[PHI: r2
      0x0030: PHI (r2v5 float) = (r2v3 float), (r2v7 float) binds: [B:15:0x002e, B:18:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0038 A[PHI: r2
      0x0038: PHI (r2v4 float) = (r2v3 float), (r2v7 float) binds: [B:15:0x002e, B:18:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003f A[PHI: r1
      0x003f: PHI (r1v5 float) = (r1v2 float), (r1v8 float) binds: [B:21:0x003d, B:25:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048 A[PHI: r1
      0x0048: PHI (r1v3 float) = (r1v2 float), (r1v8 float) binds: [B:21:0x003d, B:25:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void strokeBorderMoreLines(android.graphics.Canvas r11, android.graphics.Paint r12, int r13, float r14, float r15, int r16, int r17, float r18, float r19, float r20, float r21) {
        /*
            r10 = this;
            r0 = 0
            r9 = r12
            r9.setPathEffect(r0)
            r9.setStrokeWidth(r14)
            r3 = -1
        L9:
            r4 = 1
            if (r3 > r4) goto L4b
            r1 = 0
            r5 = r15
            if (r13 == 0) goto L3b
            if (r13 == r4) goto L2c
            r0 = 2
            if (r13 == r0) goto L43
            r0 = 3
            if (r13 == r0) goto L33
            r0 = 0
            r2 = 0
        L1a:
            r9.setColor(r0)
            float r5 = r18 + r1
            float r6 = r19 + r2
            float r7 = r20 + r1
            float r8 = r21 + r2
            r4 = r11
            r4.drawLine(r5, r6, r7, r8, r9)
            int r3 = r3 + 2
            goto L9
        L2c:
            float r2 = (float) r3
            float r2 = r2 * r5
            if (r3 != r4) goto L38
        L30:
            r0 = r16
            goto L1a
        L33:
            float r2 = -r5
            float r0 = (float) r3
            float r2 = r2 * r0
            if (r3 != r4) goto L30
        L38:
            r0 = r17
            goto L1a
        L3b:
            float r1 = (float) r3
            float r1 = r1 * r5
            if (r3 != r4) goto L48
        L3f:
            r0 = r16
        L41:
            r2 = 0
            goto L1a
        L43:
            float r1 = -r5
            float r0 = (float) r3
            float r1 = r1 * r0
            if (r3 != r4) goto L3f
        L48:
            r0 = r17
            goto L41
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.utils.BorderStyle.strokeBorderMoreLines(android.graphics.Canvas, android.graphics.Paint, int, float, float, int, int, float, float, float, float):void");
    }

    public void strokeBorderLine(Canvas canvas, Paint paint, int i, float f, int i2, float f2, float f3, float f4, float f5, float f6, float f7) {
        PathEffect pathEffectAutoAdjust;
        int iDarkenColor = i2;
        switch (AnonymousClass1.$SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle[ordinal()]) {
            case 1:
            case 2:
                pathEffectAutoAdjust = getPathEffectAutoAdjust(f7, f6);
                paint.setStyle(Paint.Style.STROKE);
                paint.setColor(iDarkenColor);
                paint.setPathEffect(pathEffectAutoAdjust);
                paint.setStrokeWidth(f);
                canvas.drawLine(f2, f3, f4, f5, paint);
                paint.setPathEffect(null);
            case 4:
            case 5:
                return;
            case 6:
                if (isDarkColor(iDarkenColor)) {
                    if (i == 3 || i == 2) {
                        iDarkenColor = brightColor(iDarkenColor);
                        break;
                    }
                } else if (i == 1 || i == 0) {
                    iDarkenColor = darkenColor(iDarkenColor);
                    break;
                }
            case 7:
                if (isDarkColor(iDarkenColor)) {
                    if (i == 1 || i == 0) {
                        iDarkenColor = brightColor(iDarkenColor);
                        break;
                    }
                } else if (i == 3 || i == 2) {
                    iDarkenColor = darkenColor(iDarkenColor);
                    break;
                }
            case 8:
                strokeBorderMoreLines(canvas, paint, i, f / 3.0f, f7 / 3.0f, iDarkenColor, iDarkenColor, f2, f3, f4, f5);
                return;
            case 9:
                if (isDarkColor(iDarkenColor)) {
                    strokeBorderMoreLines(canvas, paint, i, f / 2.0f, f7 / 4.0f, brightColor(iDarkenColor), iDarkenColor, f2, f3, f4, f5);
                    return;
                } else {
                    strokeBorderMoreLines(canvas, paint, i, f / 2.0f, f7 / 4.0f, iDarkenColor, darkenColor(iDarkenColor), f2, f3, f4, f5);
                    return;
                }
            case 10:
                if (isDarkColor(iDarkenColor)) {
                    strokeBorderMoreLines(canvas, paint, i, f / 2.0f, f7 / 4.0f, iDarkenColor, brightColor(iDarkenColor), f2, f3, f4, f5);
                    return;
                } else {
                    strokeBorderMoreLines(canvas, paint, i, f / 2.0f, f7 / 4.0f, darkenColor(iDarkenColor), iDarkenColor, f2, f3, f4, f5);
                    return;
                }
        }
        pathEffectAutoAdjust = null;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(iDarkenColor);
        paint.setPathEffect(pathEffectAutoAdjust);
        paint.setStrokeWidth(f);
        canvas.drawLine(f2, f3, f4, f5, paint);
        paint.setPathEffect(null);
    }
}
