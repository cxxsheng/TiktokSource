package com.ss.android.ugc.aweme.infoSticker.customsticker.crop;

import X.C1778340wGj;
import X.C1899160zPb;
import X.C2183361AQh;
import X.C2183411AQm;
import X.InterfaceC2183431AQo;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CropOverlayView extends View {
    public String a;
    public String b;
    public int c;
    public int d;
    public float e;
    public float f;
    public C2183361AQh g;
    public final C2183411AQm h;
    public InterfaceC2183431AQo i;
    public Paint j;
    public Paint k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Paint f10916m;
    public Paint n;
    public final float[] o;
    public final RectF p;
    public int q;
    public int r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f10917t;
    public float u;
    public float v;
    public CropWindowMoveHandler w;
    public final Rect x;
    public boolean y;
    public final float z;

    public final Rect getInitialCropWindowRect() {
        return this.x;
    }

    public final float getMLastTouchX() {
        return this.e;
    }

    public final float getMLastTouchY() {
        return this.f;
    }

    public final boolean getMNeedGuidelines() {
        return this.l;
    }

    public final RectF getCropWindowRect() {
        return this.h.LIZ();
    }

    public final void LIZLLL() {
        Rect rect = C1899160zPb.LIZ;
        float fMax = Math.max(C1899160zPb.LJFF(this.o), 0.0f);
        float fMax2 = Math.max(C1899160zPb.LJII(this.o), 0.0f);
        float fMin = Math.min(C1899160zPb.LJI(this.o), getWidth());
        float fMin2 = Math.min(C1899160zPb.LIZIZ(this.o), getHeight());
        if (fMin > fMax && fMin2 > fMax2) {
            RectF rectF = new RectF();
            this.y = true;
            rectF.left = fMax;
            rectF.top = fMax2;
            rectF.right = fMin;
            rectF.bottom = fMin2;
            C2183411AQm c2183411AQm = this.h;
            c2183411AQm.getClass();
            c2183411AQm.LIZIZ.set(rectF);
        }
    }

    public final void setCropWindowChangeListener(InterfaceC2183431AQo interfaceC2183431AQo) {
        this.i = interfaceC2183431AQo;
    }

    public final void setMLastTouchX(float f) {
        this.e = f;
    }

    public final void setMLastTouchY(float f) {
        this.f = f;
    }

    public final void setMNeedGuidelines(boolean z) {
        this.l = z;
    }

    public final void setSnapRadius(float f) {
        this.v = f;
    }

    public final void setCropWindowRect(RectF rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        C2183411AQm c2183411AQm = this.h;
        c2183411AQm.getClass();
        c2183411AQm.LIZIZ.set(rect);
    }

    public final void setInitialCropWindowRect(Rect rect) {
        Rect rect2 = this.x;
        if (rect == null) {
            Rect rect3 = C1899160zPb.LIZ;
            rect = C1899160zPb.LIZ;
        }
        rect2.set(rect);
        if (this.y) {
            LIZLLL();
            invalidate();
            LIZ(false, true);
        }
    }

    public final void LIZIZ(boolean z) {
        if (z) {
            InterfaceC2183431AQo interfaceC2183431AQo = this.i;
            if (interfaceC2183431AQo != null) {
                interfaceC2183431AQo.LIZLLL(true);
            }
            Paint paint = this.n;
            if (paint != null) {
                paint.setColor(Color.argb(230, 0, 0, 0));
            }
            C2183361AQh c2183361AQh = this.g;
            if (c2183361AQh != null) {
                c2183361AQh.LJIIIIZZ = -1;
            }
            Paint paint2 = this.j;
            if (paint2 != null) {
                paint2.setColor(-1);
            }
        } else {
            InterfaceC2183431AQo interfaceC2183431AQo2 = this.i;
            if (interfaceC2183431AQo2 != null) {
                interfaceC2183431AQo2.LIZLLL(false);
            }
            Paint paint3 = this.n;
            if (paint3 != null) {
                paint3.setColor(Color.argb(255, 0, 0, 0));
            }
            C2183361AQh c2183361AQh2 = this.g;
            if (c2183361AQh2 != null) {
                c2183361AQh2.LJIIIIZZ = ViewCompat.MEASURED_STATE_MASK;
            }
            Paint paint4 = this.j;
            if (paint4 != null) {
                paint4.setColor(ViewCompat.MEASURED_STATE_MASK);
            }
        }
        invalidate();
    }

    public final void setInitialAttributeValues(C2183361AQh options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.g = options;
        C2183411AQm c2183411AQm = this.h;
        c2183411AQm.getClass();
        c2183411AQm.LIZLLL = options.LJIIL;
        c2183411AQm.LJ = options.LJIILIIL;
        c2183411AQm.LJII = options.LJIILJJIL;
        c2183411AQm.LJIIIIZZ = options.LJIILL;
        c2183411AQm.LJIIIZ = options.LJIILLIIL;
        c2183411AQm.LJIIJ = options.LJIIZILJ;
        setSnapRadius(options.LIZ);
        this.u = options.LIZIZ;
        this.j = C1778340wGj.LIZ(options.LIZLLL, options.LJ);
        this.s = options.LJI;
        this.f10917t = options.LJII;
        this.k = C1778340wGj.LIZ(options.LJFF, options.LJIIIIZZ);
        this.f10916m = C1778340wGj.LIZ(options.LJIIIZ, options.LJIIJ);
        int i = options.LJIIJJI;
        Paint paint = new Paint();
        paint.setColor(i);
        this.n = paint;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        float f;
        int i;
        Rect rect;
        Rect rect2;
        Rect rect3;
        float strokeWidth;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        RectF rectFLIZ = this.h.LIZ();
        Rect rect4 = C1899160zPb.LIZ;
        float strokeWidth2 = 0.0f;
        float fMax = Math.max(C1899160zPb.LJFF(this.o), 0.0f) - 2.0f;
        float fMax2 = Math.max(C1899160zPb.LJII(this.o), 0.0f) - 2.0f;
        float fMin = Math.min(C1899160zPb.LJI(this.o), getWidth()) + 2.0f;
        float fMin2 = Math.min(C1899160zPb.LIZIZ(this.o), getHeight()) + 2.0f;
        float f2 = (int) rectFLIZ.top;
        float f3 = (int) rectFLIZ.bottom;
        Paint paint = this.n;
        Intrinsics.checkNotNull(paint);
        canvas.drawRect(fMax, fMax2, fMin, f2, paint);
        Paint paint2 = this.n;
        Intrinsics.checkNotNull(paint2);
        canvas.drawRect(fMax, f3, fMin, fMin2, paint2);
        float f4 = rectFLIZ.left;
        Paint paint3 = this.n;
        Intrinsics.checkNotNull(paint3);
        canvas.drawRect(fMax, f2, f4, f3, paint3);
        float f5 = rectFLIZ.right;
        Paint paint4 = this.n;
        Intrinsics.checkNotNull(paint4);
        canvas.drawRect(f5, f2, fMin, f3, paint4);
        C2183411AQm c2183411AQm = this.h;
        if (c2183411AQm.LIZIZ.width() >= 100.0f && c2183411AQm.LIZIZ.height() >= 100.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.l && this.f10916m != null) {
            Paint paint5 = this.j;
            if (paint5 != null) {
                Intrinsics.checkNotNull(paint5);
                strokeWidth = paint5.getStrokeWidth();
            } else {
                strokeWidth = 0.0f;
            }
            RectF rectFLIZ2 = this.h.LIZ();
            rectFLIZ2.inset(strokeWidth, strokeWidth);
            float f6 = 3;
            float fWidth = rectFLIZ2.width() / f6;
            float fHeight = rectFLIZ2.height() / f6;
            float f7 = rectFLIZ2.left + fWidth;
            float f8 = rectFLIZ2.right - fWidth;
            float f9 = rectFLIZ2.top;
            float f10 = rectFLIZ2.bottom;
            Paint paint6 = this.f10916m;
            Intrinsics.checkNotNull(paint6);
            canvas.drawLine(f7, f9, f7, f10, paint6);
            float f11 = rectFLIZ2.top;
            float f12 = rectFLIZ2.bottom;
            Paint paint7 = this.f10916m;
            Intrinsics.checkNotNull(paint7);
            canvas.drawLine(f8, f11, f8, f12, paint7);
            float f13 = rectFLIZ2.top + fHeight;
            float f14 = rectFLIZ2.bottom - fHeight;
            float f15 = rectFLIZ2.left;
            float f16 = rectFLIZ2.right;
            Paint paint8 = this.f10916m;
            Intrinsics.checkNotNull(paint8);
            canvas.drawLine(f15, f13, f16, f13, paint8);
            float f17 = rectFLIZ2.left;
            float f18 = rectFLIZ2.right;
            Paint paint9 = this.f10916m;
            Intrinsics.checkNotNull(paint9);
            canvas.drawLine(f17, f14, f18, f14, paint9);
        }
        C2183361AQh c2183361AQh = this.g;
        if (c2183361AQh != null) {
            f = c2183361AQh.LJFF;
            i = c2183361AQh.LJIIIIZZ;
        } else {
            f = 0.0f;
            i = -1;
        }
        this.k = C1778340wGj.LIZ(f, i);
        Paint paint10 = this.j;
        if (paint10 != null) {
            Intrinsics.checkNotNull(paint10);
            paint10.getStrokeWidth();
            RectF rectFLIZ3 = this.h.LIZ();
            Paint paint11 = this.j;
            Intrinsics.checkNotNull(paint11);
            canvas.drawRect(rectFLIZ3, paint11);
        }
        if (this.k != null) {
            Paint paint12 = this.j;
            if (paint12 != null) {
                Intrinsics.checkNotNull(paint12);
                strokeWidth2 = paint12.getStrokeWidth();
            }
            Paint paint13 = this.k;
            Intrinsics.checkNotNull(paint13);
            float strokeWidth3 = paint13.getStrokeWidth();
            float f19 = 2;
            float f20 = (strokeWidth3 - strokeWidth2) / f19;
            float f21 = strokeWidth3 / f19;
            float f22 = f21 + f20;
            float f23 = f21 + this.s;
            RectF rectFLIZ4 = this.h.LIZ();
            float f24 = -f23;
            rectFLIZ4.inset(f24, f24);
            float f25 = rectFLIZ4.left - f20;
            float f26 = rectFLIZ4.top;
            float f27 = f26 - f22;
            float f28 = f26 + this.f10917t;
            Paint paint14 = this.k;
            Intrinsics.checkNotNull(paint14);
            canvas.drawLine(f25, f27, f25, f28, paint14);
            float f29 = rectFLIZ4.left;
            float f30 = f29 - f22;
            float f31 = rectFLIZ4.top - f20;
            float f32 = this.f10917t + f29;
            Paint paint15 = this.k;
            Intrinsics.checkNotNull(paint15);
            canvas.drawLine(f30, f31, f32, f31, paint15);
            float f33 = rectFLIZ4.right + f20;
            float f34 = rectFLIZ4.top;
            float f35 = f34 - f22;
            float f36 = f34 + this.f10917t;
            Paint paint16 = this.k;
            Intrinsics.checkNotNull(paint16);
            canvas.drawLine(f33, f35, f33, f36, paint16);
            float f37 = rectFLIZ4.right;
            float f38 = f37 + f22;
            float f39 = rectFLIZ4.top - f20;
            float f40 = f37 - this.f10917t;
            Paint paint17 = this.k;
            Intrinsics.checkNotNull(paint17);
            canvas.drawLine(f38, f39, f40, f39, paint17);
            float f41 = rectFLIZ4.left - f20;
            float f42 = rectFLIZ4.bottom;
            float f43 = f42 + f22;
            float f44 = f42 - this.f10917t;
            Paint paint18 = this.k;
            Intrinsics.checkNotNull(paint18);
            canvas.drawLine(f41, f43, f41, f44, paint18);
            float f45 = rectFLIZ4.left;
            float f46 = f45 - f22;
            float f47 = rectFLIZ4.bottom + f20;
            float f48 = this.f10917t + f45;
            Paint paint19 = this.k;
            Intrinsics.checkNotNull(paint19);
            canvas.drawLine(f46, f47, f48, f47, paint19);
            float f49 = rectFLIZ4.right + f20;
            float f50 = rectFLIZ4.bottom;
            float f51 = f50 + f22;
            float f52 = f50 - this.f10917t;
            Paint paint20 = this.k;
            Intrinsics.checkNotNull(paint20);
            canvas.drawLine(f49, f51, f49, f52, paint20);
            float f53 = rectFLIZ4.right;
            float f54 = f22 + f53;
            float f55 = rectFLIZ4.bottom + f20;
            float f56 = f53 - this.f10917t;
            Paint paint21 = this.k;
            Intrinsics.checkNotNull(paint21);
            canvas.drawLine(f54, f55, f56, f55, paint21);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            RectF rectFLIZ5 = this.h.LIZ();
            List<Rect> systemGestureExclusionRects = getSystemGestureExclusionRects();
            Intrinsics.checkNotNullExpressionValue(systemGestureExclusionRects, "getSystemGestureExclusionRects(...)");
            if (systemGestureExclusionRects.size() > 0) {
                rect = systemGestureExclusionRects.get(0);
            } else {
                rect = new Rect();
            }
            Rect rect5 = rect;
            List<Rect> systemGestureExclusionRects2 = getSystemGestureExclusionRects();
            Intrinsics.checkNotNullExpressionValue(systemGestureExclusionRects2, "getSystemGestureExclusionRects(...)");
            if (1 < systemGestureExclusionRects2.size()) {
                rect2 = systemGestureExclusionRects2.get(1);
            } else {
                rect2 = new Rect();
            }
            Rect rect6 = rect2;
            List<Rect> systemGestureExclusionRects3 = getSystemGestureExclusionRects();
            Intrinsics.checkNotNullExpressionValue(systemGestureExclusionRects3, "getSystemGestureExclusionRects(...)");
            if (2 < systemGestureExclusionRects3.size()) {
                rect3 = systemGestureExclusionRects3.get(2);
            } else {
                rect3 = new Rect();
            }
            Rect rect7 = rect3;
            float f57 = rectFLIZ5.left;
            float f58 = this.u;
            int i2 = (int) (f57 - f58);
            rect5.left = i2;
            int i3 = (int) (rectFLIZ5.right + f58);
            rect5.right = i3;
            float f59 = rectFLIZ5.top;
            int i4 = (int) (f59 - f58);
            rect5.top = i4;
            float f60 = this.z;
            float f61 = 0.3f * f60;
            rect5.bottom = (int) (i4 + f61);
            rect6.left = i2;
            rect6.right = i3;
            float f62 = rectFLIZ5.bottom;
            int i5 = (int) (((f59 + f62) / 2.0f) - (0.2f * f60));
            rect6.top = i5;
            rect6.bottom = (int) (i5 + (f60 * 0.4f));
            rect7.left = rect5.left;
            rect7.right = rect5.right;
            int i6 = (int) (f62 + f58);
            rect7.bottom = i6;
            rect7.top = (int) (i6 - f61);
            setSystemGestureExclusionRects(CollectionsKt__CollectionsKt.listOf((Object[]) new Rect[]{rect5, rect6, rect7}));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x029e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r24) {
        /*
            Method dump skipped, instructions count: 1088
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.infoSticker.customsticker.crop.CropOverlayView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void LIZ(boolean z, boolean z2) {
        try {
            InterfaceC2183431AQo interfaceC2183431AQo = this.i;
            if (interfaceC2183431AQo != null) {
                interfaceC2183431AQo.LJ(z, z2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inf2.cus3.cro2.cro15", "calocrowicha1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public CropOverlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = -1;
        this.h = new C2183411AQm();
        this.o = new float[8];
        this.p = new RectF();
        this.x = new Rect();
        this.z = TypedValue.applyDimension(1, 200.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    public final void LIZJ(boolean z, boolean z2) {
        if (z) {
            Paint paint = this.n;
            if (paint != null) {
                paint.setColor(Color.argb(230, 0, 0, 0));
            }
        } else {
            Paint paint2 = this.n;
            if (paint2 != null) {
                paint2.setColor(Color.argb(112, 0, 0, 0));
            }
        }
        this.l = !z2;
        invalidate();
    }

    public final void LJ(int i, float[] fArr, int i2) {
        if (fArr == null || !Arrays.equals(this.o, fArr)) {
            if (fArr == null) {
                Arrays.fill(this.o, 0.0f);
            } else {
                System.arraycopy(fArr, 0, this.o, 0, fArr.length);
            }
            this.q = i;
            this.r = i2;
            RectF rectFLIZ = this.h.LIZ();
            if (rectFLIZ.width() == 0.0f || rectFLIZ.height() == 0.0f) {
                LIZLLL();
            }
        }
    }
}
